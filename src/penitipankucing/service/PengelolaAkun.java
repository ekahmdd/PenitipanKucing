package penitipankucing.service;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import penitipankucing.model.Akun;

// Mengatur register, login/logout, pemeriksaan password, dan query penyimpanan akun.
public class PengelolaAkun {

    private static final String SQL_ADA = "SELECT 1 FROM akun LIMIT 1";
    private static final String SQL_CARI =
            "SELECT username, salt, hash, nama, email, telepon FROM akun WHERE lower(username) = lower(?) OR lower(email) = lower(?) ORDER BY id_akun LIMIT 1";
    private static final String SQL_USERNAME = "SELECT 1 FROM akun WHERE lower(username) = lower(?)";
    private static final String SQL_EMAIL = "SELECT 1 FROM akun WHERE lower(email) = lower(?)";
    private static final String SQL_TAMBAH =
            "INSERT INTO akun (username, salt, hash, nama, email, telepon) VALUES (?, ?, ?, ?, ?, ?)";

    public static final String F_NAMA = "nama";
    public static final String F_EMAIL = "email";
    public static final String F_TELEPON = "telepon";
    public static final String F_USERNAME = "username";
    public static final String F_PASSWORD = "password";

    private static final String POLA_USERNAME = "[A-Za-z0-9._-]{3,20}";
    private static final String POLA_NAMA = "[\\p{L}][\\p{L} .'-]{2,49}";
    private static final String POLA_EMAIL = "[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}";
    private static final String POLA_TELEPON = "\\+?[0-9]{10,15}";
    private static final int PASSWORD_MIN = 6;

    // Menyimpan profil admin selama login; null berarti belum ada sesi login.
    private static Akun akunAktif = null;

    private PengelolaAkun() { }

    public static class Kesalahan {
        private final String field;
        private final String pesan;

        public Kesalahan(String field, String pesan) {
            this.field = field;
            this.pesan = pesan;
        }

        public String getField() {
            return field;
        }
        public String getPesan() {
            return pesan;
        }
    }

    public static String lokasiPenyimpanan() {
        return KoneksiDatabase.lokasi();
    }

    public static boolean login(String identitas, String password) throws IOException {
        akunAktif = null;
        if (identitas == null || password == null) {
            return false;
        }
        DataLogin dataAkun = cariAkun(identitas.trim());
        if (dataAkun == null) {
            return false;
        }
        try {
            byte[] salt = Base64.getDecoder().decode(dataAkun.salt);
            byte[] tersimpan = Base64.getDecoder().decode(dataAkun.hash);
            byte[] hashMasukan = hash(salt, password);
            boolean passwordCocok = MessageDigest.isEqual(tersimpan, hashMasukan);
            if (passwordCocok) {
                akunAktif = new Akun(dataAkun.username, dataAkun.nama, dataAkun.email, dataAkun.telepon);
                return true;
            }
        } catch (IllegalArgumentException e) {
            // Salt atau hash yang rusak dianggap sebagai login yang tidak cocok.
        }
        return false;
    }

    public static Kesalahan validasi(String nama, String email, String telepon,
                                     String username, String password) {
        if (kosong(nama)) {
            return new Kesalahan(F_NAMA, "Nama lengkap wajib diisi.");
        }
        if (!nama.trim().matches(POLA_NAMA)) {
            return new Kesalahan(F_NAMA, "Nama lengkap 3-50 huruf (boleh spasi . ' -).");
        }
        if (kosong(email)) {
            return new Kesalahan(F_EMAIL, "Email wajib diisi.");
        }
        if (!email.trim().matches(POLA_EMAIL)) {
            return new Kesalahan(F_EMAIL, "Format email tidak valid.");
        }
        if (kosong(telepon)) {
            return new Kesalahan(F_TELEPON, "Nomor telepon wajib diisi.");
        }
        if (!normalTelepon(telepon).matches(POLA_TELEPON)) {
            return new Kesalahan(F_TELEPON, "Nomor telepon 10-15 digit (boleh diawali +).");
        }
        if (kosong(username)) {
            return new Kesalahan(F_USERNAME, "Username wajib diisi.");
        }
        if (!username.trim().matches(POLA_USERNAME)) {
            return new Kesalahan(F_USERNAME, "Username 3-20 karakter (huruf, angka, . _ -).");
        }
        if (password == null || password.isEmpty()) {
            return new Kesalahan(F_PASSWORD, "Password wajib diisi.");
        }
        if (password.length() < PASSWORD_MIN || !password.matches(".*\\p{L}.*") || !password.matches(".*[0-9].*")) {
            return new Kesalahan(F_PASSWORD, "Password min. 6 karakter (huruf dan angka).");
        }
        return null;
    }

