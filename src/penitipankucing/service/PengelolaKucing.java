package penitipankucing.service;

import java.io.IOException;
import java.time.LocalDate;
import penitipankucing.strukturdata.LinkedListManual;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import penitipankucing.model.Kucing;
import penitipankucing.model.Penitipan;

// Penghubung tampilan, aturan aplikasi, linked list, dan penyimpanan permanen.
public class PengelolaKucing {

    public static final String SEMUA_STATUS = "Semua";

    private static final Pattern POLA_ID_KUCING = Pattern.compile("^K(\\d{1,9})$", Pattern.CASE_INSENSITIVE);
    private static final Pattern POLA_ID_PENITIPAN = Pattern.compile("^P(\\d{1,9})$", Pattern.CASE_INSENSITIVE);

    // Menyimpan satu service bersama agar semua halaman memakai kumpulan data yang sama.
    private static PengelolaKucing instance;

    // Menyimpan komponen yang bertugas membaca dan menulis data permanen.
    private final PenyimpananKucing penyimpanan;
    // Menyimpan semua kucing yang sedang dikelola aplikasi di memori.
    private final LinkedListManual<Kucing> daftar;

    // Constructor menerima komponen penyimpanan dan langsung memuat isi awal linked list.
    public PengelolaKucing(PenyimpananKucing penyimpanan) throws IOException {
        this.penyimpanan = penyimpanan;
        this.daftar = penyimpanan.muat();
    }

    // Dipanggil Main untuk membuat service dengan penyimpanan PostgreSQL dari konfigurasi.
    public static synchronized void inisialisasi() throws IOException {
        inisialisasi(new PenyimpananKucing());
    }

    // Membuat instance dengan penyimpanan yang diberikan, termasuk penyimpanan pengganti untuk pengujian.
    public static synchronized void inisialisasi(PenyimpananKucing penyimpanan) throws IOException {
        instance = new PengelolaKucing(penyimpanan);
    }

    // Semua halaman memakai instance service yang sama.
    public static synchronized PengelolaKucing getInstance() {
        if (instance == null) {
            try {
                instance = new PengelolaKucing(new PenyimpananKucing());
            } catch (IOException e) {
                throw new IllegalStateException("Data kucing tidak dapat dibaca: " + e.getMessage(), e);
            }
        }
        return instance;
    }

    // Mengambil seluruh kucing sebagai array untuk pilihan kucing pada form penitipan.
    public Kucing[] semuaKucing() {
        return daftar.toArray(Kucing[]::new);
    }

    // Menelusuri linked list untuk mencari ID tanpa membedakan huruf besar dan kecil.
    public Kucing cariKucingById(String id) {
        if (id == null) return null;
        for (Kucing k : daftar) {
            if (k.getIdKucing().equalsIgnoreCase(id.trim())) return k;
        }
        return null;
    }

    // Pencarian layar menyaring data memori berdasarkan ID, nama, atau pemilik.
    public Kucing[] cariKucing(String kataKunci) {
        String kunci = normal(kataKunci);
        LinkedListManual<Kucing> hasil = new LinkedListManual<>();
        for (Kucing k : daftar) {
            if (kunci.isEmpty() || cocok(kunci, k.getIdKucing(), k.getNama(), k.getPemilik().getNama())) {
                hasil.add(k);
            }
        }
        return hasil.toArray(Kucing[]::new);
    }

    // Mengambil nomor terbesar yang masih ada lalu menambah satu, misalnya K009 menjadi K010.
    public String idKucingBerikutnya() {
        int terbesar = 0;
        for (Kucing k : daftar) {
            terbesar = Math.max(terbesar, nomorDariId(POLA_ID_KUCING, k.getIdKucing()));
        }
        return String.format("K%03d", terbesar + 1);
    }

    // Menolak kucing kosong atau ID duplikat, lalu menyimpan hasil penambahan ke database.
    public void tambahKucing(Kucing kucing) throws IOException {
        if (kucing == null) {
            throw new IllegalArgumentException("Data kucing wajib diisi.");
        }
        if (cariKucingById(kucing.getIdKucing()) != null) {
            throw new IllegalArgumentException("ID kucing sudah dipakai.");
        }
        penyimpanan.tambahKucing(kucing);
        daftar.add(kucing);
    }

    // Memastikan kucing ada dan ID tidak bentrok sebelum memperbarui list dan menyimpan perubahan.
    public void ubahKucing(String idLama, Kucing dataBaru) throws IOException {
        if (dataBaru == null) {
            throw new IllegalArgumentException("Data kucing wajib diisi.");
        }
        Kucing ada = cariKucingById(idLama);
        if (ada == null) {
            throw new IllegalArgumentException("Data kucing tidak ditemukan.");
        }
        Kucing lain = cariKucingById(dataBaru.getIdKucing());
        if (lain != null && lain != ada) {
            throw new IllegalArgumentException("ID kucing sudah dipakai.");
        }
        penyimpanan.ubahKucing(ada.getIdKucing(), dataBaru);
        ada.perbarui(dataBaru);
    }

