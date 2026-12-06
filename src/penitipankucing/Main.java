package penitipankucing;

import javax.swing.JOptionPane;
import penitipankucing.service.PengelolaKucing;
import penitipankucing.view.LoginForm;

// Titik awal: muat data ke memori, lalu tampilkan login.
public class Main {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            try {
                PengelolaKucing.inisialisasi();
            } catch (java.io.IOException e) {
                JOptionPane.showMessageDialog(null,
                        "Data kucing tidak dapat dibaca.\n" + e.getMessage()
                        + "\n\nAplikasi ditutup agar data lama tidak tertimpa.",
                        "Kesalahan", JOptionPane.ERROR_MESSAGE);
                System.exit(1);
                return;
            }
            new LoginForm().setVisible(true);
        });
    }
}
