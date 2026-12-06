package penitipankucing.model;

import java.time.LocalDate;


public class Penitipan {
    public static final String STATUS_DITITIPKAN = "Sedang Dititipkan";
    public static final String STATUS_SELESAI = "Selesai";

    private String idPenitipan;
    private String idKucing;
    private LocalDate tanggalMasuk;
    private LocalDate tanggalKeluar;
    private String jenisPerawatan;
    private String catatan;
    private String status;

    public Penitipan(String idPenitipan, String idKucing, LocalDate tanggalMasuk,
                     LocalDate tanggalKeluar, String jenisPerawatan, String catatan, String status) {
        this.idPenitipan = Periksa.wajib(idPenitipan, "ID penitipan");
        this.idKucing = Periksa.wajib(idKucing, "ID kucing");
        periksaTanggal(tanggalMasuk, tanggalKeluar);
        this.tanggalMasuk = tanggalMasuk;
        this.tanggalKeluar = tanggalKeluar;
        this.jenisPerawatan = Periksa.wajib(jenisPerawatan, "Jenis perawatan");
        if (catatan == null) {
            this.catatan = "";
        } else {
            this.catatan = catatan.trim();
        }
        if (!STATUS_DITITIPKAN.equals(status) && !STATUS_SELESAI.equals(status)) {
            throw new IllegalArgumentException("Status penitipan tidak valid.");
        }
        this.status = status;
    }

    private static void periksaTanggal(LocalDate masuk, LocalDate keluar) {
        if (masuk == null) {
            throw new IllegalArgumentException("Tanggal masuk wajib diisi.");
        }
        if (keluar == null) {
            throw new IllegalArgumentException("Tanggal keluar wajib diisi.");
        }
        if (keluar.isBefore(masuk)) {
            throw new IllegalArgumentException("Tanggal keluar tidak boleh lebih awal daripada tanggal masuk.");
        }
    }

    public boolean isAktif() {
        return STATUS_DITITIPKAN.equals(status);
    }

    // Hanya mengubah status; tanggal keluar tetap sesuai isian.
    public void selesaikan() {
        this.status = STATUS_SELESAI;
    }

    public String getIdPenitipan() {
        return idPenitipan;
    }
    public void setIdPenitipan(String idPenitipan) {
        this.idPenitipan = Periksa.wajib(idPenitipan, "ID penitipan");
    }

    public String getIdKucing() {
        return idKucing;
    }

    void setIdKucing(String idKucing) { this.idKucing = Periksa.wajib(idKucing, "ID kucing"); }

    public LocalDate getTanggalMasuk() {
        return tanggalMasuk;
    }
    public void setTanggalMasuk(LocalDate tanggalMasuk) {
        setTanggal(tanggalMasuk, tanggalKeluar);
    }
    public LocalDate getTanggalKeluar() {
        return tanggalKeluar;
    }
    public void setTanggalKeluar(LocalDate tanggalKeluar) {
        setTanggal(tanggalMasuk, tanggalKeluar);
    }

    public void setTanggal(LocalDate masuk, LocalDate keluar) {
        periksaTanggal(masuk, keluar);
        this.tanggalMasuk = masuk;
        this.tanggalKeluar = keluar;
    }

    public String getJenisPerawatan() {
        return jenisPerawatan;
    }
    public void setJenisPerawatan(String jenisPerawatan) {
        this.jenisPerawatan = Periksa.wajib(jenisPerawatan, "Jenis perawatan");
    }

    public String getCatatan() {
        return catatan;
    }
    public void setCatatan(String catatan) {
        if (catatan == null) {
            this.catatan = "";
        } else {
            this.catatan = catatan.trim();
        }
    }

    public String getStatus() {
        return status;
    }
}