    public static Kesalahan register(String nama, String email, String telepon,
                                     String username, String password) throws IOException {
        Kesalahan k = validasi(nama, email, telepon, username, password);
        if (k != null) {
            return k;
        }
        nama = nama.trim();
        email = email.trim();
        telepon = normalTelepon(telepon);
        username = username.trim();

        if (akunAda(SQL_USERNAME, username)) {

            return new Kesalahan(F_USERNAME, "Username sudah dipakai.");

        }
        if (akunAda(SQL_EMAIL, email)) {
            return new Kesalahan(F_EMAIL, "Email sudah terdaftar.");
        }
        // Simpan salt acak dan hash; password asli tidak ditulis ke database.
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        String saltTeks = Base64.getEncoder().encodeToString(salt);
        byte[] hasilHash = hash(salt, password);
        String hashTeks = Base64.getEncoder().encodeToString(hasilHash);
        DataLogin akunBaru = new DataLogin(username, saltTeks, hashTeks, nama, email, telepon);
        simpanAkun(akunBaru);
        return null;
    }

    public static void logout() {
        akunAktif = null;
    }
    public static boolean isSudahLogin() {
        return akunAktif != null;
    }
    public static Akun getAkunAktif() {
        return akunAktif;
    }

    private static boolean kosong(String s) {
        return s == null || s.trim().isEmpty();
    }

    private static String normalTelepon(String s) {
        if (s == null) {
            return "";
        }
        return s.trim().replaceAll("[\\s-]", "");
    }

    private static byte[] hash(byte[] salt, String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt);
            return md.digest(password.getBytes(StandardCharsets.UTF_8));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 tidak tersedia", e);
        }
    }

    public static boolean adaAkun() throws IOException {
        try (Connection c = KoneksiDatabase.buka();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(SQL_ADA)) {
            return rs.next();
        } catch (SQLException e) {
            throw gagal("membaca", e);
        }
    }

    private static DataLogin cariAkun(String identitas) throws IOException {
        try (Connection c = KoneksiDatabase.buka();
             PreparedStatement ps = c.prepareStatement(SQL_CARI)) {
            ps.setString(1, identitas);
            ps.setString(2, identitas);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return new DataLogin(rs.getString(1), rs.getString(2), rs.getString(3),
                        rs.getString(4), rs.getString(5), rs.getString(6));
            }
        } catch (SQLException e) {
            throw gagal("membaca", e);
        }
    }

    private static void simpanAkun(DataLogin dataAkun) throws IOException {
        try (Connection c = KoneksiDatabase.buka();
             PreparedStatement ps = c.prepareStatement(SQL_TAMBAH)) {
            ps.setString(1, dataAkun.username);
            ps.setString(2, dataAkun.salt);
            ps.setString(3, dataAkun.hash);
            ps.setString(4, dataAkun.nama);
            ps.setString(5, dataAkun.email);
            ps.setString(6, dataAkun.telepon);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw gagal("menyimpan", e);
        }
    }

    private static boolean akunAda(String sql, String nilai) throws IOException {
        try (Connection c = KoneksiDatabase.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nilai);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw gagal("membaca", e);
        }
    }

    private static IOException gagal(String aksi, SQLException e) {
        return new IOException("Gagal " + aksi + " data akun di " + lokasiPenyimpanan() + ": " + KoneksiDatabase.jelaskan(e), e);
    }

    private static class DataLogin {
        final String username, salt, hash, nama, email, telepon;

        DataLogin(String username, String salt, String hash, String nama, String email, String telepon) {
            this.username = username;
            this.salt = salt;
            this.hash = hash;
            this.nama = nama;
            this.email = email;
            this.telepon = telepon;
        }
    }
}
