package penitipankucing.service;

import java.io.IOException;
import java.lang.reflect.Proxy;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;
import penitipankucing.strukturdata.KucingLinkedList;
import java.util.logging.Logger;
import penitipankucing.model.*;

// Jalankan main untuk menguji pengelola tanpa menghubungi database pengguna.
public class UjiPengelola {
    public static void main(String[] args) throws Exception {
        ujiKucing();
        ujiAkun();
        System.out.println("LULUS: CRUD, pencarian, riwayat, memori tetap utuh saat gagal simpan, register, login, dan logout.");
    }

    private static void cek(boolean benar) {
        if (!benar) throw new AssertionError("Hasil tidak sesuai harapan");
    }

    private static Kucing kucing(String id, String nama) {
        return new Kucing(id, nama, Kucing.JANTAN, "Persia", 2, "Putih", new Pemilik("Budi", "081234567890"));
    }

    private static Penitipan penitipan(String id) {
        return new Penitipan(id, "K001", LocalDate.of(2026, 11, 28), LocalDate.of(2026, 11, 29),
                "Grooming", "", Penitipan.STATUS_DITITIPKAN);
    }

    private static void ujiKucing() throws Exception {
        PenyimpananMemori penyimpanan = new PenyimpananMemori();
        PengelolaKucing.inisialisasi(penyimpanan);
        PengelolaKucing pengelola = PengelolaKucing.getInstance();
        cek(pengelola.idKucingBerikutnya().equals("K001"));
        pengelola.tambahKucing(kucing("K001", "Milo"));
        pengelola.tambahKucing(kucing("K002", "Luna"));
        cek(pengelola.cariKucing("mILo").length == 1);
        cek(pengelola.cariKucing("Budi").length == 2);
        try {
            pengelola.tambahKucing(kucing("k001", "Duplikat"));
            throw new AssertionError("ID duplikat diterima");
        } catch (IllegalArgumentException expected) { }
        pengelola.tambahPenitipan(penitipan("P001"));
        try {
            pengelola.tambahPenitipan(penitipan("P002"));
            throw new AssertionError("Penitipan aktif kedua diterima");
        } catch (IllegalStateException expected) { }
        try {
            pengelola.hapusKucing("K001");
            throw new AssertionError("Kucing aktif dihapus");
        } catch (IllegalStateException expected) { }
        pengelola.ubahKucing("K001", kucing("K001", "Milo Baru"));
        cek(pengelola.cariKucingById("K001").getDaftarPenitipan().length == 1);
        pengelola.ubahPenitipan("P001", "P001", LocalDate.of(2026, 11, 28), LocalDate.of(2026, 11, 30), "Penitipan biasa", "Makan pagi");
        pengelola.selesaikanPenitipan("P001");
        cek(pengelola.riwayat("Milo").length == 1);
        cek(pengelola.getJumlahPenitipanAktif() == 0 && pengelola.getJumlahPenitipanSelesai() == 1);
        PengelolaKucing dimuatUlang = new PengelolaKucing(penyimpanan);
        cek(dimuatUlang.riwayat("").length == 1);
        penyimpanan.gagal = true;
        try {
            pengelola.tambahKucing(kucing("K003", "Gagal"));
            throw new AssertionError("Kesalahan simpan tidak diteruskan");
        } catch (IOException expected) { }
        cek(pengelola.cariKucingById("K003") == null);
        penyimpanan.gagal = false;
        pengelola.hapusPenitipan("P001");
        pengelola.hapusKucing("K001");
        pengelola.hapusKucing("K002");
        cek(pengelola.getTotalKucing() == 0 && pengelola.semuaPenitipan().length == 0);
    }

    private static class PenyimpananMemori extends PenyimpananKucing {
        KucingLinkedList tersimpan = new KucingLinkedList();
        boolean gagal;

