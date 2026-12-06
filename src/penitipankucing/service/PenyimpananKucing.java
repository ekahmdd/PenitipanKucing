package penitipankucing.service;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import penitipankucing.model.Kucing;
import penitipankucing.model.Pemilik;
import penitipankucing.model.Penitipan;
import penitipankucing.strukturdata.KucingLinkedList;

// Menghubungkan linked daftarKucing di memori dengan tabel kucing dan penitipan.
public class PenyimpananKucing {
    private static final String SQL_KUCING =
            "SELECT id_kucing, nama, jenis_kelamin, ras, umur, warna, nama_pemilik, telepon_pemilik FROM kucing ORDER BY urutan";
    private static final String SQL_PENITIPAN =
            "SELECT id_penitipan, id_kucing, tanggal_masuk, tanggal_keluar, jenis_perawatan, catatan, status FROM penitipan ORDER BY urutan";
    private static final String SQL_TAMBAH_KUCING =
            "INSERT INTO kucing (id_kucing, nama, jenis_kelamin, ras, umur, warna, nama_pemilik, telepon_pemilik) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String SQL_TAMBAH_PENITIPAN =
            "INSERT INTO penitipan (id_penitipan, id_kucing, tanggal_masuk, tanggal_keluar, jenis_perawatan, catatan, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

    public String lokasi() {
        return KoneksiDatabase.lokasi();
    }

    // Muat kucing terlebih dahulu, lalu hubungkan setiap penitipan ke kucingnya.
    public KucingLinkedList muat() throws IOException {
        try (Connection koneksi = KoneksiDatabase.buka()) {
            KucingLinkedList daftarKucing = new KucingLinkedList();
            try (Statement perintah = koneksi.createStatement(); ResultSet hasilQuery = perintah.executeQuery(SQL_KUCING)) {
                while (hasilQuery.next()) {
                    Kucing k = new Kucing(hasilQuery.getString(1), hasilQuery.getString(2), hasilQuery.getString(3), hasilQuery.getString(4),
                            hasilQuery.getInt(5), hasilQuery.getString(6), new Pemilik(hasilQuery.getString(7), hasilQuery.getString(8)));
                    if (daftarKucing.cariById(k.getIdKucing()) != null) {
                        throw new IllegalArgumentException("ID kucing '" + k.getIdKucing() + "' kembar.");
                    }
                    daftarKucing.tambah(k);
                }
            }
            try (Statement perintah = koneksi.createStatement(); ResultSet hasilQuery = perintah.executeQuery(SQL_PENITIPAN)) {
                while (hasilQuery.next()) {
                    String idKucing = hasilQuery.getString(2);
                    Kucing kucingInduk = daftarKucing.cariById(idKucing);
                    if (kucingInduk == null) {
                        throw new IllegalArgumentException("Penitipan '" + hasilQuery.getString(1) + "' menunjuk kucing '" + idKucing + "' yang tidak ada.");
                    }
                    Penitipan p = new Penitipan(hasilQuery.getString(1), idKucing, hasilQuery.getObject(3, LocalDate.class),
                            hasilQuery.getObject(4, LocalDate.class), hasilQuery.getString(5), hasilQuery.getString(6), hasilQuery.getString(7));
                    kucingInduk.tambahPenitipan(p);
                }
            }
            return daftarKucing;
        } catch (SQLException e) {
            throw new IOException("Tidak dapat membaca data dari " + lokasi() + ": " + KoneksiDatabase.jelaskan(e), e);
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw new IOException("Data di " + lokasi() + " tidak valid: " + e.getMessage(), e);
        }
    }

    public void tambahKucing(Kucing k) throws IOException {
        jalankan(SQL_TAMBAH_KUCING, k.getIdKucing(), k.getNama(), k.getJenisKelamin(),
                k.getRas(), k.getUmur(), k.getWarna(), k.getPemilik().getNama(), k.getPemilik().getNomorTelepon());
    }

    public void ubahKucing(String idLama, Kucing k) throws IOException {
        jalankan("UPDATE kucing SET id_kucing=?, nama=?, jenis_kelamin=?, ras=?, umur=?, warna=?, nama_pemilik=?, telepon_pemilik=? WHERE id_kucing=?",
                k.getIdKucing(), k.getNama(), k.getJenisKelamin(), k.getRas(), k.getUmur(), k.getWarna(),
                k.getPemilik().getNama(), k.getPemilik().getNomorTelepon(), idLama);
    }

    // Riwayat ikut terhapus melalui ON DELETE CASCADE; penitipan aktif tetap menghalangi penghapusan.
    public void hapusKucing(String id) throws IOException {
        jalankan("DELETE FROM kucing WHERE id_kucing=? AND NOT EXISTS "
                + "(SELECT 1 FROM penitipan WHERE penitipan.id_kucing=kucing.id_kucing AND status=?)",
                id, Penitipan.STATUS_DITITIPKAN);
    }

    public void tambahPenitipan(Penitipan p) throws IOException {
        jalankan(SQL_TAMBAH_PENITIPAN, p.getIdPenitipan(), p.getIdKucing(), p.getTanggalMasuk(),
                p.getTanggalKeluar(), p.getJenisPerawatan(), p.getCatatan(), p.getStatus());
    }

    public void ubahPenitipan(String idLama, Penitipan p) throws IOException {
        jalankan("UPDATE penitipan SET id_penitipan=?, tanggal_masuk=?, tanggal_keluar=?, jenis_perawatan=?, catatan=?, status=? WHERE id_penitipan=?",
                p.getIdPenitipan(), p.getTanggalMasuk(), p.getTanggalKeluar(), p.getJenisPerawatan(),
                p.getCatatan(), p.getStatus(), idLama);
    }

    public void selesaikanPenitipan(String id) throws IOException {
        jalankan("UPDATE penitipan SET status=? WHERE id_penitipan=? AND status=?",
                Penitipan.STATUS_SELESAI, id, Penitipan.STATUS_DITITIPKAN);
    }

    public void hapusPenitipan(String id) throws IOException {
        jalankan("DELETE FROM penitipan WHERE id_penitipan=?", id);
    }

    // EKSEKUSI DATABASE: isi parameter, jalankan SQL, lalu commit atau rollback.
    private void jalankan(String sql, Object... nilai) throws IOException {
        try (Connection koneksi = KoneksiDatabase.buka()) {
            koneksi.setAutoCommit(false);
            try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
                for (int i = 0; i < nilai.length; i++) {
                    perintah.setObject(i + 1, nilai[i]);
                }
                int jumlahBaris = perintah.executeUpdate();
                if (jumlahBaris != 1) {
                    throw new SQLException("Data tidak ditemukan atau sudah berubah. Buka ulang aplikasi untuk memuat data terbaru.");
                }
                koneksi.commit();
            } catch (SQLException e) {
                try {
                    koneksi.rollback();
                } catch (SQLException gagal) {
                    e.addSuppressed(gagal);
                }
                throw e;
            }
        } catch (SQLException e) {
            throw new IOException("Gagal menyimpan ke " + lokasi() + ": " + KoneksiDatabase.jelaskan(e), e);
        }
    }
}
