package penitipankucing.model;

import penitipankucing.strukturdata.PenitipanLinkedList;

// Satu kucing memiliki pemilik dan daftar penitipan berbentuk linked list.
public class Kucing {

    public static final String JANTAN = "Jantan";
    public static final String BETINA = "Betina";

    private String idKucing;
    private String nama;
    private String jenisKelamin;
    private String ras;
    private int umur;
    private String warna;
    private Pemilik pemilik;
    private final PenitipanLinkedList daftarPenitipan = new PenitipanLinkedList();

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

    private static String periksaJenisKelamin(String jk) {
        if (JANTAN.equals(jk) || BETINA.equals(jk)) {
            return jk;
        }
        throw new IllegalArgumentException("Jenis kelamin harus Jantan atau Betina.");
    }

    private static int periksaUmur(int umur) {
        if (umur < 0) {
            throw new IllegalArgumentException("Umur tidak boleh negatif.");
        }
        return umur;
    }

    private static Pemilik periksaPemilik(Pemilik pemilik) {
        if (pemilik == null) {
            throw new IllegalArgumentException("Pemilik wajib diisi.");
        }
        return pemilik;
    }

    public Penitipan getPenitipanAktif() {
        for (Penitipan p : daftarPenitipan.toArray()) {
            if (p.isAktif()) {
                return p;
            }
        }
        return null;
    }

    public void tambahPenitipan(Penitipan p) {
        if (p == null) {
            throw new IllegalArgumentException("Data penitipan wajib diisi.");
        }
        if (!idKucing.equalsIgnoreCase(p.getIdKucing())) {
            throw new IllegalArgumentException("Penitipan ini bukan milik kucing " + idKucing + ".");
        }
        for (Penitipan x : daftarPenitipan.toArray()) {
            if (x.getIdPenitipan().equalsIgnoreCase(p.getIdPenitipan())) {
                throw new IllegalArgumentException("ID penitipan sudah dipakai.");
            }
        }
        if (p.isAktif() && getPenitipanAktif() != null) {
            throw new IllegalStateException("Kucing ini masih memiliki penitipan aktif.");
        }
        daftarPenitipan.tambah(p);
    }

    public boolean hapusPenitipan(Penitipan p) {
        return daftarPenitipan.hapus(p);
    }

    // Memberikan array salinan referensi; perubahan isi array tidak mengubah rantai node internal.
    public Penitipan[] getDaftarPenitipan() {
        return daftarPenitipan.toArray();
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

    public String getIdKucing() {
        return idKucing;
    }

    // Jika ID berubah, sesuaikan juga ID kucing pada seluruh penitipannya.
    public void setIdKucing(String idKucing) {
        String baru = Periksa.wajib(idKucing, "ID kucing");
        this.idKucing = baru;
        for (Penitipan p : daftarPenitipan.toArray()) {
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
    public String toString() {
        return idKucing + " - " + nama;
    }
}
