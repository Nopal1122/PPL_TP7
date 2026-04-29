# language: id
Feature: Program Donasi Buku Bekas
  Sebagai pengguna sistem donasi buku bekas,
  Saya ingin dapat melakukan registrasi, login, dan mengelola buku donasi,
  Agar proses donasi buku dapat berjalan dengan baik.

  # ===========================================================================
  # Test Case 1: Registrasi dan Login Pengguna Baru
  # ===========================================================================
  Scenario: Registrasi pengguna baru dengan role donatur kemudian login
    Given pengguna berada di halaman utama program
    And pengguna memilih opsi "1" untuk Registrasi
    When pengguna mengisi data registrasi berikut:
      | Field    | Value              |
      | Nama     | Rizky Pratama      |
      | Email    | rizky@mail.com     |
      | Alamat   | Jl. Kenanga No. 10 |
      | Password | abcd1234           |
      | Kontak   | 089999999999       |
      | Role     | donatur            |
    Then sistem menampilkan pesan "Registrasi berhasil!"

    Given pengguna berada di halaman utama program
    And pengguna memilih opsi "2" untuk Login
    When pengguna memasukkan email "rizky@mail.com" dan password "abcd1234"
    Then sistem menampilkan pesan "Login berhasil!"
    And sistem menampilkan pesan "Halo, Rizky Pratama (donatur)."
    And pengguna diarahkan ke halaman "Halaman Utama Donatur"

  # ===========================================================================
  # Test Case 2: Donatur Mengajukan Buku Donasi dan Volunteer Memverifikasi
  # ===========================================================================
  Scenario: Donatur mengajukan buku dan volunteer memverifikasi buku tersebut
    # --- Langkah 1: Donatur login dan mengajukan buku ---
    Given pengguna login sebagai Donatur dengan email "budi@mail.com" dan password "1234"
    And pengguna berada di "Halaman Utama Donatur"
    When pengguna memilih opsi "1" untuk Ajukan Buku Donasi
    And pengguna mengisi data buku berikut:
      | Field      | Value                |
      | Judul      | Pemrograman Java     |
      | Penerbit   | Gramedia             |
      | Genre      | Non-Fiksi            |
      | Penulis    | James Gosling        |
      | Kategori   | Textbook             |
      | Kondisi    | Baru                 |
      | Jumlah     | 2                    |
    Then sistem menampilkan pesan "Buku berhasil diajukan untuk donasi!"
    And pengguna memilih opsi "4" untuk Logout

    # --- Langkah 2: Volunteer login dan memverifikasi buku ---
    Given pengguna login sebagai Volunteer dengan email "andi@mail.com" dan password "1234"
    And pengguna berada di "Dashboard Volunteer"
    When pengguna memilih opsi "1" untuk Lihat Buku yang Belum Diverifikasi
    Then sistem menampilkan daftar buku yang belum diverifikasi
    And buku "Pemrograman Java" muncul dalam daftar

    When pengguna memilih opsi "2" untuk Verifikasi Buku
    And pengguna memasukkan ID buku "Pemrograman Java"
    Then sistem menampilkan pesan "Buku berhasil diverifikasi."

  # ===========================================================================
  # Test Case 3: Penerima Melihat, Mencari, dan Memesan Buku
  # ===========================================================================
  Scenario: Penerima mencari buku yang tersedia dan melakukan pemesanan
    # --- Langkah 1: Penerima login ---
    Given pengguna login sebagai Penerima dengan email "siti@mail.com" dan password "1234"
    And pengguna berada di "Halaman Utama Penerima"

    # --- Langkah 2: Lihat semua buku yang tersedia ---
    When pengguna memilih opsi "1" untuk Lihat Semua Buku
    Then sistem menampilkan daftar buku yang sudah diverifikasi
    And daftar buku berisi buku berikut:
      | ID | Judul                     | Penulis                  | Kondisi |
      | 2  | Bumi Manusia              | Pramoedya Ananta Toer    | Baru    |
      | 3  | Algoritma dan Pemrograman | Rinaldi Munir            | Bekas   |

    # --- Langkah 3: Cari buku berdasarkan judul ---
    When pengguna memilih opsi "2" untuk Cari Buku
    And pengguna memasukkan judul "Bumi Manusia"
    Then sistem menampilkan pesan 'Berhasil menemukan buku dengan judul "Bumi Manusia'

    # --- Langkah 4: Pesan buku ---
    When pengguna memilih opsi "3" untuk Ajukan Permintaan
    And pengguna memasukkan ID buku "2"
    Then sistem menampilkan invoice dengan detail:
      | Field       | Value                  |
      | ID Penerima | 2                      |
      | Nama        | Siti Penerima          |
      | Judul Buku  | Bumi Manusia           |
      | Penulis     | Pramoedya Ananta Toer  |
      | Penerbit    | Hasta Mitra            |
      | Genre       | Fiksi                  |
    And sistem menampilkan pesan "Buku berhasil dipesan!"
    And buku "Bumi Manusia" dihapus dari daftar buku yang tersedia
