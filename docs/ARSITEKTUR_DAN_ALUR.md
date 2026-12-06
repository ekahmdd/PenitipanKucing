# Arsitektur dan alur kode

Dokumen ini menjelaskan implementasi linked list dan PostgreSQL. PRD v1.2 adalah arsip rancangan awal.

## Pembagian tanggung jawab

```mermaid
flowchart TD
    V[Panel Swing] --> P[PengelolaKucing]
    P --> M[linked list dan objek model]
    P --> S[PenyimpananKucing]
    L[LoginForm / RegisterForm] --> A[PengelolaAkun]
    A --> K[KoneksiDatabase]
    S --> K
    K --> DB[(PostgreSQL)]
```

Tampilan membaca input dan menampilkan hasil. Model memvalidasi nilai objek. Pengelola memeriksa aturan antarobjek. Penyimpanan menjalankan SQL. KoneksiDatabase membaca pengaturan dan membuka koneksi JDBC. Akses SQL akun digabung dalam PengelolaAkun agar jumlah file tetap sederhana.

## Peta file sumber

Semua file berikut berada di `src/penitipankucing`.

| File | Tanggung jawab dan method penting |
|---|---|
| `Main.java` | `main()` memuat data melalui `inisialisasi()`, lalu membuka login pada thread Swing. |
| `strukturdata/KucingLinkedList.java` dan `strukturdata/PenitipanLinkedList.java` | Rantai node khusus: `tambah()`, `hapus()`, `getJumlah()`, `cariById()`, dan `toArray()`. |
| `model/Kucing.java` | Identitas kucing, objek Pemilik, dan linked list penitipan. `getPenitipanAktif()`, `tambahPenitipan()`, `perbarui()`. |
| `model/Pemilik.java` | Nama dan nomor telepon pemilik; memeriksa dan merapikan nomor telepon. |
| `model/Penitipan.java` | Satu kejadian penitipan: tanggal, layanan, catatan, status. `isAktif()`, `setTanggal()`, `selesaikan()`. |
| `model/Akun.java` | Profil admin aktif; tidak membawa password atau hash. |
| `model/Periksa.java` | Pemeriksaan teks wajib melalui `wajib()`. |
| `service/PengelolaKucing.java` | linked list bersama, CRUD, pencarian, ID berikutnya, riwayat, dan hitungan Beranda. |
| `service/PenyimpananKucing.java` | `muat()` membaca database; method CRUD menjalankan SQL per data melalui `jalankan()`. |
| `service/PengelolaAkun.java` | Validasi register, query akun, salt/hash, login, dan logout. `Kesalahan` membawa kolom/pesan; `DataLogin` menampung hasil query internal. |
| `service/KoneksiDatabase.java` | `baca()`, `buka()`, `jelaskan()`; kelas Konfigurasi menampung pengaturan koneksi. |
| `view/LoginForm.java` | Input identitas/password; login berhasil membuka Dashboard. |
| `view/RegisterForm.java` | Input pendaftaran dan konfirmasi password, lalu kembali ke login. |
| `view/DashboardForm.java` | Jendela utama dengan CardLayout; mengganti panel dan memanggil `muatUlang()`. |
| `view/BerandaPanel.java` | Ringkasan jumlah kucing, penitipan aktif, dan selesai. |
| `view/KucingPanel.java` | Form dan tabel CRUD kucing. |
| `view/PenitipanPanel.java` | Form dan tabel penitipan, pemilihan kucing, tanggal, serta tombol Selesai. |
| `view/RiwayatPanel.java` | Pencarian dan tampilan penitipan selesai. |
| `view/Halaman.java` | Kontrak `muatUlang()` dan `getTombolUtama()` untuk panel Dashboard. |

Berkas `.form` mendampingi kelas tampilan untuk GUI Builder NetBeans. `initComponents()` membuat komponen, layout, warna, dan event. Logika yang perlu dipelajari terutama berada pada `btn...ActionPerformed()`, `bacaForm()`, `pilihBaris()`, `muatTabel()`, dan `resetForm()`.

## Saat aplikasi dimulai

1. Java menjalankan `Main.main()`.
2. `EventQueue.invokeLater()` menjadwalkan blok pada thread Swing.
3. `PengelolaKucing.inisialisasi()` membuat objek pengelola bersama.
4. Constructor pengelola memanggil `PenyimpananKucing.muat()`.
5. Penyimpanan membuka koneksi, membaca kucing, lalu membaca penitipan dan menghubungkannya ke kucing masing-masing.
6. linked list hasil pemuatan disimpan pada atribut `daftar`.
7. LoginForm ditampilkan. Jika pemuatan gagal, aplikasi menampilkan pesan lalu berhenti.

Semua panel memperoleh pengelola yang sama melalui `getInstance()`. `muatUlang()` panel membaca data dari pengelola di memori; bukan otomatis membaca ulang PostgreSQL.

## Register, login, dan logout

- RegisterForm membaca isian dan konfirmasi password, lalu memanggil PengelolaAkun. Pengelola memvalidasi format dan keunikan username/email, membuat salt acak 16 byte, menghitung SHA-256 dari salt dan password, lalu INSERT akun. Salt/hash disimpan sebagai teks Base64.
- LoginForm memanggil `login(identitas, password)`. Pengelola membaca akun berdasarkan username/email, menghitung hash dengan salt tersimpan, dan membandingkan hasilnya. Jika cocok, `akunAktif` diisi objek Akun dan Dashboard dibuka.
- Logout mengosongkan `akunAktif`, membuka LoginForm, dan menutup Dashboard. Akun database tetap ada.

## Tambah kucing: urutan pemanggilan

