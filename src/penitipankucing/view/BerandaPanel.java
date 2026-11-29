package penitipankucing.view;

import penitipankucing.model.Akun;
import penitipankucing.service.PengelolaAkun;
import penitipankucing.service.PengelolaKucing;

// Menampilkan sapaan admin dan ringkasan jumlah kucing serta penitipan.
public class BerandaPanel extends javax.swing.JPanel implements Halaman {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(BerandaPanel.class.getName());

    // Constructor membuat label dan kartu ringkasan dari rancangan GUI Builder.
    public BerandaPanel() {
        initComponents();
    }

    @Override
    // Mengambil profil akun serta jumlah data dari service, lalu memperbarui label Beranda.
    public void muatUlang() {
        Akun akun = PengelolaAkun.getAkunAktif();
        lblSapaan.setText(akun == null ? "Selamat datang." : "Selamat datang, " + akun.getNamaLengkap() + ".");
        try {
            PengelolaKucing service = PengelolaKucing.getInstance();
            lblJumlahKucing.setText(String.valueOf(service.getTotalKucing()));
            lblJumlahAktif.setText(String.valueOf(service.getJumlahPenitipanAktif()));
            lblJumlahSelesai.setText(String.valueOf(service.getJumlahPenitipanSelesai()));
        } catch (IllegalStateException e) {
            logger.log(java.util.logging.Level.WARNING, "Gagal memuat ringkasan", e);
            javax.swing.JOptionPane.showMessageDialog(this, e.getMessage(), "Kesalahan",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    // Mengembalikan null karena Beranda tidak mempunyai tombol aksi untuk Enter.
    public javax.swing.JButton getTombolUtama() {
        return null;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblJudul = new javax.swing.JLabel();
        lblSapaan = new javax.swing.JLabel();
        pnlKartuKucing = new javax.swing.JPanel();
        lblJumlahKucing = new javax.swing.JLabel();
        lblKetKucing = new javax.swing.JLabel();
        pnlKartuAktif = new javax.swing.JPanel();
        lblJumlahAktif = new javax.swing.JLabel();
        lblKetAktif = new javax.swing.JLabel();
        pnlKartuSelesai = new javax.swing.JPanel();
        lblJumlahSelesai = new javax.swing.JLabel();
        lblKetSelesai = new javax.swing.JLabel();
        lblPetunjuk = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(920, 680));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 24));
        lblJudul.setForeground(new java.awt.Color(11, 42, 91));
        lblJudul.setText("Dashboard");

        lblSapaan.setFont(new java.awt.Font("Segoe UI", 0, 13));
        lblSapaan.setForeground(new java.awt.Color(102, 102, 102));
        lblSapaan.setText("Selamat datang");

        pnlKartuKucing.setBackground(new java.awt.Color(234, 240, 250));

        lblJumlahKucing.setFont(new java.awt.Font("Segoe UI", 1, 40));
        lblJumlahKucing.setForeground(new java.awt.Color(11, 42, 91));
        lblJumlahKucing.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblJumlahKucing.setText("0");

        lblKetKucing.setFont(new java.awt.Font("Segoe UI", 0, 13));
        lblKetKucing.setForeground(new java.awt.Color(102, 102, 102));
        lblKetKucing.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblKetKucing.setText("Total Kucing");

        javax.swing.GroupLayout pnlKartuKucingLayout = new javax.swing.GroupLayout(pnlKartuKucing);
        pnlKartuKucing.setLayout(pnlKartuKucingLayout);
        pnlKartuKucingLayout.setHorizontalGroup(
            pnlKartuKucingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlKartuKucingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblJumlahKucing, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblKetKucing, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlKartuKucingLayout.setVerticalGroup(
            pnlKartuKucingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlKartuKucingLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(lblJumlahKucing, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(lblKetKucing, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE))
        );

        pnlKartuAktif.setBackground(new java.awt.Color(234, 240, 250));

        lblJumlahAktif.setFont(new java.awt.Font("Segoe UI", 1, 40));
        lblJumlahAktif.setForeground(new java.awt.Color(11, 42, 91));
        lblJumlahAktif.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblJumlahAktif.setText("0");

        lblKetAktif.setFont(new java.awt.Font("Segoe UI", 0, 13));
        lblKetAktif.setForeground(new java.awt.Color(102, 102, 102));
        lblKetAktif.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblKetAktif.setText("Sedang Dititipkan");

        javax.swing.GroupLayout pnlKartuAktifLayout = new javax.swing.GroupLayout(pnlKartuAktif);
        pnlKartuAktif.setLayout(pnlKartuAktifLayout);
        pnlKartuAktifLayout.setHorizontalGroup(
            pnlKartuAktifLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlKartuAktifLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblJumlahAktif, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblKetAktif, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlKartuAktifLayout.setVerticalGroup(
            pnlKartuAktifLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlKartuAktifLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(lblJumlahAktif, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(lblKetAktif, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE))
        );

        pnlKartuSelesai.setBackground(new java.awt.Color(234, 240, 250));

        lblJumlahSelesai.setFont(new java.awt.Font("Segoe UI", 1, 40));
        lblJumlahSelesai.setForeground(new java.awt.Color(11, 42, 91));
        lblJumlahSelesai.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblJumlahSelesai.setText("0");

        lblKetSelesai.setFont(new java.awt.Font("Segoe UI", 0, 13));
        lblKetSelesai.setForeground(new java.awt.Color(102, 102, 102));
        lblKetSelesai.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblKetSelesai.setText("Penitipan Selesai");

        javax.swing.GroupLayout pnlKartuSelesaiLayout = new javax.swing.GroupLayout(pnlKartuSelesai);
        pnlKartuSelesai.setLayout(pnlKartuSelesaiLayout);
        pnlKartuSelesaiLayout.setHorizontalGroup(
            pnlKartuSelesaiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlKartuSelesaiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblJumlahSelesai, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblKetSelesai, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlKartuSelesaiLayout.setVerticalGroup(
            pnlKartuSelesaiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlKartuSelesaiLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(lblJumlahSelesai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(lblKetSelesai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE))
        );

        lblPetunjuk.setFont(new java.awt.Font("Segoe UI", 0, 13));
        lblPetunjuk.setForeground(new java.awt.Color(102, 102, 102));
        lblPetunjuk.setText("Gunakan menu di sebelah kiri untuk mengelola data kucing, penitipan, dan riwayat.");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(45, 45, 45)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblJudul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblSapaan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(pnlKartuKucing, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(25, 25, 25)
                            .addComponent(pnlKartuAktif, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(25, 25, 25)
                            .addComponent(pnlKartuSelesai, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(lblPetunjuk, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGap(45, 45, 45))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(40, 40, 40)
                    .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(4, 4, 4)
                    .addComponent(lblSapaan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(30, 30, 30)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(pnlKartuKucing, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(pnlKartuAktif, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(pnlKartuSelesai, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(30, 30, 30)
                    .addComponent(lblPetunjuk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE))
        );

    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblJumlahAktif;
    private javax.swing.JLabel lblJumlahKucing;
    private javax.swing.JLabel lblJumlahSelesai;
    private javax.swing.JLabel lblKetAktif;
    private javax.swing.JLabel lblKetKucing;
    private javax.swing.JLabel lblKetSelesai;
    private javax.swing.JLabel lblPetunjuk;
    private javax.swing.JLabel lblSapaan;
    private javax.swing.JPanel pnlKartuAktif;
    private javax.swing.JPanel pnlKartuKucing;
    private javax.swing.JPanel pnlKartuSelesai;
    // End of variables declaration//GEN-END:variables
}
