package penitipankucing.service;

import java.io.File;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;
import penitipankucing.model.*;

// Menguji PostgreSQL asli dalam schema unik; tabel utama hanya dibaca untuk pemeriksaan.
public class UjiPostgreSQL {
    private static int lulus;

    public static void main(String[] args) throws Exception {
        File konfigurasiAsli = KoneksiDatabase.getBerkasKonfigurasi();
        byte[] isiAsli = Files.readAllBytes(konfigurasiAsli.toPath());
        KoneksiDatabase.Konfigurasi pengaturan = KoneksiDatabase.baca();
        String schema = "uji_penitipan_" + UUID.randomUUID().toString().replace("-", "");
        Path sementara = null;
        boolean dibuat = false;
        DriverManager.setLoginTimeout(10);
        try (Connection utama = KoneksiDatabase.buka()) {
            System.out.println("Terhubung ke " + utama.getMetaData().getDatabaseProductName()
                    + " " + utama.getMetaData().getDatabaseMajorVersion());
            byte[] sebelum = sidikData(utama);
            try {
                try (Statement st = utama.createStatement()) {
                    st.executeUpdate("CREATE SCHEMA " + schema);
                    dibuat = true;
                }
                Properties properti = new Properties();
                String url = pengaturan.getDbUrl();
                // Buang currentSchema lama agar semua koneksi aplikasi hanya menuju schema pengujian.
                url = url.replaceAll("([?&])currentSchema=[^&]*", "$1").replace("?&", "?").replace("&&", "&");
                while (url.endsWith("?") || url.endsWith("&")) url = url.substring(0, url.length() - 1);
                url += (url.contains("?") ? "&" : "?") + "currentSchema=" + schema;
                properti.setProperty("db.url", url);
                properti.setProperty("db.user", pengaturan.getDbUser());
                properti.setProperty("db.password", pengaturan.getDbPassword());
                sementara = Files.createTempFile(Path.of("build"), "uji-postgres-", ".properties");
                try (Writer writer = Files.newBufferedWriter(sementara, StandardCharsets.UTF_8)) {
                    properti.store(writer, "Konfigurasi sementara pengujian");
                }
                KoneksiDatabase.setBerkasKonfigurasi(sementara.toFile());
                try (Connection c = KoneksiDatabase.buka(); Statement st = c.createStatement()) {
                    try (ResultSet rs = st.executeQuery("SELECT current_schema()")) {
                        rs.next();
                        if (!schema.equals(rs.getString(1))) throw new IllegalStateException("Schema uji tidak aktif; pengujian dibatalkan");
                    }
                    st.execute(Files.readString(Path.of("database", "skema.sql")));
                }
                ujiAkun();
                ujiKucing();
            } finally {
                PengelolaAkun.logout();
                KoneksiDatabase.setBerkasKonfigurasi(konfigurasiAsli);
                try {
                    if (dibuat) {
                        if (!schema.matches("uji_penitipan_[a-f0-9]{32}")) throw new IllegalStateException("Nama schema tidak aman");
                        try (Statement st = utama.createStatement()) {
                            st.executeUpdate("DROP SCHEMA " + schema + " CASCADE");
                        }
                        try (PreparedStatement ps = utama.prepareStatement("SELECT 1 FROM pg_namespace WHERE nspname = ?")) {
                            ps.setString(1, schema);
                            try (ResultSet rs = ps.executeQuery()) {
                                cek(!rs.next(), "Schema pengujian berhasil dibersihkan");
                            }
                        }
                    }
                } finally {
                    if (sementara != null) Files.deleteIfExists(sementara);
                }
                cek(Arrays.equals(sebelum, sidikData(utama)), "Isi tabel utama akun, kucing, dan penitipan tidak berubah");
                cek(Arrays.equals(isiAsli, Files.readAllBytes(konfigurasiAsli.toPath())), "Konfigurasi asli tidak berubah");
            }
        }
        System.out.println("SELESAI: " + lulus + " pemeriksaan PostgreSQL asli lulus.");
    }

    private static void cek(boolean kondisi, String pesan) {
        if (!kondisi) throw new AssertionError(pesan);
        lulus++;
        System.out.println("LULUS: " + pesan);
    }

    private static byte[] sidikData(Connection c) throws Exception {
        MessageDigest hash = MessageDigest.getInstance("SHA-256");
        for (String tabel : new String[]{"akun", "kucing", "penitipan"}) {
            hash.update(tabel.getBytes(StandardCharsets.UTF_8));
            try (Statement st = c.createStatement(); ResultSet rs = st.executeQuery(
                    "SELECT row_to_json(t)::text FROM " + tabel + " t ORDER BY row_to_json(t)::text")) {
                while (rs.next()) {
                    hash.update(rs.getString(1).getBytes(StandardCharsets.UTF_8));
                    hash.update((byte) 0);
                }
            }
        }
        return hash.digest();
    }