    // Kucing hanya boleh dihapus setelah tidak memiliki penitipan aktif.
    public void hapusKucing(String id) throws IOException {
        Kucing ada = cariKucingById(id);
        if (ada == null) {
            throw new IllegalArgumentException("Data kucing tidak ditemukan.");
        }
        if (ada.getPenitipanAktif() != null) {
            throw new IllegalStateException("Kucing ini masih memiliki penitipan aktif. "
                    + "Selesaikan penitipannya terlebih dahulu.");
        }
        penyimpanan.hapusKucing(ada.getIdKucing());
        daftar.remove(ada);
    }

    // Mengambil penitipan semua kucing tanpa membatasi kata kunci atau status.
    public Penitipan[] semuaPenitipan() {
        return cariPenitipan("", SEMUA_STATUS);
    }

    // Menelusuri daftar penitipan setiap kucing untuk menemukan ID yang diminta.
    public Penitipan cariPenitipanById(String id) {
        if (id == null) {
            return null;
        }
        for (Kucing k : daftar) {
            for (Penitipan p : k.getDaftarPenitipan()) {
                if (p.getIdPenitipan().equalsIgnoreCase(id.trim())) {
                    return p;
                }
            }
        }
        return null;
    }

    // Mengambil objek kucing terkait agar tabel dapat menampilkan nama kucing dan pemiliknya.
    public Kucing kucingDariPenitipan(Penitipan p) {
        return p == null ? null : cariKucingById(p.getIdKucing());
    }

    // Menyaring penitipan sesuai status dan kata kunci pada ID, nama kucing, atau pemilik.
    public Penitipan[] cariPenitipan(String kataKunci, String status) {
        String kunci = normal(kataKunci);
        boolean semuaStatus = status == null || SEMUA_STATUS.equals(status);
        LinkedListManual<Penitipan> hasil = new LinkedListManual<>();
        for (Kucing k : daftar) {
            for (Penitipan p : k.getDaftarPenitipan()) {
                if (!semuaStatus && !status.equals(p.getStatus())) {
                    continue;
                }
                if (kunci.isEmpty() || cocok(kunci, p.getIdPenitipan(), p.getIdKucing(),
                        k.getNama(), k.getPemilik().getNama())) {
                    hasil.add(p);
                }
            }
        }
        return hasil.toArray(Penitipan[]::new);
    }

    // Riwayat adalah penitipan berstatus Selesai, bukan tabel terpisah.
    public Penitipan[] riwayat(String kataKunci) {
        return cariPenitipan(kataKunci, Penitipan.STATUS_SELESAI);
    }

    // Mencari nomor penitipan terbesar di semua kucing untuk membuat ID P berikutnya.
    public String idPenitipanBerikutnya() {
        int terbesar = 0;
        for (Kucing k : daftar) {
            for (Penitipan p : k.getDaftarPenitipan()) {
                terbesar = Math.max(terbesar, nomorDariId(POLA_ID_PENITIPAN, p.getIdPenitipan()));
            }
        }
        return String.format("P%03d", terbesar + 1);
    }

    // Memastikan kucing terdaftar dan ID penitipan unik sebelum menambahkan serta menyimpannya.
    public void tambahPenitipan(Penitipan penitipan) throws IOException {
        if (penitipan == null) {
            throw new IllegalArgumentException("Data penitipan wajib diisi.");
        }
        Kucing kucing = cariKucingById(penitipan.getIdKucing());
        if (kucing == null) {
            throw new IllegalArgumentException("Kucing yang dipilih belum terdaftar.");
        }
        if (cariPenitipanById(penitipan.getIdPenitipan()) != null) {
            throw new IllegalArgumentException("ID penitipan sudah dipakai.");
        }
        if (penitipan.isAktif() && kucing.getPenitipanAktif() != null) {
            throw new IllegalStateException("Kucing ini masih memiliki penitipan aktif.");
        }
        // Gunakan ID induk sebenarnya, termasuk huruf besar/kecil yang tersimpan di PostgreSQL.
        Penitipan baru = new Penitipan(penitipan.getIdPenitipan(), kucing.getIdKucing(),
                penitipan.getTanggalMasuk(), penitipan.getTanggalKeluar(), penitipan.getJenisPerawatan(),
                penitipan.getCatatan(), penitipan.getStatus());
        penyimpanan.tambahPenitipan(baru);
        kucing.tambahPenitipan(baru);
    }

