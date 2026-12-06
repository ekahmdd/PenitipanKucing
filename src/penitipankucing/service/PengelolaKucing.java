package penitipankucing.service;

import java.io.IOException;
import java.time.LocalDate;
import penitipankucing.strukturdata.KucingLinkedList;
import penitipankucing.strukturdata.PenitipanLinkedList;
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

    private final PenyimpananKucing penyimpanan;
    private final KucingLinkedList daftar;

    public PengelolaKucing(PenyimpananKucing penyimpanan) throws IOException {
        this.penyimpanan = penyimpanan;
        this.daftar = penyimpanan.muat();
    }

    public static synchronized void inisialisasi() throws IOException {
        inisialisasi(new PenyimpananKucing());
    }

    public static synchronized void inisialisasi(PenyimpananKucing penyimpanan) throws IOException {
        instance = new PengelolaKucing(penyimpanan);
    }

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

    public Kucing[] semuaKucing() {
        return daftar.toArray();
    }

    public Kucing cariKucingById(String id) {
        return daftar.cariById(id);
    }

    // LOGIKA SEARCH KUCING: dipanggil muatTabel() pada KucingPanel.
    public Kucing[] cariKucing(String kataKunci) {
        String kunci = normal(kataKunci);
        KucingLinkedList hasil = new KucingLinkedList();
        for (Kucing k : daftar.toArray()) {
            boolean kataKunciKosong = kunci.isEmpty();
            boolean dataCocok = cocok(kunci, k.getIdKucing(), k.getNama(), k.getPemilik().getNama());
            if (kataKunciKosong || dataCocok) {
                hasil.tambah(k);
            }
        }
        return hasil.toArray();
    }

    public String idKucingBerikutnya() {
        int terbesar = 0;
        for (Kucing k : daftar.toArray()) {
            terbesar = Math.max(terbesar, nomorDariId(POLA_ID_KUCING, k.getIdKucing()));
        }
        return String.format("K%03d", terbesar + 1);
    }

    public void tambahKucing(Kucing kucing) throws IOException {
        if (kucing == null) {
            throw new IllegalArgumentException("Data kucing wajib diisi.");
        }
        if (cariKucingById(kucing.getIdKucing()) != null) {
            throw new IllegalArgumentException("ID kucing sudah dipakai.");
        }
        // Simpan dahulu. Jika SQL gagal, penambahan ke linked list tidak dijalankan.
        penyimpanan.tambahKucing(kucing);
        daftar.tambah(kucing);
    }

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
        daftar.hapus(ada);
    }

    public Penitipan[] semuaPenitipan() {
        return cariPenitipan("", SEMUA_STATUS);
    }

    public Penitipan cariPenitipanById(String id) {
        if (id == null) {
            return null;
        }
        for (Kucing k : daftar.toArray()) {
            for (Penitipan p : k.getDaftarPenitipan()) {
                if (p.getIdPenitipan().equalsIgnoreCase(id.trim())) {
                    return p;
                }
            }
        }
        return null;
    }

    public Kucing kucingDariPenitipan(Penitipan p) {
        if (p == null) {
            return null;
        }
        return cariKucingById(p.getIdKucing());
    }

    public Penitipan[] cariPenitipan(String kataKunci, String status) {
        String kunci = normal(kataKunci);
        boolean semuaStatus = status == null || SEMUA_STATUS.equals(status);
        PenitipanLinkedList hasil = new PenitipanLinkedList();
        for (Kucing k : daftar.toArray()) {
            for (Penitipan p : k.getDaftarPenitipan()) {
                if (!semuaStatus && !status.equals(p.getStatus())) {
                    continue;
                }
                if (kunci.isEmpty() || cocok(kunci, p.getIdPenitipan(), p.getIdKucing(),
                        k.getNama(), k.getPemilik().getNama())) {
                    hasil.tambah(p);
                }
            }
        }
        return hasil.toArray();
    }

    // Riwayat adalah penitipan berstatus Selesai, bukan tabel terpisah.
    public Penitipan[] riwayat(String kataKunci) {
        return cariPenitipan(kataKunci, Penitipan.STATUS_SELESAI);
    }

    public String idPenitipanBerikutnya() {
        int terbesar = 0;
        for (Kucing k : daftar.toArray()) {
            for (Penitipan p : k.getDaftarPenitipan()) {
                terbesar = Math.max(terbesar, nomorDariId(POLA_ID_PENITIPAN, p.getIdPenitipan()));
            }
        }
        return String.format("P%03d", terbesar + 1);
    }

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
        if (p == null) {
            throw new IllegalArgumentException("Data penitipan tidak ditemukan.");
        }
        if (!p.isAktif() && !Penitipan.STATUS_SELESAI.equals(status)) {
            throw new IllegalStateException("Penitipan yang sudah selesai tidak dapat diaktifkan kembali.");
        }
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

    public int getTotalKucing() {
        return daftar.getJumlah();
    }

    public int getJumlahPenitipanAktif() {
        return hitungPenitipan(true);
    }

    public int getJumlahPenitipanSelesai() {
        return hitungPenitipan(false);
    }

    private int hitungPenitipan(boolean aktif) {
        int jumlah = 0;
        for (Kucing k : daftar.toArray()) {
            for (Penitipan p : k.getDaftarPenitipan()) {
                if (p.isAktif() == aktif) {
                    jumlah++;
                }
            }
        }
        return jumlah;
    }

    private static int nomorDariId(Pattern pola, String id) {
        Matcher m = pola.matcher(id);
        if (m.matches()) {
            return Integer.parseInt(m.group(1));
        }
        return 0;
    }

    private static String normal(String s) {
        if (s == null) {
            return "";
        }
        return s.trim().toLowerCase();
    }

    private static boolean cocok(String kunci, String... bidang) {
        for (String b : bidang) {
            if (b != null && b.toLowerCase().contains(kunci)) {
                return true;
            }
        }
        return false;
    }
}