    private static void ujiAkun() throws Exception {
        cek(!PengelolaAkun.adaAkun(), "Schema baru belum mempunyai akun");
        cek(PengelolaAkun.register("Admin Uji", "uji@example.com", "0812-3456-7890", "admin_uji", "Uji12345") == null,
                "Register menyimpan akun ke PostgreSQL");
        cek(PengelolaAkun.adaAkun(), "Akun tersimpan dapat dibaca kembali");
        try (Connection c = KoneksiDatabase.buka(); Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT salt, hash, telepon FROM akun")) {
            rs.next();
            cek(Base64.getDecoder().decode(rs.getString(1)).length == 16
                    && Base64.getDecoder().decode(rs.getString(2)).length == 32
                    && !rs.getString(2).equals("Uji12345") && rs.getString(3).equals("081234567890"),
                    "Salt/hash dan normalisasi telepon tersimpan dengan benar");
        }
        cek(PengelolaAkun.register("Admin Uji", "lain@example.com", "081234567890", "ADMIN_UJI", "Uji12345") != null,
                "Username duplikat ditolak");
        cek(PengelolaAkun.register("Admin Uji", "UJI@EXAMPLE.COM", "081234567890", "lain", "Uji12345") != null,
                "Email duplikat ditolak");
        cek(!PengelolaAkun.login("admin_uji", "salah"), "Password salah ditolak");
        cek(PengelolaAkun.login("ADMIN_UJI", "Uji12345"), "Login menggunakan username berhasil");
        PengelolaAkun.logout();
        cek(!PengelolaAkun.isSudahLogin(), "Logout mengakhiri sesi");
        cek(PengelolaAkun.login("UJI@EXAMPLE.COM", "Uji12345"), "Login menggunakan email berhasil");
        cek(!PengelolaAkun.login("' OR '1'='1", "Uji12345"), "Input SQL tidak melewati pemeriksaan login");
    }

    private static Kucing kucing(String id, String nama) {
        return new Kucing(id, nama, Kucing.BETINA, "Persia", 2, "Putih", new Pemilik("Pemilik Uji", "081234567890"));
    }

