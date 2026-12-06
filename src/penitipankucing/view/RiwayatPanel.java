package penitipankucing.view;

import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import penitipankucing.model.Kucing;
import penitipankucing.model.Penitipan;
import penitipankucing.service.PengelolaKucing;

// Halaman baca dan cari penitipan selesai; tidak menyediakan tombol edit.
public class RiwayatPanel extends javax.swing.JPanel implements Halaman {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RiwayatPanel.class.getName());

    private static final DateTimeFormatter FORMAT_TANGGAL = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public RiwayatPanel() {
        initComponents();
        tblRiwayat.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        int[] lebar = {90, 115, 115, 105, 105, 170, 100};
        for (int i = 0; i < lebar.length; i++) {
            tblRiwayat.getColumnModel().getColumn(i).setPreferredWidth(lebar[i]);
        }
        // KODE SEARCH: mengetik atau menghapus teks langsung memperbarui hasil pencarian.
        txtCari.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { muatTabel(); }
            @Override public void removeUpdate(DocumentEvent e) { muatTabel(); }
            @Override public void changedUpdate(DocumentEvent e) { muatTabel(); }
        });
    }

    @Override
    public void muatUlang() {
        muatTabel();
    }

    @Override
    public javax.swing.JButton getTombolUtama() {
        return null;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblJudul = new javax.swing.JLabel();
        lblCari = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        spTabel = new javax.swing.JScrollPane();
        tblRiwayat = new javax.swing.JTable();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(920, 680));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 24));
        lblJudul.setForeground(new java.awt.Color(11, 42, 91));
        lblJudul.setText("Riwayat Penitipan");

        lblCari.setText("Cari (ID penitipan / nama kucing / pemilik)");

        tblRiwayat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Penitipan",
                "Nama Kucing",
                "Pemilik",
                "Tanggal Masuk",
                "Tanggal Keluar",
                "Jenis Perawatan",
                "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false,
                false,
                false,
                false,
                false,
                false,
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblRiwayat.setRowHeight(24);
        tblRiwayat.setFillsViewportHeight(true);
        spTabel.setViewportView(tblRiwayat);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(45, 45, 45)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblJudul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGap(45, 45, 45))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(30, 30, 30)
                    .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, 20)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(30, 30, 30))
        );

    }// </editor-fold>//GEN-END:initComponents

    // MENAMPILKAN HASIL: ambil data dari pengelola, lalu isi baris tabel.
    private void muatTabel() {
        try {
            PengelolaKucing service = PengelolaKucing.getInstance();
            DefaultTableModel model = (DefaultTableModel) tblRiwayat.getModel();
            model.setRowCount(0);
            for (Penitipan p : service.riwayat(txtCari.getText())) {
                Kucing kucing = service.kucingDariPenitipan(p);
                String namaKucing = p.getIdKucing();
                String namaPemilik = "-";
                if (kucing != null) {
                    namaKucing = kucing.getNama();
                    namaPemilik = kucing.getPemilik().getNama();
                }
                model.addRow(new Object[]{p.getIdPenitipan(),
                    namaKucing,
                    namaPemilik,
                    p.getTanggalMasuk().format(FORMAT_TANGGAL), p.getTanggalKeluar().format(FORMAT_TANGGAL),
                    p.getJenisPerawatan(), p.getStatus()});
            }
        } catch (IllegalStateException e) {
            logger.log(java.util.logging.Level.WARNING, "Gagal memuat riwayat penitipan", e);
            JOptionPane.showMessageDialog(this, e.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JScrollPane spTabel;
    private javax.swing.JTable tblRiwayat;
    private javax.swing.JTextField txtCari;
    // End of variables declaration//GEN-END:variables
}
