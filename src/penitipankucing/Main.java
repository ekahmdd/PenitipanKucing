package penitipankucing;

import javax.swing.JOptionPane;
import penitipankucing.service.PengelolaKucing;
import penitipankucing.view.LoginForm;

// Titik awal: muat data ke memori, lalu tampilkan login.
public class Main {
    // Metode pertama yang dijalankan Java ketika aplikasi dibuka.
    public static void main(String[] args) {
        // Jalankan antarmuka pada thread Swing.
        java.awt.EventQueue.invokeLater(() -> {
            try {
                // Membaca kucing dan penitipan dari database untuk disimpan dalam linked list.
                PengelolaKucing.inisialisasi();
            } catch (java.io.IOException e) {
                JOptionPane.showMessageDialog(null,
                        "Data kucing tidak dapat dibaca.\n" + e.getMessage()
                        + "\n\nAplikasi ditutup agar data lama tidak tertimpa.",
                        "Kesalahan", JOptionPane.ERROR_MESSAGE);
                // Menghentikan aplikasi jika data gagal dimuat agar proses tidak memakai data kosong.
                System.exit(1);
                return;
            }
            // Membuat objek jendela login dan menampilkannya setelah pemuatan berhasil.
            new LoginForm().setVisible(true);
        });
    }
}
