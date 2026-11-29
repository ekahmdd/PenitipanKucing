package penitipankucing.view;

import java.io.IOException;
import penitipankucing.service.PengelolaAkun;

// Pendaftaran admin; setelah berhasil, pengguna kembali ke halaman login.
public class RegisterForm extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RegisterForm.class.getName());

    private static final char ECHO = '\u2022';

    // Constructor membuat form pendaftaran dan menetapkan tombol Daftar sebagai aksi Enter.
    public RegisterForm() {
        initComponents();
        setLocationRelativeTo(null);
        getRootPane().setDefaultButton(btnDaftar);
        btnKembali.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlKiri = new javax.swing.JPanel();
        lblAppJudul = new javax.swing.JLabel();
        lblAppSub = new javax.swing.JLabel();
        pnlKanan = new javax.swing.JPanel();
        lblDaftar = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        lblNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblTelepon = new javax.swing.JLabel();
        txtTelepon = new javax.swing.JTextField();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        lblKonfirmasi = new javax.swing.JLabel();
        txtKonfirmasi = new javax.swing.JPasswordField();
        chkTampil = new javax.swing.JCheckBox();
        lblPesan = new javax.swing.JLabel();
        btnDaftar = new javax.swing.JButton();
        btnKembali = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Daftar Akun - Sistem Penitipan Kucing");
        setResizable(false);

        pnlKiri.setBackground(new java.awt.Color(11, 42, 91));

        lblAppJudul.setFont(new java.awt.Font("Segoe UI", 1, 28));
        lblAppJudul.setForeground(new java.awt.Color(255, 255, 255));
        lblAppJudul.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAppJudul.setText("Penitipan Kucing");

        lblAppSub.setFont(new java.awt.Font("Segoe UI", 0, 14));
        lblAppSub.setForeground(new java.awt.Color(191, 208, 238));
        lblAppSub.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAppSub.setText("Buat Akun Admin");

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
        pnlKanan.setPreferredSize(new java.awt.Dimension(420, 640));

        lblDaftar.setFont(new java.awt.Font("Segoe UI", 1, 22));
        lblDaftar.setForeground(new java.awt.Color(11, 42, 91));
        lblDaftar.setText("Buat Akun Baru");

        lblSub.setFont(new java.awt.Font("Segoe UI", 0, 13));
        lblSub.setForeground(new java.awt.Color(102, 102, 102));
        lblSub.setText("Lengkapi data berikut untuk mendaftar");

        lblNama.setText("Nama Lengkap");

        lblEmail.setText("Email");

        lblTelepon.setText("Nomor Telepon");

        lblUsername.setText("Username");

        lblPassword.setText("Password");

        lblKonfirmasi.setText("Konfirmasi Password");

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

        btnDaftar.setBackground(new java.awt.Color(11, 42, 91));
        btnDaftar.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnDaftar.setForeground(new java.awt.Color(255, 255, 255));
        btnDaftar.setText("Daftar");
        btnDaftar.setBorderPainted(false);
        btnDaftar.setFocusPainted(false);
        btnDaftar.setOpaque(true);
        btnDaftar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDaftarActionPerformed(evt);
            }
        });

        btnKembali.setBackground(new java.awt.Color(255, 255, 255));
        btnKembali.setFont(new java.awt.Font("Segoe UI", 0, 13));
        btnKembali.setForeground(new java.awt.Color(11, 42, 91));
        btnKembali.setText("Sudah punya akun? Login");
        btnKembali.setBorderPainted(false);
        btnKembali.setContentAreaFilled(false);
        btnKembali.setFocusPainted(false);
        btnKembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembaliActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlKananLayout = new javax.swing.GroupLayout(pnlKanan);
        pnlKanan.setLayout(pnlKananLayout);
        pnlKananLayout.setHorizontalGroup(
            pnlKananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKananLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(pnlKananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDaftar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSub, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblNama, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtNama, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblEmail, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtEmail, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblTelepon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtTelepon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblUsername, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtUsername, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblPassword, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPassword, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblKonfirmasi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtKonfirmasi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(chkTampil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblPesan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDaftar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnKembali, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(45, 45, 45))
        );
        pnlKananLayout.setVerticalGroup(
            pnlKananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKananLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblDaftar)
                .addGap(4, 4, 4)
                .addComponent(lblSub)
                .addGap(18, 18, 18)
                .addComponent(lblNama)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblEmail)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblTelepon)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTelepon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblUsername)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblPassword)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblKonfirmasi)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtKonfirmasi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(chkTampil)
                .addGap(4, 4, 4)
                .addComponent(lblPesan)
                .addGap(8, 8, 8)
                .addComponent(btnDaftar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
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
        // Menampilkan atau menyamarkan kedua kolom password secara bersamaan.
        char echo = chkTampil.isSelected() ? (char) 0 : ECHO;
        txtPassword.setEchoChar(echo);
        txtKonfirmasi.setEchoChar(echo);
    }//GEN-LAST:event_chkTampilActionPerformed

    private void btnDaftarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDaftarActionPerformed
        // Memeriksa isian dan konfirmasi password, lalu meminta PengelolaAkun mendaftarkan akun.
        String nama = txtNama.getText().trim();
        String email = txtEmail.getText().trim();
        String telepon = txtTelepon.getText().trim();
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        String konfirmasi = new String(txtKonfirmasi.getPassword());

        PengelolaAkun.Kesalahan k = PengelolaAkun.validasi(nama, email, telepon, username, password);
        if (k == null && !password.equals(konfirmasi)) {
            tampilkanPesan("Konfirmasi password tidak sama.", txtKonfirmasi);
            return;
        }

        try {
            if (k == null) {
                k = PengelolaAkun.register(nama, email, telepon, username, password);
            }
            if (k != null) {
                tampilkanPesan(k.getPesan(), kolom(k.getField()));
                return;
            }
            javax.swing.JOptionPane.showMessageDialog(this, "Akun berhasil dibuat. Silakan login.",
                    "Informasi", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            kembaliKeLogin();
        } catch (IOException e) {
            logger.log(java.util.logging.Level.WARNING, "Gagal menyimpan akun", e);
            tampilkanPesan("Gagal menyimpan akun ke " + PengelolaAkun.lokasiPenyimpanan(), null);
        }
    }//GEN-LAST:event_btnDaftarActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        // Membatalkan pengisian pendaftaran dan kembali ke halaman login.
        kembaliKeLogin();
    }//GEN-LAST:event_btnKembaliActionPerformed

    // Menerjemahkan nama field dari PengelolaAkun menjadi komponen input yang perlu diberi fokus.
    private javax.swing.JComponent kolom(String field) {
        switch (field) {
            case PengelolaAkun.F_NAMA: return txtNama;
            case PengelolaAkun.F_EMAIL: return txtEmail;
            case PengelolaAkun.F_TELEPON: return txtTelepon;
            case PengelolaAkun.F_USERNAME: return txtUsername;
            case PengelolaAkun.F_PASSWORD: return txtPassword;
            default: return null;
        }
    }

    // Menampilkan kesalahan pada label dan mengarahkan kursor ke isian yang salah.
    private void tampilkanPesan(String pesan, javax.swing.JComponent fokus) {
        lblPesan.setText(pesan);
        if (fokus != null) {
            fokus.requestFocus();
        }
    }

    // Membuka jendela login baru dan menutup jendela pendaftaran ini.
    private void kembaliKeLogin() {
        new LoginForm().setVisible(true);
        dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDaftar;
    private javax.swing.JButton btnKembali;
    private javax.swing.JCheckBox chkTampil;
    private javax.swing.JLabel lblAppJudul;
    private javax.swing.JLabel lblAppSub;
    private javax.swing.JLabel lblDaftar;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblKonfirmasi;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblPesan;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblTelepon;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPanel pnlKanan;
    private javax.swing.JPanel pnlKiri;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JPasswordField txtKonfirmasi;
    private javax.swing.JTextField txtNama;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtTelepon;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
