package penitipankucing.model;

// Profil admin yang sedang login, tanpa password atau hash.
public class Akun {
    private final String username;
    private final String namaLengkap;
    private final String email;
    private final String nomorTelepon;

    public Akun(String username, String namaLengkap, String email, String nomorTelepon) {
        this.username = username;
        this.namaLengkap = namaLengkap;
        this.email = email;
        this.nomorTelepon = nomorTelepon;
    }

    public String getUsername() {
        return username;
    }
    public String getNamaLengkap() {
        return namaLengkap;
    }
    public String getEmail() {
        return email;
    }
    public String getNomorTelepon() {
        return nomorTelepon;
    }
}
