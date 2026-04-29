package Book;

import User.UserService;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

public class BookService implements IBookService {

    // In-memory storage sebagai pengganti database MySQL
    private static final List<Book> bookList = new ArrayList<>();
    private static int autoIncrementId = 1;

    // Static initializer: tambah data dummy buku
    static {
        Book b1 = new Book("Laskar Pelangi", "Bentang Pustaka", "Fiksi", "Andrea Hirata", "Novel", "Bekas", 2, 1, false);
        b1.setIdBuku(autoIncrementId++);
        bookList.add(b1);

        Book b2 = new Book("Bumi Manusia", "Hasta Mitra", "Fiksi", "Pramoedya Ananta Toer", "Novel", "Baru", 1, 1, true);
        b2.setIdBuku(autoIncrementId++);
        bookList.add(b2);

        Book b3 = new Book("Algoritma dan Pemrograman", "Informatika", "Non-Fiksi", "Rinaldi Munir", "Textbook", "Bekas", 3, 1, true);
        b3.setIdBuku(autoIncrementId++);
        bookList.add(b3);

        Book b4 = new Book("Filosofi Teras", "Kompas", "Non-Fiksi", "Henry Manampiring", "Self-Help", "Baru", 1, 1, false);
        b4.setIdBuku(autoIncrementId++);
        bookList.add(b4);
    }

    @Override
    public boolean addBook(Book book) {
        System.out.println("Memulai proses pengajuan buku oleh donatur ID: " + book.getDonaturId());
        if (!isDonaturValid(book.getDonaturId())) {
            System.out.println("Donatur dengan ID " + book.getDonaturId() + " tidak ditemukan.");
            return false;
        }

        book.setIdBuku(autoIncrementId++);
        bookList.add(book);
        System.out.println("Buku berhasil diajukan untuk donasi.");
        return true;
    }

    @Override
    public boolean isDonaturValid(int donaturId) {
        System.out.println("Memeriksa validasi donatur dengan ID: " + donaturId);
        // Gunakan UserService static method untuk cek apakah user dengan ID tersebut ada
        if (UserService.getUserById(donaturId) != null) {
            System.out.println("Donatur dengan ID " + donaturId + " valid.");
            return true;
        } else {
            System.out.println("Donatur dengan ID " + donaturId + " tidak ditemukan.");
            return false;
        }
    }

    @Override
    public boolean deleteBook(int bookId, int donaturId) {
        // Validasi apakah buku dimiliki oleh donatur yang sedang login
        if (!isBookOwnedByDonatur(bookId, donaturId)) {
            System.out.println("Buku dengan ID " + bookId + " tidak ditemukan atau bukan milik donatur dengan ID " + donaturId);
            return false;
        }

        for (int i = 0; i < bookList.size(); i++) {
            if (bookList.get(i).getIdBuku() == bookId) {
                bookList.remove(i);
                System.out.println("Buku dengan ID " + bookId + " berhasil dihapus.");
                return true;
            }
        }
        return false;
    }

    private boolean isBookOwnedByDonatur(int bookId, int donaturId) {
        for (Book book : bookList) {
            if (book.getIdBuku() == bookId && book.getDonaturId() == donaturId) {
                System.out.println("Buku dengan ID " + bookId + " ditemukan untuk donatur ID " + donaturId);
                return true;
            }
        }
        System.out.println("Buku dengan ID " + bookId + " tidak ditemukan atau bukan milik donatur ID " + donaturId);
        return false;
    }

    //fitur penerima
    @Override
    public HashMap<String, Book> getAllBooksByDonatur(int donaturId) {
        HashMap<String, Book> books = new HashMap<String, Book>();

        for (Book book : bookList) {
            if (donaturId == 0 || book.getDonaturId() == donaturId) {
                books.put(book.getJudul(), book);
            }
        }

        return books;
    }

    @Override
    public List<Book> listBuku(int donaturId) {
        List<Book> result = new ArrayList<>();

        for (Book book : bookList) {
            if (book.isVerified()) {
                if (donaturId == 0 || book.getDonaturId() == donaturId) {
                    result.add(book);
                }
            }
        }

        return result;
    }

    @Override
    //fitur penerima
    public Book getBookById(int bookId) {
        for (Book book : bookList) {
            if (book.getIdBuku() == bookId) {
                return book;
            }
        }
        return null;
    }

    @Override
    public boolean verifyBook(int bookId) {
        for (Book book : bookList) {
            if (book.getIdBuku() == bookId) {
                book.setVerified(true);
                return true;
            }
        }
        System.out.println("Gagal memverifikasi buku: ID tidak ditemukan.");
        return false;
    }

    @Override
    public List<Book> getUnverifiedBooks() {
        List<Book> result = new ArrayList<>();
        for (Book book : bookList) {
            if (!book.isVerified()) {
                result.add(book);
            }
        }
        return result;
    }

}
