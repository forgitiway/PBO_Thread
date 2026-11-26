# CafeStock - Sistem Manajemen Stok Bahan (Java Thread & Database)

Aplikasi desktop sederhana berbasis Java Swing untuk mengelola data stok bahan pada CafeStock. Aplikasi terhubung dengan database MySQL dan menerapkan konsep CRUD, DAO, JDBC, serta Thread untuk menjalankan proses database tanpa mengganggu tampilan GUI.

## Identitas

- **Nama:** Istiqomah Virginia
- **NIM:** F1D02410116
- **Mata Kuliah:** Pemrograman Berorientasi Objek

## Isi Folder Project

- `lib/mysql-connector-j-26.10.0.jar` — library penghubung Java dengan MySQL.
- `src/Koneksi.java` — mengatur koneksi ke database MySQL.
- `src/Bahan.java` — class untuk menampung data bahan.
- `src/BahanDAO.java` — class DAO untuk menjalankan operasi CRUD pada database.
- `src/FormCafeStock.java` — class utama yang menampilkan aplikasi GUI dan menerapkan Thread.
- `.vscode/settings.json` — konfigurasi Referenced Libraries pada VS Code.
- `db_pbo_thread.sql` — file SQL untuk membuat database dan tabel.
- `screenshot-aplikasi.png` — tampilan aplikasi saat dijalankan.

## Penjelasan Singkat Program

### 1. Koneksi Database dan DAO (`Koneksi.java` dan `BahanDAO.java`)

- Menggunakan `Connection` dan `DriverManager` untuk menghubungkan Java dengan database MySQL.
- Menggunakan `PreparedStatement` untuk menjalankan perintah SQL.
- Menerapkan transaksi menggunakan `setAutoCommit(false)`, `commit()`, dan `rollback()` agar perubahan data dapat dikendalikan.
- Menggunakan `ResultSet` untuk membaca data dari database.

### 2. Operasi CRUD (`BahanDAO.java`)

- **Create:** Menambahkan data bahan baru.
- **Read:** Mengambil dan menampilkan seluruh data bahan.
- **Update:** Mengubah informasi bahan yang dipilih.
- **Delete:** Menghapus data bahan berdasarkan ID.

### 3. Thread dan GUI (`FormCafeStock.java`)

- Proses database dijalankan menggunakan `Thread` agar aplikasi tidak mengalami macet ketika mengakses database.
- `SwingUtilities.invokeLater()` digunakan untuk memperbarui tampilan GUI pada Event Dispatch Thread (EDT).
- Ketika tombol Tambah, Ubah, atau Hapus diklik, tombol terkait dinonaktifkan selama proses berlangsung.
- Label status menampilkan informasi proses, seperti `Saving...`, `Updating...`, dan `Deleting...`.
- Setelah proses selesai, tombol diaktifkan kembali dan tabel diperbarui.

## Cara Menjalankan

1. Jalankan MySQL melalui XAMPP.
2. Buka phpMyAdmin melalui `http://localhost/phpmyadmin`.
3. Import file `db_pbo_thread.sql` untuk membuat database `db_pbo_thread` beserta tabel `bahan`.
4. Buka folder project `PBO_Thread` menggunakan Visual Studio Code.
5. Pastikan file `mysql-connector-j-26.10.0.jar` sudah berada di folder `lib` dan terdaftar pada bagian **JAVA PROJECTS → Referenced Libraries**.
6. Pastikan pengaturan koneksi pada `Koneksi.java` sesuai dengan konfigurasi MySQL.
7. Jalankan file `FormCafeStock.java`.

## Screenshot Aplikasi
![Tampilan Aplikasi CafeStock](TampilanCafe.png)
![Tampilan Aplikasi CafeStock](TampilanHapus.png)
![Tampilan Aplikasi CafeStock](Database.png)