    // Edit detail tanpa mengganti status yang sedang tersimpan.
    public void ubahPenitipan(String idLama, String idBaru, LocalDate masuk,
            LocalDate keluar, String jenisPerawatan, String catatan) throws IOException {
        Penitipan p = cariPenitipanById(idLama);
        if (p == null) {
            throw new IllegalArgumentException("Data penitipan tidak ditemukan.");
        }

        ubahPenitipan(idLama, idBaru, masuk, keluar, jenisPerawatan, catatan, p.getStatus());
    }

    // Menyimpan detail dan status bersama dalam satu UPDATE, baru memperbarui objek di memori.
    public void ubahPenitipan(String idLama, String idBaru, LocalDate masuk,
            LocalDate keluar, String jenisPerawatan, String catatan, String status) throws IOException {
        Penitipan p = cariPenitipanById(idLama);
        if (p == null) throw new IllegalArgumentException("Data penitipan tidak ditemukan.");
        if (!p.isAktif() && !Penitipan.STATUS_SELESAI.equals(status)) {
            throw new IllegalStateException("Penitipan yang sudah selesai tidak dapat diaktifkan kembali.");
        }
        // Validasi calon data sebelum mengubah objek yang sedang tersimpan.
        Penitipan baru = new Penitipan(idBaru, p.getIdKucing(), masuk, keluar, jenisPerawatan, catatan, status);
        Penitipan lain = cariPenitipanById(idBaru);
        if (lain != null && lain != p) {
            throw new IllegalArgumentException("ID penitipan sudah dipakai.");
        }
        penyimpanan.ubahPenitipan(p.getIdPenitipan(), baru);
        p.setTanggal(masuk, keluar);
        p.setJenisPerawatan(jenisPerawatan);
        p.setCatatan(catatan);
        p.setIdPenitipan(idBaru);
        if (!baru.isAktif()) p.selesaikan();
    }

    // Menolak data yang tidak ada atau sudah selesai, lalu menyimpan perubahan status menjadi Selesai.
    public void selesaikanPenitipan(String id) throws IOException {
        Penitipan p = cariPenitipanById(id);
        if (p == null) {
            throw new IllegalArgumentException("Data penitipan tidak ditemukan.");
        }
        if (!p.isAktif()) {
            throw new IllegalStateException("Penitipan ini sudah selesai.");
        }
        penyimpanan.selesaikanPenitipan(p.getIdPenitipan());
        p.selesaikan();
    }

    // Menghapus penitipan dari daftar kucing terkait dan menyimpan hasilnya ke database.
    public void hapusPenitipan(String id) throws IOException {
        Penitipan p = cariPenitipanById(id);
        if (p == null) {
            throw new IllegalArgumentException("Data penitipan tidak ditemukan.");
        }
        Kucing kucing = cariKucingById(p.getIdKucing());
        if (kucing == null) {
            throw new IllegalArgumentException("Data penitipan tidak ditemukan.");
        }
        penyimpanan.hapusPenitipan(p.getIdPenitipan());
        kucing.hapusPenitipan(p);
    }

    // Mengambil jumlah kucing untuk kartu ringkasan pada Beranda.
    public int getTotalKucing() {
        return daftar.size();
    }

    // Menghitung penitipan aktif untuk kartu ringkasan pada Beranda.
    public int getJumlahPenitipanAktif() {
        return hitungPenitipan(true);
    }

    // Menghitung penitipan selesai untuk kartu ringkasan pada Beranda.
    public int getJumlahPenitipanSelesai() {
        return hitungPenitipan(false);
    }

    // Menjumlahkan penitipan yang nilai isAktif-nya sesuai parameter yang diminta.
    private int hitungPenitipan(boolean aktif) {
        int jumlah = 0;
        for (Kucing k : daftar) {
            for (Penitipan p : k.getDaftarPenitipan()) {
                if (p.isAktif() == aktif) {
                    jumlah++;
                }
            }
        }
        return jumlah;
    }

    // Mengambil bagian angka dari ID yang sesuai pola; ID di luar pola dianggap bernilai nol.
    private static int nomorDariId(Pattern pola, String id) {
        Matcher m = pola.matcher(id);
        return m.matches() ? Integer.parseInt(m.group(1)) : 0;
    }

    // Meratakan kata kunci menjadi huruf kecil tanpa spasi tepi; null dianggap teks kosong.
    private static String normal(String s) {
        return s == null ? "" : s.trim().toLowerCase();
    }

    // Menghasilkan true jika setidaknya satu bidang mengandung kata kunci pencarian.
    private static boolean cocok(String kunci, String... bidang) {
        for (String b : bidang) {
            if (b != null && b.toLowerCase().contains(kunci)) {
                return true;
            }
        }
        return false;
    }
}
