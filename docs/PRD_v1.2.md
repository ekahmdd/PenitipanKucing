> **Arsip rancangan awal.** Keputusan terbaru pengguna mewajibkan linked list buatan sendiri tanpa koleksi list bawaan dan memakai PostgreSQL dengan INSERT/UPDATE/DELETE per data. Alur, struktur folder, dan panduan implementasi terkini ada di [README](../README.md). Isi PRD awal di bawah dipertahankan untuk referensi.

# PRODUCT REQUIREMENTS DOCUMENT (PRD)
# Sistem Informasi Penitipan dan Perawatan Kucing

**Versi:** 1.2  
**Platform:** Desktop Application  
**Bahasa Pemrograman:** Java  
**IDE:** Apache NetBeans 26  
**GUI:** Java Swing – JFrame Form (GUI Builder)  
**Jenis Project:** Java Ant Project  
**Penyimpanan Data:** File lokal  
**Struktur Data Utama:** Singly Linked List  
**Pengembang:** Individu

---

## 1. Gambaran Umum

Sistem Informasi Penitipan dan Perawatan Kucing merupakan aplikasi desktop yang digunakan untuk membantu pengelolaan data kucing yang dititipkan serta informasi perawatannya.

Aplikasi ini dibuat untuk mempermudah pencatatan data kucing, pemilik, informasi penitipan, dan status penitipan. Pengelolaan data dilakukan melalui antarmuka grafis menggunakan Java Swing.

Aplikasi menggunakan struktur data Singly Linked List yang dibuat secara manual untuk mengelola kumpulan data kucing. Data disimpan secara lokal agar tetap tersedia ketika aplikasi ditutup dan dibuka kembali.

## 2. Tujuan Aplikasi

1. Mempermudah pencatatan data kucing dan pemilik.
2. Mengelola informasi penitipan kucing.
3. Mempermudah pencarian, perubahan, dan penghapusan data.
4. Menampilkan informasi status penitipan.
5. Menerapkan konsep OOP dan Singly Linked List dalam aplikasi Java.
6. Menerapkan penyimpanan data menggunakan file lokal.

## 3. Target Pengguna

Aplikasi ditujukan untuk satu jenis pengguna, yaitu admin atau petugas penitipan kucing.

Admin dapat mengelola seluruh data melalui aplikasi setelah berhasil login.

## 4. Ruang Lingkup Fitur

### 4.1 Login dan Logout

- Menampilkan halaman login.
- Meminta username dan password.
- Melakukan validasi data login.
- Menampilkan pesan apabila login gagal.
- Mengarahkan pengguna ke dashboard apabila login berhasil.
- Menyediakan fitur logout.

Untuk versi awal, akun admin dapat menggunakan akun bawaan yang ditentukan dalam konfigurasi aplikasi.

### 4.2 Dashboard

Dashboard menampilkan ringkasan informasi:

- Total data kucing.
- Jumlah kucing yang sedang dititipkan.
- Jumlah penitipan yang sudah selesai.
- Jumlah data kucing yang tercatat.

Dashboard juga menyediakan navigasi menuju halaman pengelolaan data.

### 4.3 Manajemen Data Kucing

Admin dapat melakukan operasi CRUD (Create, Read, Update, Delete).

Informasi yang dicatat:

| Field | Keterangan |
|---|---|
| ID Kucing | Identitas unik setiap kucing |
| Nama Kucing | Nama kucing |
| Jenis Kelamin | Jantan atau Betina |
| Ras | Ras atau jenis kucing |
| Umur | Umur kucing |
| Warna | Warna bulu |
| Nama Pemilik | Nama pemilik kucing |
| Nomor Telepon | Kontak pemilik |

Fitur:
- Menambahkan data kucing.
- Menampilkan seluruh data kucing.
- Mengubah data kucing.
- Menghapus data kucing.
- Mencari kucing berdasarkan ID atau nama.
- Memeriksa ID agar tidak duplikat.

### 4.4 Manajemen Penitipan dan Perawatan

Admin dapat mencatat informasi penitipan untuk kucing yang sudah terdaftar.

Informasi penitipan meliputi:

| Field | Keterangan |
|---|---|
| ID Penitipan | Identitas unik penitipan |
| ID Kucing | Kucing yang dititipkan |
| Tanggal Masuk | Tanggal mulai penitipan |
| Tanggal Keluar | Rencana tanggal selesai penitipan |
| Jenis Perawatan | Jenis layanan yang diberikan |
| Catatan | Catatan tambahan |
| Status | Sedang Dititipkan atau Selesai |

Jenis perawatan dapat berupa:
- Penitipan biasa.
- Grooming.
- Pemberian makan.
- Perawatan kebersihan.

Fitur:
- Menambahkan data penitipan.
- Melihat data penitipan.
- Mengubah informasi penitipan.
- Mengubah status menjadi selesai.
- Mencari data penitipan.
- Menampilkan penitipan berdasarkan status.

**Batasan:** Satu kucing hanya memiliki satu data penitipan aktif pada satu waktu. Data penitipan yang sudah selesai tetap dapat dilihat melalui halaman riwayat.