        public KucingLinkedList muat() { return salin(tersimpan); }
        private void periksa() throws IOException {
            if (gagal) throw new IOException("Simulasi kegagalan simpan");
        }
        private Kucing cari(String id) {
            for (Kucing k : tersimpan.toArray()) if (k.getIdKucing().equals(id)) return k;
            throw new NoSuchElementException();
        }
        private Penitipan cariPenitipan(String id) {
            for (Kucing k : tersimpan.toArray()) {
                for (Penitipan p : k.getDaftarPenitipan()) if (p.getIdPenitipan().equals(id)) return p;
            }
            throw new NoSuchElementException();
        }
        public void tambahKucing(Kucing k) throws IOException {
            periksa();
            KucingLinkedList satu = new KucingLinkedList();
            satu.tambah(k);
            tersimpan.tambah(salin(satu).toArray()[0]);
        }
        public void ubahKucing(String id, Kucing k) throws IOException {
            periksa(); cari(id).perbarui(k);
        }
        public void hapusKucing(String id) throws IOException {
            periksa(); tersimpan.hapus(cari(id));
        }
        public void tambahPenitipan(Penitipan p) throws IOException {
            periksa();
            cari(p.getIdKucing()).tambahPenitipan(new Penitipan(p.getIdPenitipan(), p.getIdKucing(),
                    p.getTanggalMasuk(), p.getTanggalKeluar(), p.getJenisPerawatan(), p.getCatatan(), p.getStatus()));
        }
        public void ubahPenitipan(String id, Penitipan baru) throws IOException {
            periksa();
            Penitipan p = cariPenitipan(id);
            p.setIdPenitipan(baru.getIdPenitipan());
            p.setTanggal(baru.getTanggalMasuk(), baru.getTanggalKeluar());
            p.setJenisPerawatan(baru.getJenisPerawatan());
            p.setCatatan(baru.getCatatan());
            if (!baru.isAktif()) p.selesaikan();
        }
        public void selesaikanPenitipan(String id) throws IOException {
            periksa(); cariPenitipan(id).selesaikan();
        }
        public void hapusPenitipan(String id) throws IOException {
            periksa();
            Penitipan p = cariPenitipan(id);
            cari(p.getIdKucing()).hapusPenitipan(p);
        }
        private KucingLinkedList salin(KucingLinkedList sumber) {
            KucingLinkedList hasil = new KucingLinkedList();
            for (Kucing k : sumber.toArray()) {
                Kucing baru = new Kucing(k.getIdKucing(), k.getNama(), k.getJenisKelamin(), k.getRas(), k.getUmur(), k.getWarna(),
                        new Pemilik(k.getPemilik().getNama(), k.getPemilik().getNomorTelepon()));
                for (Penitipan p : k.getDaftarPenitipan()) {
                    baru.tambahPenitipan(new Penitipan(p.getIdPenitipan(), p.getIdKucing(), p.getTanggalMasuk(), p.getTanggalKeluar(),
                            p.getJenisPerawatan(), p.getCatatan(), p.getStatus()));
                }
                hasil.tambah(baru);
            }
            return hasil;
        }
    }

