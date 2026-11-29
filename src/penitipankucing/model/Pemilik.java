package penitipankucing.model;

// Data pemilik; nomor telepon harus 10-15 digit dengan awalan + opsional.
public class Pemilik {

    private static final String POLA_TELEPON = "\\+?[0-9]{10,15}";
    private String nama;
    private String nomorTelepon;

    // Constructor menyimpan nama dan telepon setelah memastikan keduanya valid.
    public Pemilik(String nama, String nomorTelepon) {
        this.nama = Periksa.wajib(nama, "Nama pemilik");
        this.nomorTelepon = periksaTelepon(nomorTelepon);
    }

    // Memeriksa format telepon untuk form; spasi dan tanda minus diabaikan.
    public static boolean teleponValid(String telepon) {
        return telepon != null && telepon.trim().replaceAll("[\\s-]", "").matches(POLA_TELEPON);
    }

    // Membersihkan telepon dan melempar kesalahan jika tidak sesuai pola 10-15 digit.
    private static String periksaTelepon(String telepon) {
        String bersih = Periksa.wajib(telepon, "Nomor telepon").replaceAll("[\\s-]", "");
        if (!bersih.matches(POLA_TELEPON)) {
            throw new IllegalArgumentException("Nomor telepon 10-15 digit (boleh diawali +).");
        }
        return bersih;
    }

    // Getter membaca atribut private; setter memperbaruinya dengan validasi.
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = Periksa.wajib(nama, "Nama pemilik"); }
    public String getNomorTelepon() { return nomorTelepon; }
    public void setNomorTelepon(String nomorTelepon) {
        this.nomorTelepon = periksaTelepon(nomorTelepon);
    }
}
