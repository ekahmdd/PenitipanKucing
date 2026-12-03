package penitipankucing.view;

import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import penitipankucing.model.Kucing;
import penitipankucing.model.Pemilik;
import penitipankucing.service.PengelolaKucing;

// Form CRUD kucing; aturan dan penyimpanan dijalankan oleh PengelolaKucing.
public class KucingPanel extends javax.swing.JPanel implements Halaman {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(KucingPanel.class.getName());

    // Menyimpan ID baris yang dipilih untuk operasi Ubah/Hapus; null berarti mode tambah.
    private String idTerpilih = null;

    // Cegah pengisian tabel oleh program dianggap sebagai pilihan pengguna.
    private boolean sedangMengisiTabel = false;

    // Constructor membuat form dan memasang pendengar perubahan pilihan tabel serta teks pencarian.
    public KucingPanel() {
        initComponents();
        tblKucing.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblKucing.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && !sedangMengisiTabel) {
                pilihBaris();
            }
        });
        txtCari.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                muatTabel();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                muatTabel();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                muatTabel();
            }
        });
    }

    @Override
    // Menyegarkan tabel dan ID otomatis dari data service setiap kali halaman dibuka.
    public void muatUlang() {
        bersihkanPilihanBasi();
        muatTabel();
        tampilkanIdBerikutnya();
    }

    // Mengosongkan form jika data yang sebelumnya dipilih sudah tidak ada dalam service.
    private void bersihkanPilihanBasi() {
        if (idTerpilih == null) {
            return;
        }
        try {
            if (PengelolaKucing.getInstance().cariKucingById(idTerpilih) == null) {
                resetForm();
            }
        } catch (IllegalStateException e) {
            logger.log(java.util.logging.Level.WARNING, "Gagal memeriksa pilihan kucing", e);
        }
    }

    @Override
    // Menetapkan tombol Tambah sebagai aksi default ketika Enter ditekan.
    public javax.swing.JButton getTombolUtama() {
        return btnTambah;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblJudul = new javax.swing.JLabel();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        lblJenisKelamin = new javax.swing.JLabel();
        cmbJenisKelamin = new javax.swing.JComboBox<>();
        lblRas = new javax.swing.JLabel();
        txtRas = new javax.swing.JTextField();
        lblUmur = new javax.swing.JLabel();
        txtUmur = new javax.swing.JTextField();
        lblWarna = new javax.swing.JLabel();
        txtWarna = new javax.swing.JTextField();
        lblNamaPemilik = new javax.swing.JLabel();
        txtNamaPemilik = new javax.swing.JTextField();
        lblTelepon = new javax.swing.JLabel();
        txtTelepon = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        lblCari = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        spTabel = new javax.swing.JScrollPane();
        tblKucing = new javax.swing.JTable();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(920, 680));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 24));
        lblJudul.setForeground(new java.awt.Color(11, 42, 91));
        lblJudul.setText("Data Kucing");

        lblId.setText("ID Kucing (otomatis)");

        txtId.setEditable(false);

        lblNama.setText("Nama Kucing");

        lblJenisKelamin.setText("Jenis Kelamin");

        cmbJenisKelamin.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Jantan", "Betina" }));

        lblRas.setText("Ras");

        lblUmur.setText("Umur (tahun)");

        lblWarna.setText("Warna Bulu");

        lblNamaPemilik.setText("Nama Pemilik");

        lblTelepon.setText("Nomor Telepon");

        btnTambah.setBackground(new java.awt.Color(11, 42, 91));
        btnTambah.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnTambah.setForeground(new java.awt.Color(255, 255, 255));
        btnTambah.setText("Tambah");
        btnTambah.setFocusPainted(false);
        btnTambah.setBorderPainted(false);
        btnTambah.setOpaque(true);
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnUbah.setBackground(new java.awt.Color(11, 42, 91));
        btnUbah.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnUbah.setForeground(new java.awt.Color(255, 255, 255));
        btnUbah.setText("Ubah");
        btnUbah.setFocusPainted(false);
        btnUbah.setBorderPainted(false);
        btnUbah.setOpaque(true);
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setBackground(new java.awt.Color(192, 57, 43));
        btnHapus.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnHapus.setForeground(new java.awt.Color(255, 255, 255));
        btnHapus.setText("Hapus");
        btnHapus.setFocusPainted(false);
        btnHapus.setBorderPainted(false);
        btnHapus.setOpaque(true);
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnReset.setBackground(new java.awt.Color(255, 255, 255));
        btnReset.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnReset.setForeground(new java.awt.Color(11, 42, 91));
        btnReset.setText("Reset");
        btnReset.setFocusPainted(false);
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        lblCari.setText("Cari (ID / nama kucing / pemilik)");

        tblKucing.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID",
                "Nama",
                "Jenis Kelamin",
                "Ras",
                "Umur",
                "Warna",
                "Pemilik",
                "Telepon"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false,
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
        tblKucing.setRowHeight(24);
        tblKucing.setFillsViewportHeight(true);
        spTabel.setViewportView(tblKucing);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(45, 45, 45)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblJudul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblId, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblRas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtRas, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblNamaPemilik, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtNamaPemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(25, 25, 25)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblNama, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblUmur, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtUmur, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblTelepon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtTelepon, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(25, 25, 25)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblJenisKelamin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbJenisKelamin, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblWarna, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtWarna, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblJenisKelamin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbJenisKelamin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblRas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblUmur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblWarna, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtRas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtUmur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtWarna, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblNamaPemilik, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblTelepon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtNamaPemilik, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtTelepon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(20, 20, 20)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(20, 20, 20)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(30, 30, 30))
        );

    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        // Membaca form, meminta service menambah kucing, lalu mereset isian dan memperbarui tabel.
        if (idTerpilih != null) {
            peringatan("Anda sedang memilih data kucing " + idTerpilih
                    + ". Klik Reset terlebih dahulu untuk menambah data baru.", btnReset);
            return;
        }
        Kucing baru = bacaForm();
        if (baru == null) {
            return;
        }
        try {
            PengelolaKucing.getInstance().tambahKucing(baru);
            resetForm();
            muatTabel();
            info("Data kucing " + baru.getIdKucing() + " berhasil ditambahkan.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            peringatan(e.getMessage(), null);
        } catch (IOException e) {
            gagalSimpan(e);
        }
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        // Memastikan ada kucing terpilih sebelum menyimpan isian baru melalui service.
        if (idTerpilih == null) {
            peringatan("Pilih data kucing di tabel terlebih dahulu.", null);
            return;
        }
        Kucing data = bacaForm();
        if (data == null) {
            return;
        }
        try {
            PengelolaKucing.getInstance().ubahKucing(idTerpilih, data);
            resetForm();
            muatTabel();
            info("Data kucing berhasil diubah.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            peringatan(e.getMessage(), null);
        } catch (IOException e) {
            gagalSimpan(e);
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // Meminta konfirmasi sebelum menghapus kucing terpilih melalui service.
        if (idTerpilih == null) {
            peringatan("Pilih data kucing di tabel terlebih dahulu.", null);
            return;
        }
        PengelolaKucing service = PengelolaKucing.getInstance();
        Kucing kucing = service.cariKucingById(idTerpilih);
        if (kucing == null) {
            resetForm();
            muatTabel();
            return;
        }
        int riwayat = kucing.getDaftarPenitipan().length;
        String pertanyaan = riwayat == 0
                ? "Hapus data kucing " + kucing + "?"
                : "Kucing " + kucing + " memiliki " + riwayat + " riwayat penitipan yang ikut terhapus.\nLanjutkan?";
        int pilihan = JOptionPane.showConfirmDialog(this, pertanyaan, "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            service.hapusKucing(idTerpilih);
            resetForm();
            muatTabel();
            info("Data kucing berhasil dihapus.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            peringatan(e.getMessage(), null);
            muatTabel();
        } catch (IOException e) {
            gagalSimpan(e);
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        // Mengosongkan form dan pencarian agar pengguna dapat mulai memasukkan data baru.
        resetForm();
        txtCari.setText("");
        muatTabel();
    }//GEN-LAST:event_btnResetActionPerformed

    // Ambil hasil pencarian dari memori lalu tampilkan sebagai baris tabel.
    private void muatTabel() {
        sedangMengisiTabel = true;
        try {
            DefaultTableModel model = (DefaultTableModel) tblKucing.getModel();
            model.setRowCount(0);
            for (Kucing k : PengelolaKucing.getInstance().cariKucing(txtCari.getText())) {
                model.addRow(new Object[]{k.getIdKucing(), k.getNama(), k.getJenisKelamin(), k.getRas(), k.getUmur(),
                    k.getWarna(), k.getPemilik().getNama(), k.getPemilik().getNomorTelepon()});
            }
            if (idTerpilih != null) {
                for (int i = 0; i < model.getRowCount(); i++) {
                    if (idTerpilih.equalsIgnoreCase((String) model.getValueAt(i, 0))) {
                        tblKucing.setRowSelectionInterval(i, i);
                        break;
                    }
                }
            }
        } catch (IllegalStateException e) {
            logger.log(java.util.logging.Level.WARNING, "Gagal memuat data kucing", e);
            JOptionPane.showMessageDialog(this, e.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
        } finally {
            sedangMengisiTabel = false;
        }
    }

    // Simpan ID pilihan dan isi form agar data dapat diubah atau dihapus.
    private void pilihBaris() {
        int baris = tblKucing.getSelectedRow();
        if (baris < 0) {
            return;
        }
        Kucing kucing = PengelolaKucing.getInstance().cariKucingById((String) tblKucing.getValueAt(baris, 0));
        if (kucing == null) {
            return;
        }
        idTerpilih = kucing.getIdKucing();
        txtId.setText(kucing.getIdKucing());
        txtNama.setText(kucing.getNama());
        cmbJenisKelamin.setSelectedItem(kucing.getJenisKelamin());
        txtRas.setText(kucing.getRas());
        txtUmur.setText(String.valueOf(kucing.getUmur()));
        txtWarna.setText(kucing.getWarna());
        txtNamaPemilik.setText(kucing.getPemilik().getNama());
        txtTelepon.setText(kucing.getPemilik().getNomorTelepon());
    }

    // Menghapus pilihan dan isian form, lalu menyiapkan ID untuk data baru; tidak menghapus database.
    private void resetForm() {
        idTerpilih = null;
        tampilkanIdBerikutnya();
        txtNama.setText("");
        cmbJenisKelamin.setSelectedIndex(0);
        txtRas.setText("");
        txtUmur.setText("");
        txtWarna.setText("");
        txtNamaPemilik.setText("");
        txtTelepon.setText("");
        tblKucing.clearSelection();
        txtNama.requestFocus();
    }

    // Mengisi kolom ID otomatis hanya saat pengguna tidak sedang memilih data lama.
    private void tampilkanIdBerikutnya() {
        if (idTerpilih != null) {
            return;
        }
        try {
            txtId.setText(PengelolaKucing.getInstance().idKucingBerikutnya());
        } catch (IllegalStateException e) {
            logger.log(java.util.logging.Level.WARNING, "Gagal membuat ID kucing otomatis", e);
            txtId.setText("");
        }
    }

    // Validasi input sebelum membuat objek Pemilik dan Kucing.
    private Kucing bacaForm() {

        String id;
        try {
            id = idTerpilih != null ? idTerpilih : PengelolaKucing.getInstance().idKucingBerikutnya();
        } catch (IllegalStateException e) {
            peringatan(e.getMessage(), null);
            return null;
        }
        String nama = txtNama.getText().trim();
        String ras = txtRas.getText().trim();
        String umurTeks = txtUmur.getText().trim();
        String warna = txtWarna.getText().trim();
        String namaPemilik = txtNamaPemilik.getText().trim();
        String telepon = txtTelepon.getText().trim();

        if (nama.isEmpty()) {
            peringatan("Nama kucing wajib diisi.", txtNama);
            return null;
        }
        if (ras.isEmpty()) {
            peringatan("Ras wajib diisi.", txtRas);
            return null;
        }
        if (umurTeks.isEmpty()) {
            peringatan("Umur wajib diisi.", txtUmur);
            return null;
        }
        int umur;
        try {
            umur = Integer.parseInt(umurTeks);
        } catch (NumberFormatException e) {
            peringatan("Umur harus berupa angka bulat, misalnya 2.", txtUmur);
            return null;
        }
        if (umur < 0) {
            peringatan("Umur tidak boleh negatif.", txtUmur);
            return null;
        }
        if (warna.isEmpty()) {
            peringatan("Warna bulu wajib diisi.", txtWarna);
            return null;
        }
        if (namaPemilik.isEmpty()) {
            peringatan("Nama pemilik wajib diisi.", txtNamaPemilik);
            return null;
        }
        if (telepon.isEmpty()) {
            peringatan("Nomor telepon wajib diisi.", txtTelepon);
            return null;
        }
        if (!Pemilik.teleponValid(telepon)) {
            peringatan("Nomor telepon 10-15 digit (boleh diawali +).", txtTelepon);
            return null;
        }
        try {
            return new Kucing(id, nama, (String) cmbJenisKelamin.getSelectedItem(), ras, umur, warna,
                    new Pemilik(namaPemilik, telepon));
        } catch (IllegalArgumentException e) {
            peringatan(e.getMessage(), null);
            return null;
        }
    }

    // Menampilkan dialog pemberitahuan setelah operasi berhasil.
    private void info(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    // Menampilkan masalah input dan memindahkan fokus ke komponen yang perlu diperbaiki.
    private void peringatan(String pesan, javax.swing.JComponent fokus) {
        JOptionPane.showMessageDialog(this, pesan, "Perhatian", JOptionPane.WARNING_MESSAGE);
        if (fokus != null) {
            fokus.requestFocus();
        }
    }

    // Mencatat error, menampilkan kegagalan database, dan menyegarkan tabel dari kondisi service.
    private void gagalSimpan(IOException e) {
        logger.log(java.util.logging.Level.WARNING, "Gagal menyimpan data", e);
        JOptionPane.showMessageDialog(this, "Gagal menyimpan data.\n" + e.getMessage(), "Kesalahan",
                JOptionPane.ERROR_MESSAGE);
        muatTabel();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cmbJenisKelamin;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblJenisKelamin;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblNamaPemilik;
    private javax.swing.JLabel lblRas;
    private javax.swing.JLabel lblTelepon;
    private javax.swing.JLabel lblUmur;
    private javax.swing.JLabel lblWarna;
    private javax.swing.JScrollPane spTabel;
    private javax.swing.JTable tblKucing;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtNamaPemilik;
    private javax.swing.JTextField txtRas;
    private javax.swing.JTextField txtTelepon;
    private javax.swing.JTextField txtUmur;
    private javax.swing.JTextField txtWarna;
    // End of variables declaration//GEN-END:variables
}
