package penitipankucing.service;

import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

// Membaca konfigurasi.properties, membuka koneksi JDBC, dan menjelaskan kesalahan database.
public final class KoneksiDatabase {
    public static final String BERKAS_KONFIGURASI = "konfigurasi.properties";
    public static final String URL_BAWAAN = "jdbc:postgresql://localhost:5432/penitipan_kucing";
    public static final String USER_BAWAAN = "postgres";

    private static File berkasKonfigurasi = new File(System.getProperty("user.dir"), BERKAS_KONFIGURASI);

    private KoneksiDatabase() { }

    // Menampung URL, username, dan password koneksi yang telah dibaca dari berkas.
    public static class Konfigurasi {
        private final String dbUrl;
        private final String dbUser;
        private final String dbPassword;

        Konfigurasi(String dbUrl, String dbUser, String dbPassword) {
            this.dbUrl = dbUrl;
            this.dbUser = dbUser;
            this.dbPassword = dbPassword;
        }

        public String getDbUrl() { return dbUrl; }
        public String getDbUser() { return dbUser; }
        public String getDbPassword() { return dbPassword; }
    }

    // Mengganti lokasi berkas pengaturan, misalnya ketika melakukan pengujian.
    public static void setBerkasKonfigurasi(File berkas) {
        berkasKonfigurasi = berkas;
    }

    // Mengembalikan berkas konfigurasi yang sedang digunakan.
    public static File getBerkasKonfigurasi() { return berkasKonfigurasi; }

    // Cari konfigurasi.properties di folder kerja; gunakan bawaan jika tidak ada.
    public static Konfigurasi baca() throws IOException {
        Properties p = new Properties();
        if (berkasKonfigurasi.isFile()) {
            String teks;
            try {
                teks = new String(Files.readAllBytes(berkasKonfigurasi.toPath()), StandardCharsets.UTF_8);
            } catch (IOException e) {
                throw new IOException("Berkas " + berkasKonfigurasi.getPath() + " tidak dapat dibaca: " + e.getMessage(), e);
            }
            if (teks.startsWith("\uFEFF")) teks = teks.substring(1);
            p.load(new StringReader(teks));
        }
        return dariProperties(p);
    }

    // Mengambil pengaturan atau nilai bawaan, lalu memastikan URL dan username tidak kosong.
    static Konfigurasi dariProperties(Properties p) throws IOException {
        String url = p.getProperty("db.url", URL_BAWAAN).trim();
        String user = p.getProperty("db.user", USER_BAWAAN).trim();
        if (url.isEmpty() || !url.startsWith("jdbc:")) {
            throw new IOException("db.url di " + berkasKonfigurasi.getPath()
                    + " harus diisi, contoh: " + URL_BAWAAN);
        }
        if (user.isEmpty()) {
            throw new IOException("db.user di " + berkasKonfigurasi.getPath() + " harus diisi (contoh: postgres).");
        }

        return new Konfigurasi(url, user, p.getProperty("db.password", "").trim());
    }

    // Meminta JDBC membuka koneksi baru; pemanggil bertanggung jawab menutupnya setelah selesai.
    static Connection buka() throws SQLException, IOException {
        Konfigurasi konfigurasi = baca();
        return DriverManager.getConnection(konfigurasi.getDbUrl(), konfigurasi.getDbUser(), konfigurasi.getDbPassword());
    }

    // Ubah kode kesalahan database menjadi pesan yang mudah dipahami.
    static String jelaskan(SQLException e) {
        String detail = e.getMessage() == null ? "" : e.getMessage().trim();
        String kode = e.getSQLState();
        String penjelasan;
        if (detail.contains("No suitable driver")) {
            penjelasan = "Driver JDBC PostgreSQL tidak ditemukan. Pastikan file postgresql-xx.jar ada di Libraries project (folder lib).";
        } else if ("28P01".equals(kode) || "28000".equals(kode) || detail.contains("password authentication failed")
                || detail.contains("no password was provided")) {
            penjelasan = "User atau password database salah. Periksa db.user dan db.password di konfigurasi.properties.";
        } else if ("3D000".equals(kode)) {
            penjelasan = "Database tidak ditemukan. Buat database penitipan_kucing di pgAdmin.";
        } else if ("42P01".equals(kode)) {
            penjelasan = "Tabel belum dibuat. Jalankan database/skema.sql di pgAdmin.";
        } else if (kode != null && kode.startsWith("08")) {
            penjelasan = "Tidak dapat terhubung ke server PostgreSQL. Pastikan PostgreSQL menyala dan db.url benar.";
        } else {
            return detail.isEmpty() ? "Kesalahan database tidak dikenal." : detail;
        }
        return detail.isEmpty() ? penjelasan : penjelasan + " (" + detail + ")";
    }


    // Memberikan alamat penyimpanan untuk pesan; kredensial tidak ditampilkan.
    public static String lokasi() {
        try {
            return "database PostgreSQL (" + baca().getDbUrl() + ")";
        } catch (IOException e) {
            return "database PostgreSQL";
        }
    }
}
