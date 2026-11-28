SISTEM INFORMASI PELAYANAN ADMINISTRASI DESA
Nama project NetBeans: tugas_2410010464

VERSI UTS - JAVA SWING + MYSQL
Fitur:
1. Login administrator.
2. Dashboard dengan ringkasan jumlah penduduk, surat, dan mutasi.
3. Data penduduk: tambah, ubah, hapus, cari, dan muat ulang.
4. Pelayanan surat: pencatatan surat administrasi.
5. Mutasi penduduk: Masuk, Pindah, Lahir, dan Meninggal.
6. Laporan ringkas berdasarkan jumlah data pada database.

CARA MENJALANKAN
1. Pastikan JDK terpasang dan MySQL aktif (bisa menggunakan XAMPP).
2. Buka phpMyAdmin atau MySQL Workbench.
3. Import database/database.sql. Database db_administrasi_desa dan tabel akan dibuat.
4. Buka NetBeans > File > Open Project, lalu pilih folder tugas_2410010464.
5. Buka Source Packages > id.desa.app > ConfigDB.java.
6. Sesuaikan USER dan PASSWORD dengan konfigurasi MySQL di komputer.
   Default project: user root dan password kosong.
7. Klik kanan project > Clean and Build, kemudian Run.
8. Login awal: username admin, password admin123.

PENTING
- Tambahkan data penduduk terlebih dahulu sebelum mencatat surat atau mutasi.
- NIK harus 16 digit dan unik.
- Jika database tidak tersambung, periksa MySQL, nama database, username, dan password.
- Password admin pada versi tugas ini masih berupa teks biasa untuk memudahkan demonstrasi pembelajaran; jangan gunakan cara ini untuk sistem produksi.
- Aplikasi desktop Java Swing ini mengadaptasi fungsi pelayanan administrasi dari jurnal yang diberikan dan disesuaikan dengan materi koneksi MySQL, Statement, ResultSet, PreparedStatement, ConfigDB, dan dbcrud.

PENGATURAN WAJIB NETBEANS

Sebelum menjalankan aplikasi, pengguna wajib mengatur Main Class:

1. Klik kanan pada Project.
2. Pilih Properties.
3. Pilih Run.
4. Pada bagian Main Class, masukkan:

id.desa.app.Main

5. Klik Apply, lalu OK.
6. Jalankan aplikasi dengan menekan F6.
