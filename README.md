# Sistem Penitipan dan Perawatan Kucing

Aplikasi desktop Java (Swing, NetBeans) untuk admin tempat penitipan kucing: login, mengelola data kucing, mencatat penitipan, dan melihat riwayat.
Struktur data utama: **Singly Linked List buatan sendiri**. Penyimpanan permanen: **PostgreSQL**.

## Dokumentasi

- [Instalasi dan konfigurasi PostgreSQL](docs/PANDUAN_POSTGRESQL.md)
- [Arsitektur, fungsi file, dan urutan pemanggilan](docs/ARSITEKTUR_DAN_ALUR.md)
- [Panduan penggunaan dan presentasi](docs/PANDUAN_PENGGUNAAN.md)
- [Cara menjalankan pengujian](docs/PENGUJIAN.md)
- [File yang aman untuk GitHub](docs/KEAMANAN_REPOSITORY.md)

Pengaturan NetBeans saat ini menggunakan **source/target Java 24**; gunakan JDK 24 atau JDK kompatibel yang mendukung target tersebut. Kompilasi langsung dengan JDK 17 juga telah diuji, menggunakan perintah pada panduan pengujian. Driver JDBC harus disediakan sendiri karena berkas JAR tidak disertakan dalam Git.

## 1. Cara menjalankan

Langkah lengkap ada di `docs/PANDUAN_POSTGRESQL.md`. Ringkasnya:

1. Buat database `penitipan_kucing`, lalu jalankan `database/skema.sql` di pgAdmin.
2. Letakkan `postgresql-42.7.14.jar` di folder `lib`.
3. Salin `konfigurasi.example.properties` menjadi `konfigurasi.properties`, lalu isi `db.password` lokal. File konfigurasi asli tidak diunggah ke GitHub.
4. Buka project di NetBeans, **Clean and Build**, lalu **Run** (kelas utama: `penitipankucing.Main`).
5. Daftar akun lewat **Register**, lalu login.

## 2. Isi folder

| Lokasi | Isinya |
|---|---|
| `src/penitipankucing/Main.java` | Titik masuk: memuat data dari database, lalu membuka `LoginForm`. |
| `model/` | Data dan aturannya: `Kucing`, `Pemilik`, `Penitipan`, `Akun` (+ `Periksa`, pemeriksaan "wajib diisi"). |
| `strukturdata/` | `KucingLinkedList` dan `PenitipanLinkedList` dengan node khusus, head, tail, dan next. |
| `service/` | Logika aplikasi: `PengelolaKucing`, `PengelolaAkun`, dan kelas penyimpanan ke PostgreSQL. |
| `view/` | Tampilan Swing: `LoginForm`, `RegisterForm`, `DashboardForm` (satu jendela utama) dan panel `BerandaPanel`, `KucingPanel`, `PenitipanPanel`, `RiwayatPanel`. |
| `database/skema.sql` | Perintah SQL pembuat tabel `akun`, `kucing`, `penitipan`. |
| `konfigurasi.properties` | Alamat, user, dan password database. |
| `docs/` | `PRD_v1.2.md` (kebutuhan aplikasi) dan `PANDUAN_POSTGRESQL.md`. |

Berkas `.form` di folder `view/` dibuat oleh GUI Builder NetBeans. Bagian kode bertanda `GEN-BEGIN ... GEN-END` dibuat otomatis oleh NetBeans, jangan diubah dengan tangan; kode buatan sendiri ada di luar bagian itu.

## 3. Alur kerja (dari layar sampai database)

```
KucingPanel / PenitipanPanel / RiwayatPanel
   -> PengelolaKucing (aturan aplikasi dan linked list)
        -> PenyimpananKucing (SQL kucing dan penitipan)
             -> KoneksiDatabase (koneksi PostgreSQL)

LoginForm / RegisterForm
   -> PengelolaAkun (validasi, login, register, dan SQL akun)
        -> KoneksiDatabase (koneksi PostgreSQL)
```

