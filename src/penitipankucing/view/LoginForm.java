package penitipankucing.view;

import java.io.IOException;
import penitipankucing.service.PengelolaAkun;

// Halaman masuk; login berhasil membuka Dashboard.
public class LoginForm extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LoginForm.class.getName());

    private static final char ECHO = '\u2022';

    // Constructor membuat komponen, menengahkan jendela, dan menghubungkan Enter dengan tombol Login.
    public LoginForm() {
        initComponents();
        setLocationRelativeTo(null);
        getRootPane().setDefaultButton(btnLogin);
        btnDaftar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlKiri = new javax.swing.JPanel();
        lblAppJudul = new javax.swing.JLabel();
        lblAppSub = new javax.swing.JLabel();
        pnlKanan = new javax.swing.JPanel();
        lblMasuk = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        chkTampil = new javax.swing.JCheckBox();
        lblPesan = new javax.swing.JLabel();
        btnLogin = new javax.swing.JButton();
        btnDaftar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login - Sistem Penitipan Kucing");
        setResizable(false);

        pnlKiri.setBackground(new java.awt.Color(11, 42, 91));

        lblAppJudul.setFont(new java.awt.Font("Segoe UI", 1, 28));
        lblAppJudul.setForeground(new java.awt.Color(255, 255, 255));
        lblAppJudul.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAppJudul.setText("Penitipan Kucing");

        lblAppSub.setFont(new java.awt.Font("Segoe UI", 0, 14));
        lblAppSub.setForeground(new java.awt.Color(191, 208, 238));
        lblAppSub.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAppSub.setText("Sistem Informasi Admin");

        javax.swing.GroupLayout pnlKiriLayout = new javax.swing.GroupLayout(pnlKiri);
        pnlKiri.setLayout(pnlKiriLayout);
        pnlKiriLayout.setHorizontalGroup(
            pnlKiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblAppJudul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblAppSub, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlKiriLayout.setVerticalGroup(
            pnlKiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKiriLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblAppJudul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblAppSub)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pnlKanan.setBackground(new java.awt.Color(255, 255, 255));
        pnlKanan.setPreferredSize(new java.awt.Dimension(420, 520));

        lblMasuk.setFont(new java.awt.Font("Segoe UI", 1, 22));
        lblMasuk.setForeground(new java.awt.Color(11, 42, 91));
        lblMasuk.setText("Selamat Datang");

        lblSub.setFont(new java.awt.Font("Segoe UI", 0, 13));
        lblSub.setForeground(new java.awt.Color(102, 102, 102));
        lblSub.setText("Masuk ke akun admin Anda");

        lblUsername.setText("Username atau Email");

        lblPassword.setText("Password");

        chkTampil.setBackground(new java.awt.Color(255, 255, 255));
        chkTampil.setText("Tampilkan password");
        chkTampil.setFocusPainted(false);
        chkTampil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkTampilActionPerformed(evt);
            }
        });

        lblPesan.setForeground(new java.awt.Color(204, 0, 0));
        lblPesan.setText(" ");

        btnLogin.setBackground(new java.awt.Color(11, 42, 91));
        btnLogin.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setText("Login");
        btnLogin.setBorderPainted(false);
        btnLogin.setFocusPainted(false);
        btnLogin.setOpaque(true);
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });

        btnDaftar.setBackground(new java.awt.Color(255, 255, 255));
        btnDaftar.setFont(new java.awt.Font("Segoe UI", 0, 13));
        btnDaftar.setForeground(new java.awt.Color(11, 42, 91));
        btnDaftar.setText("Belum punya akun? Daftar");
        btnDaftar.setBorderPainted(false);
        btnDaftar.setContentAreaFilled(false);
        btnDaftar.setFocusPainted(false);
        btnDaftar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDaftarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlKananLayout = new javax.swing.GroupLayout(pnlKanan);
        pnlKanan.setLayout(pnlKananLayout);
        pnlKananLayout.setHorizontalGroup(
            pnlKananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKananLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(pnlKananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMasuk, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSub, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblUsername, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtUsername, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblPassword, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPassword, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(chkTampil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblPesan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLogin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDaftar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(45, 45, 45))
        );
        pnlKananLayout.setVerticalGroup(
            pnlKananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKananLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblMasuk)
                .addGap(4, 4, 4)
                .addComponent(lblSub)
                .addGap(28, 28, 28)
                .addComponent(lblUsername)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(lblPassword)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(chkTampil)
                .addGap(6, 6, 6)
                .addComponent(lblPesan)
                .addGap(8, 8, 8)
                .addComponent(btnLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnDaftar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlKiri, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(pnlKanan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlKiri, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlKanan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void chkTampilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkTampilActionPerformed
        // Menampilkan atau menyamarkan password sesuai keadaan checkbox.
        txtPassword.setEchoChar(chkTampil.isSelected() ? (char) 0 : ECHO);
    }//GEN-LAST:event_chkTampilActionPerformed

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        // Memeriksa input dan kecocokan akun melalui PengelolaAkun; jika berhasil, membuka Dashboard.
        String identitas = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (identitas.isEmpty()) {
            tampilkanPesan("Username atau email wajib diisi.", txtUsername);
            return;
        }
        if (password.isEmpty()) {
            tampilkanPesan("Password wajib diisi.", txtPassword);
            return;
        }

        try {
            if (!PengelolaAkun.adaAkun()) {
                tampilkanPesan("Belum ada akun terdaftar. Silakan daftar dulu.", null);
                return;
            }
            if (PengelolaAkun.login(identitas, password)) {
                lblPesan.setText(" ");
                new DashboardForm().setVisible(true);
                dispose();
            } else {
                tampilkanPesan("Username/email atau password salah.", txtPassword);
                txtPassword.setText("");
            }
        } catch (IOException e) {
            logger.log(java.util.logging.Level.WARNING, "Gagal membaca data akun", e);
            tampilkanPesan("Gagal membaca data akun di " + PengelolaAkun.lokasiPenyimpanan(), null);
        }
    }//GEN-LAST:event_btnLoginActionPerformed

    private void btnDaftarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDaftarActionPerformed
        // Membuka form pendaftaran dan menutup login agar hanya satu jendela yang aktif.
        new RegisterForm().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnDaftarActionPerformed

    // Menulis pesan pada label dan memindahkan kursor ke kolom yang perlu diperbaiki.
    private void tampilkanPesan(String pesan, javax.swing.JComponent fokus) {
        lblPesan.setText(pesan);
        if (fokus != null) {
            fokus.requestFocus();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDaftar;
    private javax.swing.JButton btnLogin;
    private javax.swing.JCheckBox chkTampil;
    private javax.swing.JLabel lblAppJudul;
    private javax.swing.JLabel lblAppSub;
    private javax.swing.JLabel lblMasuk;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblPesan;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPanel pnlKanan;
    private javax.swing.JPanel pnlKiri;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
