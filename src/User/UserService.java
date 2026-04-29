package User;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Naufal
 */
import java.util.ArrayList;
import java.util.List;

public class UserService implements IUserService {

    // In-memory storage sebagai pengganti database MySQL
    private static final List<User> userList = new ArrayList<>();
    private static int autoIncrementId = 1;

    // Static initializer: tambah data dummy agar bisa langsung login
    static {
        userList.add(new Donatur(autoIncrementId++, "Budi Donatur", "budi@mail.com", "Jl. Merdeka 1", "1234", "081111111111", "donatur"));
        userList.add(new Penerima(autoIncrementId++, "Siti Penerima", "siti@mail.com", "Jl. Sudirman 2", "1234", "082222222222", "penerima"));
        userList.add(new Volunteer(autoIncrementId++, "Andi Volunteer", "andi@mail.com", "Jl. Thamrin 3", "1234", "083333333333", "volunteer"));
    }

    public UserService() {
        // Tidak perlu koneksi database lagi
        System.out.println("UserService siap (mode in-memory).");
    }

    // Registrasi pengguna baru
    @Override
    public boolean registerUser(User user) {
        // Cek apakah email sudah terdaftar
        for (User u : userList) {
            if (u.getEmail().equalsIgnoreCase(user.getEmail())) {
                System.out.println("Gagal registrasi: Email sudah terdaftar.");
                return false;
            }
        }

        // Buat user sesuai role dengan ID auto-increment
        int newId = autoIncrementId++;
        String role = user.getRole().toLowerCase();
        User newUser;

        switch (role) {
            case "donatur":
                newUser = new Donatur(newId, user.getNama(), user.getEmail(), user.getAlamat(), user.getPassword(), user.getKontak(), user.getRole());
                break;
            case "penerima":
                newUser = new Penerima(newId, user.getNama(), user.getEmail(), user.getAlamat(), user.getPassword(), user.getKontak(), user.getRole());
                break;
            case "volunteer":
                newUser = new Volunteer(newId, user.getNama(), user.getEmail(), user.getAlamat(), user.getPassword(), user.getKontak(), user.getRole());
                break;
            default:
                System.out.println("Gagal registrasi: Role tidak valid.");
                return false;
        }

        userList.add(newUser);
        return true;
    }

    // Login pengguna
    @Override
    public User login(String email, String password) {
        for (User user : userList) {
            if (user.getEmail().equalsIgnoreCase(email) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    // Helper: mendapatkan user berdasarkan ID (digunakan untuk validasi donatur dll)
    public static User getUserById(int id) {
        for (User user : userList) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }
}