    private static void ujiAkun() throws Exception {
        DriverAkun driver = new DriverAkun();
        Path konfigurasi = Files.createTempFile(Path.of("build"), "uji-akun-", ".properties");
        java.io.File sebelumnya = KoneksiDatabase.getBerkasKonfigurasi();
        DriverManager.registerDriver(driver);
        try {
            Files.writeString(konfigurasi, "db.url=jdbc:uji-akun:memori\ndb.user=penguji\ndb.password=\n");
            KoneksiDatabase.setBerkasKonfigurasi(konfigurasi.toFile());
            cek(!PengelolaAkun.adaAkun());
            cek(PengelolaAkun.validasi("Budi", "salah", "081234567890", "budi", "rahasia123") != null);
            cek(PengelolaAkun.register("Budi", "budi@example.com", "0812-3456-7890", "budi", "rahasia123") == null);
            cek(PengelolaAkun.adaAkun());
            cek(!driver.akun[0][2].equals("rahasia123"));
            cek(Base64.getDecoder().decode(driver.akun[0][1]).length == 16);
            cek(PengelolaAkun.register("Budi", "lain@example.com", "081234567890", "BUDI", "rahasia123") != null);
            cek(PengelolaAkun.register("Budi", "BUDI@example.com", "081234567890", "lain", "rahasia123") != null);
            cek(!PengelolaAkun.login("budi", "salah"));
            cek(PengelolaAkun.login("BUDI", "rahasia123"));
            cek(PengelolaAkun.getAkunAktif().getNamaLengkap().equals("Budi"));
            cek(PengelolaAkun.getAkunAktif().getNomorTelepon().equals("081234567890"));
            PengelolaAkun.logout();
            cek(!PengelolaAkun.isSudahLogin());
            cek(PengelolaAkun.login("BUDI@EXAMPLE.COM", "rahasia123"));
            cek(!PengelolaAkun.login("tidak-ada", "rahasia123"));
            driver.akun[0][2] = "hash rusak";
            cek(!PengelolaAkun.login("budi", "rahasia123"));
        } finally {
            PengelolaAkun.logout();
            KoneksiDatabase.setBerkasKonfigurasi(sebelumnya);
            DriverManager.deregisterDriver(driver);
            Files.deleteIfExists(konfigurasi);
        }
    }

    // JDBC pengganti khusus tes: query akun berjalan di memori, bukan PostgreSQL pengguna.
    private static class DriverAkun implements Driver {
        String[][] akun = new String[0][];
        public boolean acceptsURL(String url) { return url.startsWith("jdbc:uji-akun:"); }
        public Connection connect(String url, Properties info) {
            if (!acceptsURL(url)) return null;
            return proxy(Connection.class, (obj, method, args) -> {
                switch (method.getName()) {
                    case "prepareStatement": return statement((String) args[0]);
                    case "createStatement": return statement(null);
                    case "close": return null;
                    default: throw new UnsupportedOperationException(method.getName());
                }
            });
        }
        private PreparedStatement statement(String sql) {
            String[] nilai = new String[6];
            return proxy(PreparedStatement.class, (obj, method, args) -> {
                switch (method.getName()) {
                    case "setString": nilai[(int) args[0] - 1] = (String) args[1]; return null;
                    case "executeUpdate":
                        cek(sql.startsWith("INSERT INTO akun"));
                        akun = Arrays.copyOf(akun, akun.length + 1);
                        akun[akun.length - 1] = nilai.clone();
                        return 1;
                    case "executeQuery":
                        String query = sql == null ? (String) args[0] : sql;
                        String[][] hasil = new String[akun.length][];
                        int jumlahHasil = 0;
                        for (String[] a : akun) {
                            boolean cocok = query.equals("SELECT 1 FROM akun LIMIT 1")
                                    || (query.contains("lower(username)") && a[0].equalsIgnoreCase(nilai[0]))
                                    || (query.contains("lower(email)") && a[4].equalsIgnoreCase(nilai[0]));
                            if (cocok) hasil[jumlahHasil++] = a;
                        }
                        final int jumlah = jumlahHasil;
                        int[] posisi = {-1};
                        return proxy(ResultSet.class, (r, m, v) -> {
                            switch (m.getName()) {
                                case "next": return ++posisi[0] < jumlah;
                                case "getString": return hasil[posisi[0]][(int) v[0] - 1];
                                case "close": return null;
                                default: throw new UnsupportedOperationException(m.getName());
                            }
                        });
                    case "close": return null;
                    default: throw new UnsupportedOperationException(method.getName());
                }
            });
        }
        public DriverPropertyInfo[] getPropertyInfo(String url, Properties info) { return new DriverPropertyInfo[0]; }
        public int getMajorVersion() { return 1; }
        public int getMinorVersion() { return 0; }
        public boolean jdbcCompliant() { return false; }
        public Logger getParentLogger() { return Logger.getGlobal(); }
    }

    private static <T> T proxy(Class<T> type, java.lang.reflect.InvocationHandler handler) {
        return type.cast(Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[]{type}, handler));
    }
}
