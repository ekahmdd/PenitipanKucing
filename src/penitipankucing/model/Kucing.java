package penitipankucing.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Satu kucing memiliki pemilik dan daftar penitipan berbentuk ArrayList.
public class Kucing {

    public static final String JANTAN = "Jantan";
    public static final String BETINA = "Betina";

    private String idKucing;
    private String nama;
    private String jenisKelamin;
    private String ras;
    private int umur;
    private String warna;
    // Menyimpan objek berisi nama dan kontak pemilik kucing ini.
    private Pemilik pemilik;
    // Menyimpan seluruh penitipan milik kucing ini, baik yang aktif maupun selesai.
    private final ArrayList<Penitipan> daftarPenitipan = new ArrayList<>();

    // Constructor menerima data awal dan memvalidasinya sebelum objek digunakan.
    public Kucing(String idKucing, String nama, String jenisKelamin, String ras,
            int umur, String warna, Pemilik pemilik) {
        this.idKucing = Periksa.wajib(idKucing, "ID kucing");
        this.nama = Periksa.wajib(nama, "Nama kucing");
        this.jenisKelamin = periksaJenisKelamin(jenisKelamin);
        this.ras = Periksa.wajib(ras, "Ras");
        this.umur = periksaUmur(umur);
        this.warna = Periksa.wajib(warna, "Warna");
        this.pemilik = periksaPemilik(pemilik);
    }

    // Membatasi nilai jenis kelamin agar hanya Jantan atau Betina.
    private static String periksaJenisKelamin(String jk) {
        if (JANTAN.equals(jk) || BETINA.equals(jk)) {
            return jk;
        }
        throw new IllegalArgumentException("Jenis kelamin harus Jantan atau Betina.");
    }

    // Menolak umur negatif dan mengembalikan umur yang valid.
    private static int periksaUmur(int umur) {
        if (umur < 0) {
            throw new IllegalArgumentException("Umur tidak boleh negatif.");
        }
        return umur;
    }

    // Memastikan setiap kucing mempunyai objek pemilik.
    private static Pemilik periksaPemilik(Pemilik pemilik) {
        if (pemilik == null) {
            throw new IllegalArgumentException("Pemilik wajib diisi.");
        }
        return pemilik;
    }

    // Mencari penitipan berstatus aktif; null berarti kucing boleh dititipkan lagi.
    public Penitipan getPenitipanAktif() {
        for (Penitipan p : daftarPenitipan) {
            if (p.isAktif()) {
                return p;
            }
        }
        return null;
    }

    // Menambahkan penitipan setelah memeriksa ID unik, kecocokan kucing, dan batas satu penitipan aktif.
    public void tambahPenitipan(Penitipan p) {
        if (p == null) {
            throw new IllegalArgumentException("Data penitipan wajib diisi.");
        }
        if (!idKucing.equalsIgnoreCase(p.getIdKucing())) {
            throw new IllegalArgumentException("Penitipan ini bukan milik kucing " + idKucing + ".");
        }
        for (Penitipan x : daftarPenitipan) {
            if (x.getIdPenitipan().equalsIgnoreCase(p.getIdPenitipan())) {
                throw new IllegalArgumentException("ID penitipan sudah dipakai.");
            }
        }
        if (p.isAktif() && getPenitipanAktif() != null) {
            throw new IllegalStateException("Kucing ini masih memiliki penitipan aktif.");
        }
        daftarPenitipan.add(p);
    }

    // Menghapus objek penitipan dari daftar kucing ini; true jika berhasil ditemukan dan dihapus.
    public boolean hapusPenitipan(Penitipan p) {
        return daftarPenitipan.remove(p);
    }

    // Memberikan daftar yang tidak bisa ditambah atau dihapus langsung dari luar kelas.
    public List<Penitipan> getDaftarPenitipan() {
        return Collections.unmodifiableList(daftarPenitipan);
    }

    // Ubah identitas dan pemilik tanpa menghapus riwayat penitipan.
    public void perbarui(Kucing sumber) {
        setIdKucing(sumber.idKucing);
        setNama(sumber.nama);
        setJenisKelamin(sumber.jenisKelamin);
        setRas(sumber.ras);
        setUmur(sumber.umur);
        setWarna(sumber.warna);
        setPemilik(sumber.pemilik);
    }

    // Getter membaca atribut private; setter di bawah mengubah atribut melalui pemeriksaan model.
    public String getIdKucing() {
        return idKucing;
    }

    // Jika ID berubah, sesuaikan juga ID kucing pada seluruh penitipannya.
    public void setIdKucing(String idKucing) {
        String baru = Periksa.wajib(idKucing, "ID kucing");
        this.idKucing = baru;
        for (Penitipan p : daftarPenitipan) {
            p.setIdKucing(baru);
        }
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = Periksa.wajib(nama, "Nama kucing");
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = periksaJenisKelamin(jenisKelamin);
    }

    public String getRas() {
        return ras;
    }

    public void setRas(String ras) {
        this.ras = Periksa.wajib(ras, "Ras");
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = periksaUmur(umur);
    }

    public String getWarna() {
        return warna;
    }

    public void setWarna(String warna) {
        this.warna = Periksa.wajib(warna, "Warna");
    }

    public Pemilik getPemilik() {
        return pemilik;
    }

    public void setPemilik(Pemilik pemilik) {
        this.pemilik = periksaPemilik(pemilik);
    }

    @Override
    // Menentukan teks kucing di ComboBox, misalnya K001 - Milo.
    public String toString() {
        return idKucing + " - " + nama;
    }
}