- Saat aplikasi dibuka, `Main` memanggil `PengelolaKucing.inisialisasi()`. Isi tabel `kucing` dan `penitipan` dibaca lalu dimasukkan ke linked list.
- Setiap tambah, ubah, atau hapus: `PengelolaKucing` memvalidasi data, memanggil SQL untuk data tersebut, lalu memperbarui linked list setelah SQL berhasil. Jika SQL gagal, objek di memori belum diubah.
- Edit detail dan status penitipan dijalankan dalam satu UPDATE agar tersimpan bersama.
- `DashboardForm` adalah satu jendela dengan sidebar. Isi di sebelah kanan berganti-ganti memakai `CardLayout` (Beranda, Data Kucing, Penitipan, Riwayat).

## 4. linked list

`PengelolaKucing` menyimpan `KucingLinkedList daftar`. Setiap `Kucing` juga memiliki `PenitipanLinkedList` untuk daftar penitipannya.

- `tambah(kucing)` menambahkan data ke akhir daftar.
- `hapus(kucing)` menghapus objek yang dipilih.
- `getJumlah()` menghitung jumlah data.
- `for (Kucing k : daftar.toArray())` menelusuri data untuk pencarian dan perhitungan.
- `toArray()` menghasilkan array untuk kebutuhan tampilan yang sudah memakai `Kucing[]`. Penyimpanan utama di memori tetap linked list.

Implementasi berada di `strukturdata/KucingLinkedList.java` dan `strukturdata/PenitipanLinkedList.java`. Setiap node berisi data dan `next`. `head` menunjuk node pertama dan `tail` node terakhir. Tambah di akhir O(1); pencarian dan penghapusan berdasarkan data O(n). Array hanya digunakan sebagai keluaran untuk tampilan, bukan penyimpanan utama. Tidak menggunakan koleksi list bawaan Java.

## 5. Aturan penting aplikasi

- ID kucing dibuat otomatis (K001, K002, ...), ID penitipan juga (P001, P002, ...).
- Satu kucing hanya boleh punya **satu penitipan aktif** (status "Sedang Dititipkan"). Penitipan baru ditolak sampai yang aktif ditandai selesai.
- Kucing yang masih punya penitipan aktif **tidak boleh dihapus**. Jika kucing dihapus, riwayat penitipannya ikut terhapus.
- Tanggal keluar tidak boleh sebelum tanggal masuk. Nomor telepon 10-15 digit (boleh diawali `+`).
- Halaman Riwayat menampilkan penitipan berstatus "Selesai" dan hanya untuk membaca. Data tersebut masih dapat dikelola dari halaman Penitipan.

## 6. Login dan keamanan

- Password tidak disimpan apa adanya. `PengelolaAkun` membuat **salt acak** 16 byte, lalu menyimpan **hash SHA-256 (salt + password)** dalam bentuk Base64 di tabel `akun`.
- Saat login, password yang diketik di-hash lagi dengan salt yang sama lalu dibandingkan dengan hash tersimpan.
- Query yang menerima input pengguna memakai parameter `PreparedStatement` (tanda `?`), sehingga nilai input tidak digabungkan ke teks SQL.

## 7. Penyimpanan ke PostgreSQL (`service/`)

| Kelas | Tugas |
|---|---|
| `PengelolaKucing` | Mengelola linked list, validasi operasi kucing/penitipan, pencarian, dan ringkasan. |
| `PengelolaAkun` | Menangani validasi register, hash password, login/logout, dan query tabel akun dalam satu file. |
| `PenyimpananKucing` | Membaca kucing dan penitipan menjadi linked list; menjalankan INSERT, UPDATE, atau DELETE hanya pada data yang dipilih. |
| `KoneksiDatabase` | Membaca konfigurasi, membuka koneksi JDBC, dan menerjemahkan error database. |

Bagian service disederhanakan menjadi empat file. Interface penyimpanan terpisah tidak dipakai lagi;
data salt/hash akun menjadi kelas kecil `DataLogin` yang hanya digunakan di dalam `PengelolaAkun`.
Interface `Halaman` tetap digunakan untuk panel Dashboard.

## 8. Pertanyaan yang mungkin ditanyakan dosen

**Di mana linked list dipakai?** Pada atribut `daftar` di `PengelolaKucing`, dan daftar penitipan pada setiap objek `Kucing`.

**Kenapa masih perlu database?** linked list hanya berada di memori dan hilang ketika aplikasi ditutup. PostgreSQL menyimpan data permanen untuk dimuat kembali saat aplikasi dibuka.