### 4.5 Riwayat Penitipan

Halaman riwayat menampilkan data penitipan yang sudah selesai.

Informasi yang ditampilkan:
- ID penitipan.
- Nama kucing.
- Nama pemilik.
- Tanggal masuk.
- Tanggal keluar.
- Jenis perawatan.
- Status penitipan.

Admin dapat mencari riwayat berdasarkan nama kucing atau ID penitipan.

## 5. Rancangan Halaman JFrame

Aplikasi memiliki halaman berikut:

### 5.1 LoginForm
Komponen:
- Label judul aplikasi.
- TextField username.
- PasswordField password.
- Button login.
- Label pesan kesalahan.

### 5.2 DashboardForm
Komponen:
- Sidebar navigasi.
- Informasi akun admin.
- Ringkasan jumlah data kucing.
- Ringkasan penitipan aktif.
- Ringkasan penitipan selesai.
- Tombol menuju halaman data kucing.
- Tombol menuju halaman penitipan.
- Tombol menuju riwayat.
- Tombol logout.

### 5.3 KucingForm
Komponen:
- TextField ID kucing.
- TextField nama kucing.
- ComboBox jenis kelamin.
- TextField ras.
- TextField umur.
- TextField warna.
- TextField nama pemilik.
- TextField nomor telepon.
- Tabel data kucing.
- Tombol tambah, ubah, hapus, reset.
- TextField pencarian.

### 5.4 PenitipanForm
Komponen:
- TextField ID penitipan.
- ComboBox pilihan kucing.
- Date input tanggal masuk.
- Date input tanggal keluar.
- ComboBox jenis perawatan.
- TextArea catatan.
- ComboBox status.
- Tabel data penitipan.
- Tombol tambah, ubah, hapus, reset.
- TextField pencarian.

### 5.5 RiwayatForm
Komponen:
- Tabel riwayat penitipan.
- TextField pencarian.
- Tombol kembali ke dashboard.

Seluruh halaman harus dibuat menggunakan **JFrame Form melalui NetBeans GUI Builder**. Setiap JFrame Form harus memiliki pasangan file `.java` dan `.form` agar dapat dibuka melalui tab Design dan Source.

## 6. Alur Penggunaan Aplikasi

1. Admin membuka aplikasi.
2. Sistem menampilkan LoginForm.
3. Admin memasukkan username dan password.
4. Jika benar, sistem membuka DashboardForm.
5. Admin dapat memilih menu Data Kucing untuk mengelola data kucing.
6. Admin dapat memilih menu Penitipan untuk mencatat penitipan dan perawatan.
7. Admin dapat membuka Riwayat untuk melihat penitipan yang sudah selesai.
8. Admin melakukan logout.
9. Sistem kembali ke halaman login.

## 7. Struktur Data dan Konsep OOP

### 7.1 Singly Linked List

Struktur data utama yang digunakan adalah Singly Linked List yang dibuat secara manual tanpa menggunakan `java.util.LinkedList`.

Setiap node menyimpan satu objek kucing dan referensi menuju node berikutnya.

Operasi yang wajib tersedia:

- `tambah()` untuk menambahkan data.
- `cariById()` untuk mencari berdasarkan ID.
- `cariByNama()` untuk mencari berdasarkan nama.
- `ubah()` untuk memperbarui data.
- `hapus()` untuk menghapus data.
- `getJumlah()` untuk mendapatkan jumlah data.
- `isKosong()` untuk memeriksa apakah list kosong.

Implementasi harus menangani penghapusan node pertama, node tengah, dan node terakhir.

### 7.2 Penerapan OOP

Terapkan konsep OOP secara wajar:

- Encapsulation pada atribut model menggunakan hak akses `private`.
- Constructor untuk membuat objek.
- Getter dan setter untuk mengakses atribut.
- Pemisahan class berdasarkan tanggung jawab.
- Relasi antarobjek untuk data kucing, pemilik, dan penitipan.

Jangan memaksakan inheritance atau polymorphism jika tidak memiliki kegunaan yang jelas.

## 8. Rancangan Struktur Package

Gunakan struktur package berikut:

```text
penitipankucing/
├── Main.java
├── model/
│   ├── Kucing.java
│   ├── Pemilik.java
│   └── Penitipan.java
├── strukturdata/
│   ├── NodeKucing.java
│   └── KucingLinkedList.java
├── service/
│   ├── AuthService.java
│   └── FileDataService.java
└── view/
    ├── LoginForm.java
    ├── DashboardForm.java
    ├── KucingForm.java
    ├── PenitipanForm.java
    └── RiwayatForm.java
```

Class tambahan boleh dibuat apabila memang dibutuhkan, tetapi hindari pembagian class yang terlalu berlebihan.

## 9. Penyimpanan Data

Aplikasi menggunakan penyimpanan file lokal dengan Java Serialization.

Lokasi penyimpanan utama:

```text
data/kucing.dat
```

