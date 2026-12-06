package penitipankucing.model;

// Data pemilik; nomor telepon harus 10-15 digit dengan awalan + opsional.
public class Pemilik {

    private static final String POLA_TELEPON = "\\+?[0-9]{10,15}";
    private String nama;
    private String nomorTelepon;

    public Pemilik(String nama, String nomorTelepon) {
        this.nama = Periksa.wajib(nama, "Nama pemilik");
        this.nomorTelepon = periksaTelepon(nomorTelepon);
    }

    public static boolean teleponValid(String telepon) {
        return telepon != null && telepon.trim().replaceAll("[\\s-]", "").matches(POLA_TELEPON);
    }

    private static String periksaTelepon(String telepon) {
        String bersih = Periksa.wajib(telepon, "Nomor telepon").replaceAll("[\\s-]", "");
        if (!bersih.matches(POLA_TELEPON)) {
            throw new IllegalArgumentException("Nomor telepon 10-15 digit (boleh diawali +).");
        }
        return bersih;
    }

    public String getNama() {
        return nama;
    }
    public void setNama(String nama) {
        this.nama = Periksa.wajib(nama, "Nama pemilik");
    }
    public String getNomorTelepon() {
        return nomorTelepon;
    }
    public void setNomorTelepon(String nomorTelepon) {
        this.nomorTelepon = periksaTelepon(nomorTelepon);
    }
}
