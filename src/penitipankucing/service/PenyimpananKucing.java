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
import penitipankucing.strukturdata.LinkedListManual;

// Menghubungkan linked list di memori dengan tabel kucing dan penitipan.
public class PenyimpananKucing {
    private static final String SQL_KUCING =
            "SELECT id_kucing, nama, jenis_kelamin, ras, umur, warna, nama_pemilik, telepon_pemilik FROM kucing ORDER BY urutan";
    private static final String SQL_PENITIPAN =
            "SELECT id_penitipan, id_kucing, tanggal_masuk, tanggal_keluar, jenis_perawatan, catatan, status FROM penitipan ORDER BY urutan";
    private static final String SQL_TAMBAH_KUCING =
            "INSERT INTO kucing (id_kucing, nama, jenis_kelamin, ras, umur, warna, nama_pemilik, telepon_pemilik) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String SQL_TAMBAH_PENITIPAN =
            "INSERT INTO penitipan (id_penitipan, id_kucing, tanggal_masuk, tanggal_keluar, jenis_perawatan, catatan, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

    // Menghasilkan keterangan alamat database untuk pesan pemuatan atau penyimpanan yang gagal.
    public String lokasi() { return KoneksiDatabase.lokasi(); }

    // Muat kucing terlebih dahulu, lalu hubungkan setiap penitipan ke kucingnya.
    public LinkedListManual<Kucing> muat() throws IOException {
        try (Connection c = KoneksiDatabase.buka()) {
            LinkedListManual<Kucing> list = new LinkedListManual<>();
            try (Statement st = c.createStatement(); ResultSet rs = st.executeQuery(SQL_KUCING)) {
                while (rs.next()) {
                    Kucing k = new Kucing(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
                            rs.getInt(5), rs.getString(6), new Pemilik(rs.getString(7), rs.getString(8)));
                    if (cariKucing(list, k.getIdKucing()) != null) {
                        throw new IllegalArgumentException("ID kucing '" + k.getIdKucing() + "' kembar.");
                    }
                    list.add(k);
                }
            }
            try (Statement st = c.createStatement(); ResultSet rs = st.executeQuery(SQL_PENITIPAN)) {
                while (rs.next()) {
                    String idKucing = rs.getString(2);
                    Kucing pemilik = cariKucing(list, idKucing);
                    if (pemilik == null) {
                        throw new IllegalArgumentException("Penitipan '" + rs.getString(1) + "' menunjuk kucing '" + idKucing + "' yang tidak ada.");
                    }
                    Penitipan p = new Penitipan(rs.getString(1), idKucing, rs.getObject(3, LocalDate.class),
                            rs.getObject(4, LocalDate.class), rs.getString(5), rs.getString(6), rs.getString(7));
                    pemilik.tambahPenitipan(p);
                }
            }
            return list;
        } catch (SQLException e) {
            throw new IOException("Tidak dapat membaca data dari " + lokasi() + ": " + KoneksiDatabase.jelaskan(e), e);
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw new IOException("Data di " + lokasi() + " tidak valid: " + e.getMessage(), e);
        }
    }

    // Mencari induk kucing ketika riwayat penitipannya dibaca dari database.
    private Kucing cariKucing(LinkedListManual<Kucing> daftar, String id) {
        for (Kucing k : daftar) {
            if (k.getIdKucing().equalsIgnoreCase(id)) return k;
        }
        return null;
    }

    // INSERT hanya menambahkan satu kucing baru.
    public void tambahKucing(Kucing k) throws IOException {
        jalankan(SQL_TAMBAH_KUCING, k.getIdKucing(), k.getNama(), k.getJenisKelamin(),
                k.getRas(), k.getUmur(), k.getWarna(), k.getPemilik().getNama(), k.getPemilik().getNomorTelepon());
    }

    // WHERE membatasi perubahan ke kucing yang dipilih; relasi ID mengikuti ON UPDATE CASCADE.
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

    // Detail dan status disimpan sekaligus agar edit form tidak tersimpan setengah.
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

    // Parameter dikirim terpisah dari SQL. Satu operasi harus mengenai tepat satu data.
    private void jalankan(String sql, Object... nilai) throws IOException {
        try (Connection c = KoneksiDatabase.buka()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                for (int i = 0; i < nilai.length; i++) ps.setObject(i + 1, nilai[i]);
                if (ps.executeUpdate() != 1) {
                    throw new SQLException("Data tidak ditemukan atau sudah berubah. Buka ulang aplikasi untuk memuat data terbaru.");
                }
                c.commit();
            } catch (SQLException e) {
                try { c.rollback(); } catch (SQLException gagal) { e.addSuppressed(gagal); }
                throw e;
            }
        } catch (SQLException e) {
            throw new IOException("Gagal menyimpan ke " + lokasi() + ": " + KoneksiDatabase.jelaskan(e), e);
        }
    }
}
