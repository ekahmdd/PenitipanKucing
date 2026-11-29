# File yang aman untuk GitHub

## Yang disertakan

Kode Java, desain `.form`, skema pembuat tabel, pengujian dengan data contoh, konfigurasi build bersama, dokumentasi, dan `konfigurasi.example.properties` tanpa password.

Skema SQL mendefinisikan struktur tabel; isi database pengguna tidak diperlukan untuk menjalankan project dari repository.

## Yang tidak disertakan

`.gitignore` mengecualikan:

- `konfigurasi.properties` yang berisi kredensial lokal.
- `.env` dan variasinya, kecuali `.env.example`.
- `nbproject/private`, `data`, `.aws`, `.codex`, dan `.agents`.
- Hasil build/dist, file class/JAR, log, ZIP, CSV, serta cadangan `.bak`, `.backup`, `.dump`, dan `.sql.gz`.
- Berkas kunci/keystore seperti `.pem`, `.key`, `.p12`, `.pfx`, dan `.jks`.

Driver JDBC di folder lib tetap tersedia lokal, tetapi tidak diunggah. Pengguna repository perlu menyediakan driver sendiri sesuai README.

## Pemeriksaan sebelum commit/push

```powershell
git status --short
git diff --cached --name-only
git diff --cached
git check-ignore konfigurasi.properties nbproject/private/private.properties lib/postgresql-42.7.14.jar
```

Tinjau isi file yang benar-benar masuk staging, termasuk dokumen dan data contoh. Jangan gunakan `git add -f` untuk memasukkan file rahasia. Hindari screenshot berisi identitas pelanggan, password, atau isi database nyata.

`.gitignore` hanya mengabaikan file yang belum dilacak. Jika rahasia pernah masuk commit, menghapusnya pada commit berikutnya tidak menghapus salinannya dari riwayat. Ganti kredensial yang terpapar dan tangani riwayat sebelum membagikan repository. Repository private tetap tidak boleh menjadi tempat menyimpan password database.

## Membuka project hasil clone

Salin `konfigurasi.example.properties` menjadi `konfigurasi.properties` di komputer sendiri, lalu isi pengaturan lokal. Jangan menimpa konfigurasi lokal yang masih dipakai. Ikuti [panduan PostgreSQL](PANDUAN_POSTGRESQL.md) untuk membuat database dan memasang driver.

## Batas keamanan aplikasi saat ini

Password admin disimpan sebagai salt dan hash SHA-256; Base64 hanya pengodean byte menjadi teks. Implementasi ini merupakan bagian project pembelajaran, bukan klaim autentikasi siap produksi. Jika dikembangkan untuk penggunaan produksi, hashing password perlu dirancang ulang menggunakan algoritma khusus password beserta migrasi akun. Tidak ada perubahan mekanisme autentikasi dalam pekerjaan dokumentasi ini.
