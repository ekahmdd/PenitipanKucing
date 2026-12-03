# Panduan penggunaan dan presentasi

## Sebelum menjalankan

Ikuti [panduan PostgreSQL](PANDUAN_POSTGRESQL.md). Siapkan driver JDBC, konfigurasi lokal, dan tabel database. Tidak ada akun bawaan; buat akun melalui Register. Password admin aplikasi berbeda dari password koneksi PostgreSQL.

## Langkah penggunaan

1. Jalankan kelas utama `penitipankucing.Main` melalui Run Project NetBeans. Tunggu pemuatan database dan layar login.
2. Klik Daftar untuk membuat akun. Isi nama, email, telepon, username, password, dan konfirmasi. Password minimal enam karakter dengan huruf dan angka. Setelah berhasil, login menggunakan username atau email.
3. Buka Data Kucing. Isi identitas dan pemilik, lalu Tambah. Nama dan isian wajib tidak boleh kosong; umur tidak boleh negatif; telepon 10–15 digit, boleh diawali `+`.
4. Cari berdasarkan ID, nama, atau pemilik. Pilih baris untuk mengisi form, lalu Ubah jika diperlukan. Reset hanya membersihkan form dan pilihan.
5. Buka Penitipan. Pilih kucing terdaftar, isi tanggal masuk/keluar, jenis perawatan, catatan, dan status yang sesuai. Tanggal keluar tidak boleh sebelum masuk.
6. Untuk penitipan aktif, klik Selesai setelah pelayanan berakhir. Status berubah; tanggal keluar tetap sesuai isian.
7. Buka Riwayat untuk melihat penitipan selesai. Data tersebut tetap dapat dikelola melalui halaman Penitipan.
8. Buka Beranda untuk melihat jumlah kucing, penitipan aktif, dan penitipan selesai.
9. Logout untuk mengakhiri sesi admin. Data tetap tersimpan di PostgreSQL.

## Perilaku yang perlu diketahui

| Tindakan | Perilaku |
|---|---|
| Menambah penitipan aktif kedua untuk kucing sama | Ditolak sampai yang sebelumnya selesai. |
| Menghapus kucing yang masih dititipkan | Ditolak. |
| Menghapus kucing tanpa penitipan aktif | Kucing dan seluruh riwayat miliknya terhapus. |
| Menghapus penitipan | Data penitipan tersebut terhapus dari daftar dan riwayat. |
| Mengaktifkan kembali penitipan selesai lewat edit | Ditolak. Buat penitipan baru untuk kunjungan berikutnya. |
| SQL gagal | Pesan gagal muncul; perubahan operasi tersebut belum diterapkan ke memori. |
| Mengganti panel | Tampilan disegarkan dari data pengelola di memori. |

## Urutan demo ujian

Gunakan data contoh, bukan data pelanggan sungguhan, untuk demo penghapusan.

1. Login dan jelaskan perbedaan akun admin dengan pemilik kucing.
2. Tambahkan kucing contoh Milo milik Budi.
3. Cari Milo, ubah nama atau warna, lalu tunjukkan perubahan tabel.
4. Buat penitipan aktif untuk Milo.
5. Tunjukkan bahwa penitipan aktif kedua dan hapus kucing aktif ditolak.
6. Tandai penitipan selesai, lalu buka Riwayat dan Beranda.
7. Tutup dan buka aplikasi kembali untuk menunjukkan penyimpanan permanen.

## Kalimat pembuka presentasi

“Aplikasi ini membantu admin mengelola kucing dan penitipannya. Antarmuka menggunakan Java Swing. Data selama aplikasi berjalan dikelola dengan linked list, sedangkan data permanen disimpan di PostgreSQL. Setiap perubahan divalidasi oleh pengelola, disimpan melalui SQL per data, kemudian diterapkan ke memori dan ditampilkan kembali.”

## Jawaban singkat untuk pertanyaan umum

| Pertanyaan | Jawaban |
|---|---|
| Mengapa linked list? | Memenuhi ketentuan tugas: data disimpan sebagai rantai node dengan referensi next buatan sendiri. |
| Mengapa masih perlu database? | Data memori hilang ketika proses berhenti; database menyimpan data permanen. |
| Apa fungsi service? | Memisahkan aturan dan penyimpanan dari event tampilan. |
| Di mana relasi satu ke banyak? | Satu Kucing mempunyai banyak Penitipan; database menghubungkannya melalui foreign key. |
| Apa perbedaan array dengan linked list? | Panjang array tetap setelah dibuat; linked list menambah node sesuai kebutuhan dan menelusuri next untuk mencapai data. |
| Apa isi tabel riwayat? | Tidak ada tabel khusus riwayat; tampilan menyaring penitipan berstatus Selesai. |
| Apa fungsi PreparedStatement? | Mengirim nilai input sebagai parameter SQL. |

Pelajari urutan file dan method lebih lanjut pada [arsitektur dan alur](ARSITEKTUR_DAN_ALUR.md).