    // xmin berubah bila baris di-UPDATE; urutan berubah bila baris dihapus lalu ditambahkan kembali.
    private static String versiKucing(String id) throws SQLException, IOException {
        try (Connection c = KoneksiDatabase.buka(); PreparedStatement ps = c.prepareStatement(
                "SELECT urutan, xmin::text FROM kucing WHERE id_kucing=?")) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new AssertionError("Kucing hilang");
                return rs.getLong(1) + ":" + rs.getString(2);
            }
        }
    }

    private static void ujiKucing() throws Exception {
        PengelolaKucing.inisialisasi();
        PengelolaKucing p = PengelolaKucing.getInstance();
        cek(p.getTotalKucing() == 0, "Pemuatan tabel kosong menjadi linked list berhasil");
        p.tambahKucing(kucing("K001", "Milo ' Uji"));
        p.tambahKucing(kucing("K002", "Luna Uji"));
        String lunaSebelum = versiKucing("K002");
        PengelolaKucing ulang = new PengelolaKucing(new PenyimpananKucing());
        cek(ulang.getTotalKucing() == 2 && ulang.cariKucingById("K001").getNama().equals("Milo ' Uji"),
                "Tambah dan muat ulang kucing dari PostgreSQL berhasil, termasuk teks bertanda petik");
        cek(p.cariKucing("milo").length == 1 && p.idKucingBerikutnya().equals("K003"), "Pencarian dan ID otomatis bekerja");
        LocalDate masuk = LocalDate.of(2026, 11, 28);
        LocalDate keluar = masuk.plusDays(2);
        p.tambahPenitipan(new Penitipan("P001", "K001", masuk, keluar, "Grooming", "Catatan uji", Penitipan.STATUS_DITITIPKAN));
        try {
            p.tambahPenitipan(new Penitipan("P002", "K001", masuk, keluar, "Grooming", "", Penitipan.STATUS_DITITIPKAN));
            throw new AssertionError("Penitipan aktif kedua diterima");
        } catch (IllegalStateException expected) {
            cek(true, "Penitipan aktif kedua ditolak oleh pengelola");
        }
        try {
            p.hapusKucing("K001");
            throw new AssertionError("Kucing aktif berhasil dihapus");
        } catch (IllegalStateException expected) {
            cek(true, "Kucing yang masih dititipkan tidak dapat dihapus");
        }
        try (Connection c = KoneksiDatabase.buka(); Statement st = c.createStatement()) {
            try {
                st.executeUpdate("INSERT INTO penitipan (id_penitipan,id_kucing,tanggal_masuk,tanggal_keluar,jenis_perawatan,status) "
                        + "VALUES ('P999','K001','2026-11-28','2026-11-30','Grooming','Sedang Dititipkan')");
                throw new AssertionError("Database menerima penitipan aktif kedua");
            } catch (SQLException expected) {
                cek("23505".equals(expected.getSQLState()), "Constraint PostgreSQL menolak penitipan aktif kedua");
            }
        }
        p.ubahKucing("K001", kucing("K001", "Milo Baru"));
        p.ubahPenitipan("P001", "P001", masuk, keluar.plusDays(1), "Penitipan biasa", "Catatan baru");
        ulang = new PengelolaKucing(new PenyimpananKucing());
        cek(ulang.cariKucingById("K001").getNama().equals("Milo Baru")
                && ulang.cariPenitipanById("P001").getCatatan().equals("Catatan baru")
                && ulang.cariPenitipanById("P001").getTanggalKeluar().equals(keluar.plusDays(1)),
                "Perubahan kucing, relasi penitipan, catatan, dan tanggal tersimpan");
        p.selesaikanPenitipan("P001");
        ulang = new PengelolaKucing(new PenyimpananKucing());
        cek(ulang.riwayat("Milo").length == 1 && ulang.getJumlahPenitipanAktif() == 0,
                "Status Selesai dan riwayat bertahan setelah pemuatan ulang");

        // Constraint tambahan hanya pada schema uji untuk memicu kegagalan di tengah penyimpanan.
        try (Connection c = KoneksiDatabase.buka(); Statement st = c.createStatement()) {
            st.executeUpdate("ALTER TABLE kucing ADD CONSTRAINT tolak_data_uji CHECK (nama <> 'Gagal Uji')");
        }
        try {
            p.tambahKucing(kucing("K003", "Gagal Uji"));
            throw new AssertionError("Penyimpanan yang melanggar constraint diterima");
        } catch (IOException expected) {
            cek(p.getTotalKucing() == 2 && p.cariKucingById("K003") == null && p.riwayat("").length == 1,
                    "Kegagalan SQL tidak mengubah data di memori");
        }
        ulang = new PengelolaKucing(new PenyimpananKucing());
        cek(ulang.getTotalKucing() == 2 && ulang.riwayat("").length == 1,
                "Rollback menjaga kucing dan penitipan lama tetap utuh di PostgreSQL");
        try {
            p.ubahKucing("K001", kucing("K001", "Gagal Uji"));
            throw new AssertionError("UPDATE yang melanggar constraint diterima");
        } catch (IOException expected) {
            cek(p.cariKucingById("K001").getNama().equals("Milo Baru"), "UPDATE gagal tidak mengubah objek memori");
        }
        p.ubahKucing("k001", kucing("K010", "Milo Baru"));
        ulang = new PengelolaKucing(new PenyimpananKucing());
        cek(ulang.cariPenitipanById("P001").getIdKucing().equals("K010")
                && p.cariPenitipanById("P001").getIdKucing().equals("K010"), "Perubahan ID kucing mengikuti relasi di database dan memori");
        p.tambahPenitipan(new Penitipan("P002", "k010", masuk, keluar, "Grooming", "", Penitipan.STATUS_DITITIPKAN));
        try (Connection c = KoneksiDatabase.buka(); Statement st = c.createStatement()) {
            st.executeUpdate("ALTER TABLE penitipan ADD CONSTRAINT tolak_catatan CHECK (catatan <> 'Gagal')");
        }
        try {
            p.ubahPenitipan("P002", "P002", masuk, keluar, "Grooming", "Gagal", Penitipan.STATUS_SELESAI);
            throw new AssertionError("Edit gagal diterima");
        } catch (IOException expected) {
            ulang = new PengelolaKucing(new PenyimpananKucing());
            cek(p.cariPenitipanById("P002").isAktif() && ulang.cariPenitipanById("P002").isAktif(),
                    "Edit detail dan status gagal secara utuh tanpa mengubah memori");
        }
        p.ubahPenitipan("P002", "P002", masuk, keluar, "Grooming", "Selesai bersama", Penitipan.STATUS_SELESAI);
        ulang = new PengelolaKucing(new PenyimpananKucing());
        cek(!ulang.cariPenitipanById("P002").isAktif()
                && ulang.cariPenitipanById("P002").getCatatan().equals("Selesai bersama"), "Detail dan status selesai tersimpan dalam satu edit");
        p.hapusPenitipan("P001");
        cek(lunaSebelum.equals(versiKucing("K002")), "Baris kucing lain tidak ditulis ulang selama tambah, ubah, selesai, dan hapus penitipan");
        p.hapusKucing("K010");
        cek(new PengelolaKucing(new PenyimpananKucing()).cariPenitipanById("P002") == null,
                "Hapus kucing menghapus riwayatnya melalui CASCADE");
        cek(lunaSebelum.equals(versiKucing("K002")), "Menghapus satu kucing tidak menulis ulang kucing lain");
        p.hapusKucing("K002");
        ulang = new PengelolaKucing(new PenyimpananKucing());
        cek(ulang.getTotalKucing() == 0 && ulang.semuaPenitipan().length == 0, "Hapus penitipan dan kucing tersimpan permanen");
        cek(PengelolaAkun.login("admin_uji", "Uji12345"), "Penyimpanan kucing tidak menghapus akun admin");
    }
}
