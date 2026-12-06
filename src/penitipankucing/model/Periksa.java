package penitipankucing.model;

// Validasi bersama: rapikan teks dan tolak isian wajib yang kosong.
final class Periksa {
    private Periksa() { }

    static String wajib(String nilai, String namaField) {
        if (nilai == null || nilai.trim().isEmpty()) {
            throw new IllegalArgumentException(namaField + " wajib diisi.");
        }
        return nilai.trim();
    }
}
