package penitipankucing.view;

// Kontrak panel Dashboard: segarkan isi dan tentukan tombol untuk Enter.
public interface Halaman {

    void muatUlang();

    // Menentukan tombol yang dijalankan saat Enter ditekan; null jika panel tidak memilikinya.
    javax.swing.JButton getTombolUtama();
}
