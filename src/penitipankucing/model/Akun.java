package penitipankucing.model;

// Profil admin yang sedang login, tanpa password atau hash.
public class Akun {
    private final String username;
    private final String namaLengkap;
    private final String email;
    private final String nomorTelepon;

    // Constructor menyimpan profil hasil login; atribut final tidak diganti setelah objek dibuat.
    public Akun(String username, String namaLengkap, String email, String nomorTelepon) {
        this.username = username;
        this.namaLengkap = namaLengkap;
        this.email = email;
        this.nomorTelepon = nomorTelepon;
    }

    // Getter menyediakan data profil untuk ditampilkan tanpa membuka akses ubah langsung.
    public String getUsername() { return username; }
    public String getNamaLengkap() { return namaLengkap; }
    public String getEmail() { return email; }
    public String getNomorTelepon() { return nomorTelepon; }
}
