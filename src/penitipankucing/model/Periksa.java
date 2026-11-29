package penitipankucing.model;

// Validasi bersama: rapikan teks dan tolak isian wajib yang kosong.
final class Periksa {
    private Periksa() { }

    // Mengembalikan teks tanpa spasi tepi; melempar kesalahan jika null atau kosong.
    static String wajib(String nilai, String namaField) {
        if (nilai == null || nilai.trim().isEmpty()) {
            throw new IllegalArgumentException(namaField + " wajib diisi.");
        }
        return nilai.trim();
    }
}