**Apa alur menambah kucing?** Tombol Tambah membaca form, membuat objek Kucing (validasi model), lalu memanggil `PengelolaKucing.tambahKucing()`. Pengelola mengecek ID, memanggil `PenyimpananKucing.tambahKucing()` untuk INSERT, lalu `daftar.tambah(kucing)`. Panel kemudian menampilkan ulang tabel.

**Apa alur mengubah dan menghapus?** Pengelola memeriksa aturan, penyimpanan menjalankan UPDATE/DELETE dengan WHERE ID, kemudian pengelola mengubah/menghapus objek di linked list. Data lain tidak ditulis ulang. Menghapus kucing juga menghapus riwayat miliknya melalui relasi ON DELETE CASCADE.

**Kenapa password tidak bisa dilihat di database?** Yang disimpan hanya salt dan hash SHA-256. Hash tidak bisa dikembalikan ke password asli; login dilakukan dengan membandingkan hash.

**Apa fungsi `PreparedStatement`?** Nilai dikirim sebagai parameter (`?`), bukan disambung ke teks SQL, sehingga masukan pengguna tidak bisa menyisipkan perintah SQL.

**Apa fungsi transaksi pada `jalankan()`?** SQL disahkan dengan `commit()` setelah tepat satu data terkena operasi. Jika SQL gagal atau data target sudah hilang, transaksi dibatalkan dengan `rollback()` dan pesan gagal diteruskan ke layar.

**Apa bedanya `PengelolaKucing` dan `KucingPanel`?** `KucingPanel` hanya tampilan (membaca isi form, menampilkan tabel dan pesan). Aturan dan perubahan data ada di `PengelolaKucing`.

**Apa itu validasi?** Pemeriksaan isian sebelum disimpan: di model (misalnya nama wajib diisi, umur tidak negatif, tanggal keluar tidak sebelum masuk) dan di `PengelolaAkun` (format email, telepon, username, password).

## 9. Skenario uji manual (untuk demo)

| No | Skenario | Hasil yang diharapkan |
|---|---|---|
| 1 | Register akun baru, lalu login | Masuk ke Dashboard |
| 2 | Login dengan password salah | Muncul pesan gagal, tidak masuk |
| 3 | Tambah kucing dengan nama kosong | Ditolak dengan pesan "wajib diisi" |
| 4 | Tambah kucing yang valid | Muncul di tabel dengan ID otomatis |
| 5 | Cari kucing berdasarkan nama | Tabel hanya menampilkan yang cocok |
| 6 | Ubah data kucing | Perubahan tampil di tabel |
| 7 | Tambah penitipan untuk kucing | Status "Sedang Dititipkan" |
| 8 | Tambah penitipan kedua untuk kucing yang sama | Ditolak karena masih ada penitipan aktif |
| 9 | Hapus kucing yang masih dititipkan | Ditolak |
| 10 | Tandai penitipan selesai | Status "Selesai" dan muncul di Riwayat |
| 11 | Tutup lalu buka lagi aplikasi | Semua data masih ada (tersimpan di PostgreSQL) |

## 10. Pengujian perubahan linked list

Tes logika: `test/penitipankucing/service/UjiPengelola.java`.
Tes PostgreSQL asli: `test/penitipankucing/service/UjiPostgreSQL.java`.
Tes PostgreSQL memakai schema sementara, membersihkannya setelah pengujian, serta memeriksa bahwa isi tabel utama dan konfigurasi asli tidak berubah.

Hasil verifikasi: tes logika lulus dan 33 pemeriksaan PostgreSQL 18 lulus, termasuk kegagalan INSERT/UPDATE, edit detail beserta status secara utuh, perubahan ID beserta relasinya, penghapusan riwayat, dan bukti bahwa baris lain tidak ditulis ulang.

Aplikasi memuat data saat mulai berjalan. Perubahan dari aplikasi lain belum otomatis terlihat; buka ulang aplikasi untuk memuatnya. ID otomatis masih dihitung dari nomor terbesar dalam memori, dengan constraint database sebagai penjaga duplikasi.

`docs/PRD_v1.2.md` dipertahankan sebagai rancangan awal. README ini menjelaskan implementasi terbaru berdasarkan keputusan menggunakan linked list dan PostgreSQL.
