# Panduan Memakai PostgreSQL untuk Aplikasi Penitipan Kucing

Aplikasi memakai database **PostgreSQL** untuk semua data: kucing, penitipan, dan akun admin.
Saat aplikasi berjalan, data bekerja di **linked list** (memori); database dipakai untuk menyimpan data secara permanen.

Pengaturan koneksi ada di `konfigurasi.properties` (di folder project): `db.url`, `db.user`, dan `db.password`.

## A. Persiapan satu kali

1. **Pasang PostgreSQL dan pgAdmin 4**, ingat password user `postgres`.
2. **Buat database** `penitipan_kucing` di pgAdmin (Encoding UTF8, Template template0).
3. **Siapkan driver JDBC**: letakkan file `postgresql-42.7.14.jar` di folder `lib` di dalam folder project (sejajar dengan `src` dan `nbproject`).
4. **Buat tabel**: di pgAdmin buka Query Tool pada database `penitipan_kucing`, tempel isi `database/skema.sql`, lalu tekan F5. Hasilnya tiga tabel: `akun`, `kucing`, `penitipan`.
5. **Isi password**: salin `konfigurasi.example.properties` menjadi `konfigurasi.properties`, lalu buka `konfigurasi.properties` (tab **Files** di NetBeans) dan isi `db.password=` dengan password PostgreSQL Anda.
6. Di NetBeans jalankan **Clean and Build** (Shift+F11) untuk memastikan project dan driver terbaca.

## B. Menjalankan aplikasi

1. Pastikan PostgreSQL menyala (layanan Windows), lalu jalankan aplikasi (**Run Project**, F6).
2. Database masih kosong, jadi daftar akun admin lewat tombol **Register**, lalu login.
3. Coba tambah, ubah, dan hapus data, lalu tandai satu penitipan selesai.
4. Tutup aplikasi dan buka lagi. Semua data harus masih ada.
5. Periksa di pgAdmin (Query Tool pada `penitipan_kucing`):

```sql
SELECT * FROM kucing ORDER BY urutan;
SELECT * FROM penitipan ORDER BY urutan;
SELECT username, nama, email FROM akun;
```

## C. Cadangan sebelum demo

Karena aplikasi sepenuhnya bergantung pada PostgreSQL, buat cadangan sebelum demo: di pgAdmin klik kanan database `penitipan_kucing`, pilih **Backup...**, simpan file `.backup`. Pastikan juga PostgreSQL menyala sebelum membuka aplikasi.

## D. Jika ada masalah

Pesan di bawah muncul di dialog saat aplikasi dibuka.

| Pesan | Penyebab | Cara memperbaiki |
|---|---|---|
| Driver JDBC PostgreSQL tidak ditemukan | Jar belum ada di `lib` atau tidak terbaca | Letakkan `postgresql-42.7.14.jar` di folder `lib`, lalu Clean and Build |
| User atau password database salah | `db.password` kosong atau salah | Isi `db.password` di `konfigurasi.properties` |
| Database tidak ditemukan | Database belum dibuat | Buat `penitipan_kucing` di pgAdmin |
| Tabel belum dibuat | `skema.sql` belum dijalankan | Jalankan `database/skema.sql` di pgAdmin |
| Tidak dapat terhubung ke server PostgreSQL | Server mati atau `db.url` salah | Nyalakan PostgreSQL (layanan Windows), periksa `db.url` |

Mengosongkan semua tabel (**menghapus semua data di database**):

```sql
DELETE FROM penitipan;
DELETE FROM kucing;
DELETE FROM akun;
```

## E. Catatan keamanan

- `db.password` tersimpan sebagai teks biasa di `konfigurasi.properties`. Itu cukup untuk demo di laptop sendiri.
- `konfigurasi.properties` dikecualikan dari Git. Bagikan `konfigurasi.example.properties` yang tidak berisi password. Jika membagikan ZIP secara manual, keluarkan konfigurasi asli dan data pribadi; `.gitignore` tidak menyaring ZIP yang dibuat lewat File Explorer.
- Lihat [aturan file GitHub](KEAMANAN_REPOSITORY.md) untuk pemeriksaan staging dan riwayat Git.
- Password akun admin aplikasi tidak pernah tersimpan apa adanya; yang disimpan hanya salt dan hash.
