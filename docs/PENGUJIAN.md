# Pengujian

## Lingkungan dan persiapan

Jalankan perintah PowerShell dari folder utama project. Pastikan `java` dan `javac` tersedia pada PATH. Konfigurasi NetBeans menggunakan source/target 24, sedangkan kompilasi langsung berikut telah diuji dengan JDK 17. Perintah ini tidak menggunakan pengaturan compiler NetBeans.

## Kompilasi dan tes logika tanpa PostgreSQL

```powershell
New-Item -ItemType Directory -Force build/verifikasi | Out-Null
$sumberUji = @(Get-ChildItem src,test -Recurse -Filter *.java | ForEach-Object { $_.FullName })
javac -encoding UTF-8 -d build/verifikasi $sumberUji
if ($LASTEXITCODE -ne 0) { throw 'Kompilasi gagal' }
java -cp build/verifikasi penitipankucing.strukturdata.UjiLinkedList
if ($LASTEXITCODE -ne 0) { throw 'Pengujian linked list gagal' }
java -cp build/verifikasi penitipankucing.service.UjiPengelola
if ($LASTEXITCODE -ne 0) { throw 'Pengujian logika gagal' }
```

UjiPengelola memakai penyimpanan memori dan driver JDBC pengganti untuk akun. Cakupan meliputi CRUD, pencarian, ID duplikat, batas satu penitipan aktif, larangan hapus kucing aktif, riwayat, kegagalan simpan, register, login, dan logout. Konfigurasi sementara dibersihkan setelah tes.

## Tes integrasi PostgreSQL asli

Siapkan `lib/postgresql-42.7.14.jar`, konfigurasi lokal, serta database dengan tabel dari `database/skema.sql`. User PostgreSQL untuk tes harus dapat membuat dan menghapus schema di database tersebut. Gunakan database pengembangan yang tidak sedang diedit proses lain selama pemeriksaan.

Setelah kompilasi di atas:

```powershell
java -cp 'build/verifikasi;lib/postgresql-42.7.14.jar' penitipankucing.service.UjiPostgreSQL
if ($LASTEXITCODE -ne 0) { throw 'Pengujian PostgreSQL gagal' }
```

Tes membuat schema unik `uji_penitipan_<acak>` dan mengarahkan koneksi aplikasi ke schema itu. Tabel utama hanya dibaca untuk membandingkan sidik data sebelum/sesudah; perubahan uji berlangsung pada schema sementara. Blok pembersihan menghapus schema uji dan konfigurasi sementara, lalu memeriksa bahwa konfigurasi asli serta tabel utama tidak berubah.

Jika proses dihentikan paksa, blok pembersihan mungkin tidak sempat berjalan. Periksa schema berawalan `uji_penitipan_` di database pengembangan sebelum membersihkan sisa pengujian secara manual; jangan menghapus schema utama.

## Hasil yang sudah diverifikasi

Pada pengujian linked list tanggal 3 Desember 2026, tes struktur data dan logika lulus dan **33 pemeriksaan PostgreSQL 18 lulus**, termasuk:

- Register, login username/email, penolakan duplikasi dan password salah.
- Tambah, ubah, muat ulang, pencarian, dan penghapusan.
- Constraint satu penitipan aktif dan larangan hapus kucing aktif.
- Kegagalan INSERT/UPDATE tidak menerapkan perubahan objek memori.
- Detail dan status penitipan tersimpan atau gagal bersama.
- Perubahan ID induk mengikuti relasi penitipan.
- Penghapusan kucing menghapus riwayatnya melalui CASCADE.
- Nilai `urutan` dan `xmin` kucing lain tetap sama: baris tersebut tidak ditulis ulang.
- Schema uji dibersihkan, isi tabel utama dan konfigurasi asli tetap sama.

Ini adalah hasil pengujian sebelumnya, bukan jaminan hasil pada setiap lingkungan. Tes otomatis ini memanggil model/service; pemeriksaan interaksi tombol dan layout dilakukan terpisah melalui [skenario demo](PANDUAN_PENGGUNAAN.md).

UjiLinkedList memeriksa list kosong, urutan penambahan, penghapusan node awal/tengah/akhir, pengisian kembali setelah kosong, pencarian ID, penolakan data null, dan array keluaran pada kedua jenis linked list.

Verifikasi 6 Desember 2026: implementasi node khusus tanpa generic/Iterable lulus tes linked list, tes logika, dan 33 pemeriksaan PostgreSQL 18.