```mermaid
sequenceDiagram
    actor Admin
    participant Panel as KucingPanel
    participant Model as Pemilik / Kucing
    participant Pengelola as PengelolaKucing
    participant Simpan as PenyimpananKucing
    participant DB as PostgreSQL
    Admin->>Panel: Klik Tambah
    Panel->>Model: bacaForm(): buat dan validasi objek
    Panel->>Pengelola: tambahKucing(kucing)
    Pengelola->>Pengelola: Periksa ID duplikat
    Pengelola->>Simpan: tambahKucing(kucing)
    Simpan->>DB: INSERT dengan parameter
    DB-->>Simpan: Berhasil dan commit
    Simpan-->>Pengelola: Selesai
    Pengelola->>Pengelola: daftar.tambah(kucing)
    Pengelola-->>Panel: Selesai
    Panel->>Panel: resetForm(), muatTabel()
```

Jika SQL melempar kesalahan, baris yang menambahkan objek ke linked list belum dijalankan. Panel menampilkan pesan gagal.

## Operasi lainnya

| Operasi | Urutan setelah input diterima |
|---|---|
| Ubah kucing | Cari objek lama → periksa ID baru → UPDATE → `perbarui()` objek lama → segarkan tabel. Riwayat objek lama tetap ada. |
| Hapus kucing | Cari objek → tolak jika masih aktif → DELETE → `daftar.hapus()` → segarkan tabel. Riwayat miliknya ikut terhapus. |
| Tambah penitipan | Cari kucing → periksa ID dan batas satu aktif → INSERT → tambahkan objek penitipan ke kucing. |
| Edit penitipan | Validasi calon data → UPDATE detail dan status sekaligus → ubah objek memori. Penitipan selesai tidak boleh diaktifkan kembali. |
| Selesaikan | Periksa aktif → UPDATE status → `selesaikan()` objek → segarkan tabel. Tanggal keluar tidak otomatis berubah. |
| Hapus penitipan | Cari objek → DELETE berdasarkan ID → hapus dari daftar milik kucing. |
| Cari | Telusuri linked list → saring kata kunci/status → kembalikan array hasil → isi tabel. |
| Riwayat | Saring penitipan dengan status Selesai. Tidak ada tabel riwayat terpisah. |

`jalankan()` membuka transaksi, mengisi parameter PreparedStatement, menjalankan SQL, dan mengharapkan satu baris utama terkena operasi. Keberhasilan disahkan dengan commit; kesalahan SQL dibatalkan melalui rollback dan diteruskan sebagai IOException.

## Struktur data dan database

`KucingLinkedList` menyimpan seluruh kucing di memori. Setiap kucing memiliki `PenitipanLinkedList`. `tambah()` menyambungkan node baru ke tail, `hapus()` menyambungkan ulang node sebelum target, dan `getJumlah()` membaca penghitung jumlah node. Semua operasi ini dibuat sendiri dalam `strukturdata/KucingLinkedList.java` dan `strukturdata/PenitipanLinkedList.java`. `final` pada variabel daftar tidak melarang perubahan isinya.

`toArray()` menyediakan array untuk tampilan. Array hasil berisi referensi objek yang sama; bukan salinan mendalam. Pencarian ID menggunakan perulangan O(n). ID otomatis mengambil nomor terbesar dalam memori lalu menambah satu.

| Tabel | Isi dan relasi |
|---|---|
| akun | Username, salt, hash, nama, email, telepon. |
| kucing | Identitas kucing serta nama/telepon pemilik. Pemilik tidak mempunyai tabel terpisah. |
| penitipan | ID kucing sebagai foreign key, tanggal, layanan, catatan, status. Banyak penitipan dapat dimiliki satu kucing. |

Skema pada `database/skema.sql` menjaga ID unik, tanggal valid, umur nonnegatif, status yang dikenal, dan satu penitipan aktif per kucing. ON UPDATE CASCADE mengikuti perubahan ID induk. ON DELETE CASCADE menghapus riwayat ketika kucing dihapus. Kolom `urutan` menjaga urutan pemuatan.

## Konsep OOP dan batas implementasi

- Encapsulation: atribut model private, dibaca/diubah melalui method.
- Inheritance: jendela mewarisi JFrame; panel mewarisi JPanel.
- Polymorphism: Dashboard memanggil `Halaman.muatUlang()` dengan perilaku sesuai panel.
- Overloading: versi `ubahPenitipan()` dengan dan tanpa parameter status.
- Overriding: `Kucing.toString()` menentukan teks objek pada ComboBox.

Data dari proses/aplikasi lain tidak otomatis tersinkron ke memori; buka ulang aplikasi untuk memuatnya. Belum ada penguncian versi untuk mencegah dua admin menimpa perubahan data yang sama. Query berjalan pada alur UI sehingga database yang lambat dapat membuat tampilan menunggu. Ini adalah aplikasi desktop pembelajaran; jangan menyatakan bahwa semua operasi linked list O(1) atau aplikasi sudah dirancang untuk banyak pengguna bersamaan.

## Membaca linked list buatan sendiri

KucingLinkedList mempunyai NodeKucing, sedangkan PenitipanLinkedList mempunyai NodePenitipan. Kelas node diletakkan di dalam file list masing-masing. Tidak menggunakan generic T, Iterable, Iterator, atau pembuat array dengan method reference.

`head` menunjuk node pertama, `tail` menunjuk node terakhir, dan `next` menghubungkan node. Pencarian dan penyalinan ke array menggunakan `while (bantu != null)`, lalu bergerak dengan `bantu = bantu.next`.

`toArray()` membuat array dengan panjang `jumlah`, kemudian mengisinya dari rantai node. Pengelola menggunakan array tersebut untuk perulangan sederhana. Data utama tetap tersimpan dalam linked list. `getDaftarPenitipan()` memberikan array referensi objek; mengganti isi array tidak mengubah rantai node internal.
