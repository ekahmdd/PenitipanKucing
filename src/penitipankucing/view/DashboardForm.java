package penitipankucing.view;

import penitipankucing.model.Akun;
import penitipankucing.service.PengelolaAkun;

// Satu jendela utama; CardLayout mengganti panel tanpa membuka jendela baru.
public class DashboardForm extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DashboardForm.class.getName());

    private static final String KARTU_BERANDA = "beranda";
    private static final String KARTU_KUCING = "kucing";
    private static final String KARTU_PENITIPAN = "penitipan";
    private static final String KARTU_RIWAYAT = "riwayat";
    private static final java.awt.Color WARNA_MENU_AKTIF = new java.awt.Color(30, 64, 124);

    private BerandaPanel beranda;
    private KucingPanel kucing;
    private PenitipanPanel penitipan;
    private RiwayatPanel riwayat;

    // Constructor membuat empat panel dan mendaftarkannya ke CardLayout sebelum menampilkan Beranda.
    public DashboardForm() {
        initComponents();
        setLocationRelativeTo(null);
        pnlKonten.setLayout(new java.awt.CardLayout());
        beranda = new BerandaPanel();
        kucing = new KucingPanel();
        penitipan = new PenitipanPanel();
        riwayat = new RiwayatPanel();
        pnlKonten.add(beranda, KARTU_BERANDA);
        pnlKonten.add(kucing, KARTU_KUCING);
        pnlKonten.add(penitipan, KARTU_PENITIPAN);
        pnlKonten.add(riwayat, KARTU_RIWAYAT);
        tampilkanAkun();
        tampilkan(KARTU_BERANDA, beranda, btnDashboard);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlSidebar = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        lblNamaAdmin = new javax.swing.JLabel();
        lblUserAdmin = new javax.swing.JLabel();
        btnDashboard = new javax.swing.JButton();
        btnKucing = new javax.swing.JButton();
        btnPenitipan = new javax.swing.JButton();
        btnRiwayat = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        pnlKonten = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistem Penitipan Kucing");
        setResizable(false);

        pnlSidebar.setBackground(new java.awt.Color(11, 42, 91));

        lblLogo.setFont(new java.awt.Font("Segoe UI", 1, 20));
        lblLogo.setForeground(new java.awt.Color(255, 255, 255));
        lblLogo.setText("Penitipan Kucing");

        lblNamaAdmin.setFont(new java.awt.Font("Segoe UI", 1, 14));
        lblNamaAdmin.setForeground(new java.awt.Color(255, 255, 255));
        lblNamaAdmin.setText("Admin");

        lblUserAdmin.setFont(new java.awt.Font("Segoe UI", 0, 12));
        lblUserAdmin.setForeground(new java.awt.Color(191, 208, 238));
        lblUserAdmin.setText("admin");

        btnDashboard.setBackground(new java.awt.Color(30, 64, 124));
        btnDashboard.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnDashboard.setForeground(new java.awt.Color(255, 255, 255));
        btnDashboard.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnDashboard.setText("Dashboard");
        btnDashboard.setBorderPainted(false);
        btnDashboard.setContentAreaFilled(true);
        btnDashboard.setFocusPainted(false);
        btnDashboard.setOpaque(true);
        btnDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboardActionPerformed(evt);
            }
        });

        btnKucing.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnKucing.setForeground(new java.awt.Color(255, 255, 255));
        btnKucing.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnKucing.setText("Data Kucing");
        btnKucing.setBorderPainted(false);
        btnKucing.setContentAreaFilled(false);
        btnKucing.setFocusPainted(false);
        btnKucing.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKucingActionPerformed(evt);
            }
        });

        btnPenitipan.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnPenitipan.setForeground(new java.awt.Color(255, 255, 255));
        btnPenitipan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPenitipan.setText("Penitipan");
        btnPenitipan.setBorderPainted(false);
        btnPenitipan.setContentAreaFilled(false);
        btnPenitipan.setFocusPainted(false);
        btnPenitipan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPenitipanActionPerformed(evt);
            }
        });

        btnRiwayat.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnRiwayat.setForeground(new java.awt.Color(255, 255, 255));
        btnRiwayat.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnRiwayat.setText("Riwayat");
        btnRiwayat.setBorderPainted(false);
        btnRiwayat.setContentAreaFilled(false);
        btnRiwayat.setFocusPainted(false);
        btnRiwayat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRiwayatActionPerformed(evt);
            }
        });

        btnLogout.setBackground(new java.awt.Color(255, 255, 255));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnLogout.setForeground(new java.awt.Color(11, 42, 91));
        btnLogout.setText("Logout");
        btnLogout.setBorderPainted(false);
        btnLogout.setFocusPainted(false);
        btnLogout.setOpaque(true);
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlSidebarLayout = new javax.swing.GroupLayout(pnlSidebar);
        pnlSidebar.setLayout(pnlSidebarLayout);
        pnlSidebarLayout.setHorizontalGroup(
            pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlSidebarLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblLogo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblNamaAdmin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblUserAdmin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnKucing, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnPenitipan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnRiwayat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGap(20, 20, 20))
        );
        pnlSidebarLayout.setVerticalGroup(
            pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlSidebarLayout.createSequentialGroup()
                    .addGap(30, 30, 30)
                    .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(25, 25, 25)
                    .addComponent(lblNamaAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(2, 2, 2)
                    .addComponent(lblUserAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(30, 30, 30)
                    .addComponent(btnDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(4, 4, 4)
                    .addComponent(btnKucing, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(4, 4, 4)
                    .addComponent(btnPenitipan, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(4, 4, 4)
                    .addComponent(btnRiwayat, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(25, 25, 25))
        );

        pnlKonten.setBackground(new java.awt.Color(255, 255, 255));
        pnlKonten.setPreferredSize(new java.awt.Dimension(920, 680));

        javax.swing.GroupLayout pnlKontenLayout = new javax.swing.GroupLayout(pnlKonten);
        pnlKonten.setLayout(pnlKontenLayout);
        pnlKontenLayout.setHorizontalGroup(
            pnlKontenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 920, Short.MAX_VALUE)
        );
        pnlKontenLayout.setVerticalGroup(
            pnlKontenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 680, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(pnlSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlKonten, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlSidebar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlKonten, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardActionPerformed
        // Menampilkan panel Beranda dan memperbarui angka ringkasannya.
        tampilkan(KARTU_BERANDA, beranda, btnDashboard);
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void btnKucingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKucingActionPerformed
        // Menampilkan panel pengelolaan kucing dan memperbarui isi tabelnya.
        tampilkan(KARTU_KUCING, kucing, btnKucing);
    }//GEN-LAST:event_btnKucingActionPerformed

    private void btnPenitipanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPenitipanActionPerformed
        // Menampilkan panel penitipan dengan pilihan kucing dan data terbaru.
        tampilkan(KARTU_PENITIPAN, penitipan, btnPenitipan);
    }//GEN-LAST:event_btnPenitipanActionPerformed

    private void btnRiwayatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRiwayatActionPerformed
        // Menampilkan panel riwayat yang menyaring penitipan berstatus Selesai.
        tampilkan(KARTU_RIWAYAT, riwayat, btnRiwayat);
    }//GEN-LAST:event_btnRiwayatActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        // Meminta konfirmasi sebelum mengosongkan sesi akun dan kembali ke login.
        int pilihan = javax.swing.JOptionPane.showConfirmDialog(this, "Keluar dari akun?", "Konfirmasi",
                javax.swing.JOptionPane.YES_NO_OPTION);
        if (pilihan == javax.swing.JOptionPane.YES_OPTION) {
            PengelolaAkun.logout();
            new LoginForm().setVisible(true);
            dispose();
        }
    }//GEN-LAST:event_btnLogoutActionPerformed

    // Mengisi label sidebar dengan nama lengkap dan username admin yang sedang login.
    private void tampilkanAkun() {
        Akun akun = PengelolaAkun.getAkunAktif();
        if (akun == null) {
            lblNamaAdmin.setText("Admin");
            lblUserAdmin.setText("(belum login)");
        } else {
            lblNamaAdmin.setText(akun.getNamaLengkap());
            lblUserAdmin.setText("@" + akun.getUsername());
        }
    }

    // Ganti panel, tandai menu, lalu segarkan data melalui kontrak Halaman.
    private void tampilkan(String kartu, Halaman halaman, javax.swing.JButton menu) {
        ((java.awt.CardLayout) pnlKonten.getLayout()).show(pnlKonten, kartu);
        tandaiMenu(menu);
        halaman.muatUlang();
        getRootPane().setDefaultButton(halaman.getTombolUtama());
    }

    // Memberi warna pada tombol menu terpilih agar pengguna tahu halaman yang sedang dibuka.
    private void tandaiMenu(javax.swing.JButton aktif) {
        for (javax.swing.JButton menu : new javax.swing.JButton[]{btnDashboard, btnKucing, btnPenitipan, btnRiwayat}) {
            boolean dipilih = menu == aktif;
            menu.setContentAreaFilled(dipilih);
            menu.setOpaque(dipilih);
            if (dipilih) {
                menu.setBackground(WARNA_MENU_AKTIF);
            }
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnKucing;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnPenitipan;
    private javax.swing.JButton btnRiwayat;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblNamaAdmin;
    private javax.swing.JLabel lblUserAdmin;
    private javax.swing.JPanel pnlKonten;
    private javax.swing.JPanel pnlSidebar;
    // End of variables declaration//GEN-END:variables
}
