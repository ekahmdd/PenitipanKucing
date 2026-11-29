package penitipankucing.model;

import java.time.LocalDate;


public class Penitipan {
    // Konstanta status mencegah penulisan nama status yang berbeda di setiap kelas.
    public static final String STATUS_DITITIPKAN = "Sedang Dititipkan";
    public static final String STATUS_SELESAI = "Selesai";

    private String idPenitipan;
    private String idKucing;
    private LocalDate tanggalMasuk;
    private LocalDate tanggalKeluar;
    private String jenisPerawatan;
    private String catatan;
    private String status;

    // Constructor membuat catatan penitipan dan memeriksa ID, tanggal, layanan, serta statusnya.
    public Penitipan(String idPenitipan, String idKucing, LocalDate tanggalMasuk,
                     LocalDate tanggalKeluar, String jenisPerawatan, String catatan, String status) {
        this.idPenitipan = Periksa.wajib(idPenitipan, "ID penitipan");
        this.idKucing = Periksa.wajib(idKucing, "ID kucing");
        periksaTanggal(tanggalMasuk, tanggalKeluar);
        this.tanggalMasuk = tanggalMasuk;
        this.tanggalKeluar = tanggalKeluar;
        this.jenisPerawatan = Periksa.wajib(jenisPerawatan, "Jenis perawatan");
        this.catatan = catatan == null ? "" : catatan.trim();
        if (!STATUS_DITITIPKAN.equals(status) && !STATUS_SELESAI.equals(status)) {
            throw new IllegalArgumentException("Status penitipan tidak valid.");
        }
        this.status = status;
    }

    // Menolak tanggal kosong dan tanggal keluar yang lebih awal daripada tanggal masuk.
    private static void periksaTanggal(LocalDate masuk, LocalDate keluar) {
        if (masuk == null) throw new IllegalArgumentException("Tanggal masuk wajib diisi.");
        if (keluar == null) throw new IllegalArgumentException("Tanggal keluar wajib diisi.");
        if (keluar.isBefore(masuk)) {
            throw new IllegalArgumentException("Tanggal keluar tidak boleh lebih awal daripada tanggal masuk.");
        }
    }

    // Menghasilkan true hanya jika status masih Sedang Dititipkan.
    public boolean isAktif() { return STATUS_DITITIPKAN.equals(status); }

    // Hanya mengubah status; tanggal keluar tetap sesuai isian.
    public void selesaikan() { this.status = STATUS_SELESAI; }

    // Getter membaca isi penitipan; setter mengubah data dengan pemeriksaan yang diperlukan.
    public String getIdPenitipan() { return idPenitipan; }
    public void setIdPenitipan(String idPenitipan) {
        this.idPenitipan = Periksa.wajib(idPenitipan, "ID penitipan");
    }

    public String getIdKucing() { return idKucing; }

    // Dipakai dari package model untuk menyesuaikan relasi ketika ID kucing berubah.
    void setIdKucing(String idKucing) { this.idKucing = Periksa.wajib(idKucing, "ID kucing"); }

    public LocalDate getTanggalMasuk() { return tanggalMasuk; }
    public void setTanggalMasuk(LocalDate tanggalMasuk) { setTanggal(tanggalMasuk, tanggalKeluar); }
    public LocalDate getTanggalKeluar() { return tanggalKeluar; }
    public void setTanggalKeluar(LocalDate tanggalKeluar) { setTanggal(tanggalMasuk, tanggalKeluar); }

    // Memeriksa pasangan tanggal dahulu agar kedua nilai berubah bersama dalam kondisi valid.
    public void setTanggal(LocalDate masuk, LocalDate keluar) {
        periksaTanggal(masuk, keluar);
        this.tanggalMasuk = masuk;
        this.tanggalKeluar = keluar;
    }

    public String getJenisPerawatan() { return jenisPerawatan; }
    public void setJenisPerawatan(String jenisPerawatan) {
        this.jenisPerawatan = Periksa.wajib(jenisPerawatan, "Jenis perawatan");
    }

    public String getCatatan() { return catatan; }
    public void setCatatan(String catatan) { this.catatan = catatan == null ? "" : catatan.trim(); }

    public String getStatus() { return status; }
}
