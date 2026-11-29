package penitipankucing.view;

import java.io.IOException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import penitipankucing.model.Kucing;
import penitipankucing.model.Penitipan;
import penitipankucing.service.PengelolaKucing;

// Kelola penitipan kucing terdaftar, termasuk pencarian dan perubahan status.
public class PenitipanPanel extends javax.swing.JPanel implements Halaman {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PenitipanPanel.class.getName());

    private static final String POLA_TANGGAL = "dd-MM-yyyy";
    private static final DateTimeFormatter FORMAT_TANGGAL = DateTimeFormatter.ofPattern(POLA_TANGGAL);

    // Menyimpan ID penitipan terpilih untuk Ubah, Hapus, atau Selesai; null berarti mode tambah.
    private String idTerpilih = null;

    // Mencegah perubahan seleksi akibat pengisian tabel dianggap sebagai klik pengguna.
    private boolean sedangMengisiTabel = false;

    // Constructor menyiapkan form, input tanggal, lebar tabel, pencarian, dan filter status.
    public PenitipanPanel() {
        initComponents();
        siapkanTanggal(spnMasuk);
        siapkanTanggal(spnKeluar);
        isiTanggalBawaan();
        tblPenitipan.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        int[] lebar = {80, 135, 105, 95, 95, 170, 120};
        for (int i = 0; i < lebar.length; i++) {
            tblPenitipan.getColumnModel().getColumn(i).setPreferredWidth(lebar[i]);
        }
        tblPenitipan.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && !sedangMengisiTabel) {
                pilihBaris();
            }
        });
        txtCari.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { muatTabel(); }
            @Override public void removeUpdate(DocumentEvent e) { muatTabel(); }
            @Override public void changedUpdate(DocumentEvent e) { muatTabel(); }
        });
        cmbFilterStatus.addActionListener(e -> muatTabel());
    }

    @Override
    // Memperbarui pilihan kucing, tabel, dan ID dari service ketika halaman ditampilkan.
    public void muatUlang() {
        muatDaftarKucing();
        bersihkanPilihanBasi();
        muatTabel();
        tampilkanIdBerikutnya();
    }

    // Mereset form bila penitipan yang sebelumnya dipilih sudah tidak ditemukan.
    private void bersihkanPilihanBasi() {
        if (idTerpilih == null) {
            return;
        }
        try {
            if (PengelolaKucing.getInstance().cariPenitipanById(idTerpilih) == null) {
                resetForm();
            }
        } catch (IllegalStateException e) {
            logger.log(java.util.logging.Level.WARNING, "Gagal memeriksa pilihan penitipan", e);
        }
    }

    @Override
    // Menetapkan Tambah sebagai tombol default untuk Enter pada halaman penitipan.
    public javax.swing.JButton getTombolUtama() {
        return btnTambah;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblJudul = new javax.swing.JLabel();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblKucing = new javax.swing.JLabel();
        cmbKucing = new javax.swing.JComboBox<>();
        lblJenis = new javax.swing.JLabel();
        cmbJenis = new javax.swing.JComboBox<>();
        lblMasuk = new javax.swing.JLabel();
        spnMasuk = new javax.swing.JSpinner();
        lblKeluar = new javax.swing.JLabel();
        spnKeluar = new javax.swing.JSpinner();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        lblCatatan = new javax.swing.JLabel();
        btnTambah = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnSelesai = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        lblCari = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        lblFilter = new javax.swing.JLabel();
        cmbFilterStatus = new javax.swing.JComboBox<>();
        spCatatan = new javax.swing.JScrollPane();
        txtCatatan = new javax.swing.JTextArea();
        spTabel = new javax.swing.JScrollPane();
        tblPenitipan = new javax.swing.JTable();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(920, 680));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 24));
        lblJudul.setForeground(new java.awt.Color(11, 42, 91));
        lblJudul.setText("Penitipan");

        lblId.setText("ID Penitipan (otomatis)");

        txtId.setEditable(false);

        lblKucing.setText("Kucing");

        lblJenis.setText("Jenis Perawatan");

        cmbJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Penitipan biasa", "Grooming", "Pemberian makan", "Perawatan kebersihan" }));

        lblMasuk.setText("Tanggal Masuk (dd-MM-yyyy)");

        lblKeluar.setText("Tanggal Keluar (dd-MM-yyyy)");

        lblStatus.setText("Status");

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sedang Dititipkan", "Selesai" }));

        lblCatatan.setText("Catatan");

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

        btnSelesai.setBackground(new java.awt.Color(30, 132, 73));
        btnSelesai.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnSelesai.setForeground(new java.awt.Color(255, 255, 255));
        btnSelesai.setText("Tandai Selesai");
        btnSelesai.setFocusPainted(false);
        btnSelesai.setBorderPainted(false);
        btnSelesai.setOpaque(true);
        btnSelesai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSelesaiActionPerformed(evt);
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

        lblCari.setText("Cari (ID / kucing / pemilik)");

        lblFilter.setText("Status");

        cmbFilterStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Semua", "Sedang Dititipkan", "Selesai" }));

        txtCatatan.setColumns(20);
        txtCatatan.setRows(3);
        txtCatatan.setLineWrap(true);
        txtCatatan.setWrapStyleWord(true);
        spCatatan.setViewportView(txtCatatan);

        tblPenitipan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Penitipan",
                "Kucing",
                "Pemilik",
                "Tgl Masuk",
                "Tgl Keluar",
                "Perawatan",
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
        tblPenitipan.setRowHeight(24);
        tblPenitipan.setFillsViewportHeight(true);
        spTabel.setViewportView(tblPenitipan);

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
                                .addComponent(lblMasuk, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(spnMasuk, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(25, 25, 25)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblKucing, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbKucing, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblKeluar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(spnKeluar, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(25, 25, 25)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblJenis, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbJenis, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addComponent(lblCatatan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(spCatatan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(btnSelesai, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10)
                            .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(25, 25, 25)
                            .addComponent(lblFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(cmbFilterStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                        .addComponent(lblKucing, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblJenis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbKucing, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbJenis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblMasuk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblKeluar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(spnMasuk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(spnKeluar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addComponent(lblCatatan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(spCatatan, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnSelesai, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbFilterStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(30, 30, 30))
        );

    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        // Membaca form, meminta service menambah penitipan, lalu mereset isian dan memperbarui tabel.
        if (idTerpilih != null) {
            peringatan("Anda sedang memilih data penitipan " + idTerpilih
                    + ". Klik Reset terlebih dahulu untuk menambah data baru.", btnReset);
            return;
        }
        Penitipan baru = bacaForm();
        if (baru == null) {
            return;
        }
        try {
            PengelolaKucing.getInstance().tambahPenitipan(baru);
            resetForm();
            muatTabel();
            info("Data penitipan " + baru.getIdPenitipan() + " berhasil ditambahkan.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            peringatan(e.getMessage(), fokusDariPesan(e.getMessage()));
        } catch (IOException e) {
            gagalSimpan(e);
        }
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        // Memastikan ada penitipan terpilih sebelum menyimpan isian baru melalui service.
        if (idTerpilih == null) {
            peringatan("Pilih data penitipan di tabel terlebih dahulu.", null);
            return;
        }
        PengelolaKucing service = PengelolaKucing.getInstance();
        Penitipan lama = service.cariPenitipanById(idTerpilih);
        if (lama == null) {
            resetForm();
            muatTabel();
            return;
        }
        Penitipan data = bacaForm();
        if (data == null) {
            return;
        }
        boolean awalnyaAktif = lama.isAktif();
        if (!awalnyaAktif && data.isAktif()) {
            peringatan("Penitipan yang sudah selesai tidak dapat diaktifkan kembali.", cmbStatus);
            return;
        }
        try {
            service.ubahPenitipan(idTerpilih, data.getIdPenitipan(), data.getTanggalMasuk(), data.getTanggalKeluar(),
                    data.getJenisPerawatan(), data.getCatatan(), data.getStatus());
            resetForm();
            muatTabel();
            info("Data penitipan berhasil diubah.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            peringatan(e.getMessage(), fokusDariPesan(e.getMessage()));
            muatTabel();
        } catch (IOException e) {
            gagalSimpan(e);
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // Meminta konfirmasi sebelum menghapus penitipan terpilih melalui service.
        if (idTerpilih == null) {
            peringatan("Pilih data penitipan di tabel terlebih dahulu.", null);
            return;
        }
        int pilihan = JOptionPane.showConfirmDialog(this, "Hapus data penitipan " + idTerpilih + "?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            PengelolaKucing.getInstance().hapusPenitipan(idTerpilih);
            resetForm();
            muatTabel();
            info("Data penitipan berhasil dihapus.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            peringatan(e.getMessage(), null);
            muatTabel();
        } catch (IOException e) {
            gagalSimpan(e);
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnSelesaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelesaiActionPerformed
        // Meminta konfirmasi dan menyimpan status Selesai agar penitipan tampil dalam riwayat.
        if (idTerpilih == null) {
            peringatan("Pilih data penitipan di tabel terlebih dahulu.", null);
            return;
        }
        int pilihan = JOptionPane.showConfirmDialog(this, "Tandai penitipan " + idTerpilih + " sebagai selesai?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            PengelolaKucing.getInstance().selesaikanPenitipan(idTerpilih);
            resetForm();
            muatTabel();
            info("Penitipan ditandai selesai dan masuk ke riwayat.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            peringatan(e.getMessage(), null);
            muatTabel();
        } catch (IOException e) {
            gagalSimpan(e);
        }
    }//GEN-LAST:event_btnSelesaiActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        // Mengosongkan form dan pencarian agar pengguna dapat mulai memasukkan data baru.
        resetForm();
        txtCari.setText("");
        cmbFilterStatus.setSelectedIndex(0);
        muatTabel();
    }//GEN-LAST:event_btnResetActionPerformed

    // Mengubah spinner menjadi pemilih tanggal dengan format hari-bulan-tahun.
    private void siapkanTanggal(JSpinner spinner) {
        spinner.setModel(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
        JSpinner.DateEditor editor = new JSpinner.DateEditor(spinner, POLA_TANGGAL);
        // Tolak tanggal seperti 31 Februari agar tidak bergeser otomatis.
        editor.getFormat().setLenient(false);
        spinner.setEditor(editor);
    }

    // Mengisi tanggal masuk hari ini dan rencana tanggal keluar besok untuk penitipan baru.
    private void isiTanggalBawaan() {
        LocalDate hariIni = LocalDate.now();
        setTanggal(spnMasuk, hariIni);
        setTanggal(spnKeluar, hariIni.plusDays(1));
    }

    // Mengubah LocalDate menjadi Date yang dipahami spinner dan memperbarui teks tampilannya.
    private static void setTanggal(JSpinner spinner, LocalDate tanggal) {
        spinner.setValue(Date.from(tanggal.atStartOfDay(ZoneId.systemDefault()).toInstant()));

        ((JSpinner.DefaultEditor) spinner.getEditor()).getTextField().setValue(spinner.getValue());
    }

    // Menerapkan teks tanggal yang diketik, lalu mengubah nilai spinner menjadi LocalDate.
    private LocalDate bacaTanggal(JSpinner spinner, String namaField) {
        try {
            spinner.commitEdit();
        } catch (ParseException e) {
            peringatan(namaField + " harus berformat dd-MM-yyyy, misalnya 25-12-2026.", spinner);
            return null;
        }
        return ((Date) spinner.getValue()).toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    // Isi pilihan kucing dari data terbaru yang ada di memori.
    private void muatDaftarKucing() {
        try {
            Kucing dipilih = (Kucing) cmbKucing.getSelectedItem();
            cmbKucing.setModel(new DefaultComboBoxModel<>(PengelolaKucing.getInstance().semuaKucing()));
            if (dipilih != null) {
                pilihKucing(dipilih.getIdKucing());
            }
        } catch (IllegalStateException e) {
            logger.log(java.util.logging.Level.WARNING, "Gagal memuat daftar kucing", e);
            JOptionPane.showMessageDialog(this, e.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Mencocokkan ID penitipan dengan pilihan kucing agar ComboBox menunjuk objek yang benar.
    private void pilihKucing(String idKucing) {
        for (int i = 0; i < cmbKucing.getItemCount(); i++) {
            if (cmbKucing.getItemAt(i).getIdKucing().equalsIgnoreCase(idKucing)) {
                cmbKucing.setSelectedIndex(i);
                return;
            }
        }
    }

    // Mengisi tabel dari hasil pencarian dan filter status, kemudian mempertahankan pilihan yang masih ada.
    private void muatTabel() {
        sedangMengisiTabel = true;
        try {
            PengelolaKucing service = PengelolaKucing.getInstance();
            DefaultTableModel model = (DefaultTableModel) tblPenitipan.getModel();
            model.setRowCount(0);
            for (Penitipan p : service.cariPenitipan(txtCari.getText(), (String) cmbFilterStatus.getSelectedItem())) {
                Kucing kucing = service.kucingDariPenitipan(p);
                model.addRow(new Object[]{p.getIdPenitipan(),
                    kucing == null ? p.getIdKucing() : kucing.toString(),
                    kucing == null ? "-" : kucing.getPemilik().getNama(),
                    p.getTanggalMasuk().format(FORMAT_TANGGAL), p.getTanggalKeluar().format(FORMAT_TANGGAL),
                    p.getJenisPerawatan(), p.getStatus()});
            }
            if (idTerpilih != null) {
                for (int i = 0; i < model.getRowCount(); i++) {
                    if (idTerpilih.equalsIgnoreCase((String) model.getValueAt(i, 0))) {
                        tblPenitipan.setRowSelectionInterval(i, i);
                        break;
                    }
                }
            }
        } catch (IllegalStateException e) {
            logger.log(java.util.logging.Level.WARNING, "Gagal memuat data penitipan", e);
            JOptionPane.showMessageDialog(this, e.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
        } finally {
            sedangMengisiTabel = false;
        }
    }

    // Memindahkan isi penitipan terpilih ke form dan mengunci pilihan kucing agar relasinya tidak berganti.
    private void pilihBaris() {
        int baris = tblPenitipan.getSelectedRow();
        if (baris < 0) {
            return;
        }
        Penitipan p = PengelolaKucing.getInstance().cariPenitipanById((String) tblPenitipan.getValueAt(baris, 0));
        if (p == null) {
            return;
        }
        idTerpilih = p.getIdPenitipan();
        txtId.setText(p.getIdPenitipan());
        pilihKucing(p.getIdKucing());
        cmbKucing.setEnabled(false);
        cmbJenis.setSelectedItem(p.getJenisPerawatan());
        setTanggal(spnMasuk, p.getTanggalMasuk());
        setTanggal(spnKeluar, p.getTanggalKeluar());
        cmbStatus.setSelectedItem(p.getStatus());
        txtCatatan.setText(p.getCatatan());
    }

    // Mengosongkan pilihan, mengembalikan tanggal bawaan, dan menyiapkan form untuk penitipan baru.
    private void resetForm() {
        idTerpilih = null;
        tampilkanIdBerikutnya();
        cmbKucing.setEnabled(true);
        cmbJenis.setSelectedIndex(0);
        isiTanggalBawaan();
        cmbStatus.setSelectedIndex(0);
        txtCatatan.setText("");
        tblPenitipan.clearSelection();
        cmbKucing.requestFocus();
    }

    // Menampilkan ID P berikutnya hanya ketika tidak sedang mengedit data terpilih.
    private void tampilkanIdBerikutnya() {
        if (idTerpilih != null) {
            return;
        }
        try {
            txtId.setText(PengelolaKucing.getInstance().idPenitipanBerikutnya());
        } catch (IllegalStateException e) {
            logger.log(java.util.logging.Level.WARNING, "Gagal membuat ID penitipan otomatis", e);
            txtId.setText("");
        }
    }

    // Periksa pilihan kucing dan tanggal sebelum membuat objek penitipan.
    private Penitipan bacaForm() {

        String id;
        try {
            id = idTerpilih != null ? idTerpilih : PengelolaKucing.getInstance().idPenitipanBerikutnya();
        } catch (IllegalStateException e) {
            peringatan(e.getMessage(), null);
            return null;
        }
        Kucing kucing = (Kucing) cmbKucing.getSelectedItem();
        if (kucing == null) {
            peringatan("Belum ada data kucing. Tambahkan kucing di menu Data Kucing terlebih dahulu.", null);
            return null;
        }
        LocalDate masuk = bacaTanggal(spnMasuk, "Tanggal masuk");
        if (masuk == null) { return null; }
        LocalDate keluar = bacaTanggal(spnKeluar, "Tanggal keluar");
        if (keluar == null) { return null; }
        if (keluar.isBefore(masuk)) {
            peringatan("Tanggal keluar tidak boleh lebih awal daripada tanggal masuk.", spnKeluar);
            return null;
        }
        try {
            return new Penitipan(id, kucing.getIdKucing(), masuk, keluar, (String) cmbJenis.getSelectedItem(),
                    txtCatatan.getText(), (String) cmbStatus.getSelectedItem());
        } catch (IllegalArgumentException e) {
            peringatan(e.getMessage(), null);
            return null;
        }
    }

    // Memilih input yang perlu diberi fokus berdasarkan jenis kesalahan dari service.
    private javax.swing.JComponent fokusDariPesan(String pesan) {
        if (pesan == null) {
            return null;
        }
        if (pesan.startsWith("ID penitipan")) {
            return txtId;
        }
        if (pesan.toLowerCase().contains("kucing")) {
            return cmbKucing;
        }
        if (pesan.startsWith("Tanggal")) {
            return spnKeluar;
        }
        return null;
    }

    // Menampilkan dialog yang menjelaskan operasi telah berhasil.
    private void info(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    // Menampilkan masalah input dan mengarahkan kursor ke komponen terkait.
    private void peringatan(String pesan, javax.swing.JComponent fokus) {
        JOptionPane.showMessageDialog(this, pesan, "Perhatian", JOptionPane.WARNING_MESSAGE);
        if (fokus != null) {
            fokus.requestFocus();
        }
    }

    // Menampilkan kesalahan database dan memperbarui pilihan kucing serta tabel dari kondisi service.
    private void gagalSimpan(IOException e) {
        logger.log(java.util.logging.Level.WARNING, "Gagal menyimpan data", e);
        JOptionPane.showMessageDialog(this, "Gagal menyimpan data.\n" + e.getMessage(), "Kesalahan",
                JOptionPane.ERROR_MESSAGE);
        muatDaftarKucing();
        muatTabel();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSelesai;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cmbFilterStatus;
    private javax.swing.JComboBox<String> cmbJenis;
    private javax.swing.JComboBox<penitipankucing.model.Kucing> cmbKucing;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblCatatan;
    private javax.swing.JLabel lblFilter;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblJenis;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKeluar;
    private javax.swing.JLabel lblKucing;
    private javax.swing.JLabel lblMasuk;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JScrollPane spCatatan;
    private javax.swing.JScrollPane spTabel;
    private javax.swing.JSpinner spnKeluar;
    private javax.swing.JSpinner spnMasuk;
    private javax.swing.JTable tblPenitipan;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextArea txtCatatan;
    private javax.swing.JTextField txtId;
    // End of variables declaration//GEN-END:variables
}