Ketentuan:
- Data harus disimpan ketika terjadi perubahan.
- Data harus dimuat kembali ketika aplikasi dijalankan.
- Aplikasi harus dapat berjalan ketika file data belum tersedia.
- Buat folder `data` secara otomatis jika belum tersedia.
- Tangani kesalahan ketika file gagal dibaca atau disimpan.
- Jangan menghapus data lama ketika aplikasi dibuka kembali.

Objek yang disimpan harus mendukung `Serializable`.

## 10. Validasi Input

Validasi yang wajib diterapkan:

1. Field wajib tidak boleh kosong.
2. ID kucing tidak boleh duplikat.
3. ID penitipan tidak boleh duplikat.
4. Umur harus berupa angka yang valid.
5. Nomor telepon hanya menerima format yang sesuai.
6. Tanggal keluar tidak boleh lebih awal daripada tanggal masuk.
7. Kucing yang dipilih harus sudah terdaftar.
8. Kucing yang masih memiliki penitipan aktif tidak boleh dibuatkan penitipan aktif kedua.
9. Penghapusan data harus meminta konfirmasi.
10. Pesan kesalahan harus mudah dipahami pengguna.

## 11. Desain Antarmuka

Gunakan desain desktop yang sederhana, rapi, dan konsisten.

Ketentuan:
- Warna utama dapat menggunakan kombinasi biru tua dan putih.
- Sidebar digunakan sebagai navigasi.
- Tabel memiliki judul kolom yang jelas.
- Tombol memiliki nama yang mudah dipahami.
- Form tidak terlalu padat.
- Ukuran komponen konsisten.
- Setiap halaman memiliki judul.
- Gunakan font yang mudah dibaca.

Desain tidak perlu terlalu kompleks, tetapi harus terlihat seperti aplikasi desktop yang siap digunakan.

## 12. Batasan Aplikasi

Fitur berikut tidak termasuk dalam versi ini:

- Pembayaran dan transaksi keuangan.
- Booking online.
- Integrasi internet atau cloud.
- Database MySQL.
- Multi-user dan hak akses bertingkat.
- Diagnosis penyakit.
- Resep atau pemberian obat medis.
- Pengelolaan hewan selain kucing.
- Notifikasi otomatis.

## 13. Kriteria Pengujian

Aplikasi dinyatakan memenuhi kebutuhan apabila:

1. Aplikasi dapat dibuka dan dijalankan melalui NetBeans 26.
2. Project dapat melakukan Clean and Build tanpa error.
3. Seluruh JFrame Form dapat dibuka pada tab Design dan Source.
4. Login berhasil dengan akun yang benar.
5. Login gagal memberikan pesan yang sesuai.
6. Data kucing dapat ditambahkan.
7. Data kucing dapat ditampilkan dalam tabel.
8. Data kucing dapat dicari, diubah, dan dihapus.
9. ID duplikat ditolak.
10. Data penitipan dapat ditambahkan dan diubah.
11. Status penitipan dapat diubah menjadi selesai.
12. Riwayat penitipan dapat ditampilkan.
13. Singly Linked List berjalan sesuai operasi yang ditentukan.
14. Data tetap tersedia setelah aplikasi ditutup dan dibuka kembali.
15. Aplikasi tidak mengalami crash ketika input tidak valid.

## 14. Ketentuan Hasil Akhir

Claude harus menghasilkan satu project Java Ant NetBeans yang lengkap dan dapat langsung dibuka.

Hasil akhir wajib mencakup:

- Source code lengkap.
- Seluruh JFrame Form beserta file `.form`.
- Struktur package yang rapi.
- Implementasi Singly Linked List sendiri.
- Penyimpanan data lokal.
- Validasi input.
- File konfigurasi NetBeans.
- README berisi cara menjalankan aplikasi.
- Pengujian fitur utama.

Project harus diberikan dalam bentuk ZIP dengan struktur folder yang benar.

**Penting:** Jangan hanya memberikan potongan kode atau contoh tampilan. Hasil akhirnya harus berupa project yang benar-benar dapat dibuka, diedit melalui GUI Builder, dan dijalankan di Apache NetBeans 26.

## 15. Prioritas Pengerjaan

Pengerjaan dilakukan secara bertahap:

**Tahap 1 – Struktur Dasar**
- Membuat project Java Ant.
- Membuat package.
- Membuat model.
- Membuat Singly Linked List.
- Menguji operasi Linked List.

**Tahap 2 – Penyimpanan Data**
- Membuat FileDataService.
- Menyimpan dan membaca data lokal.
- Menguji persistensi data.

**Tahap 3 – GUI dan Login**
- Membuat LoginForm.
- Membuat DashboardForm.
- Menghubungkan login dengan dashboard.

**Tahap 4 – Pengelolaan Data**
- Membuat KucingForm.
- Membuat PenitipanForm.
- Membuat RiwayatForm.
- Menghubungkan seluruh form dengan service dan struktur data.

**Tahap 5 – Pengujian dan Penyelesaian**
- Menguji seluruh fitur.
- Memperbaiki bug.
- Memastikan semua `.form` dapat diedit melalui Design.
- Melakukan Clean and Build.
- Menyiapkan ZIP final dan dokumentasi.

---

**Akhir Dokumen PRD Versi 1.2**
