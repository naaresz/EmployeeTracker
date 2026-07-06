package com.rfid.employeetracker.service;

import DataAccessObject.GenericDAO;
import com.mongodb.client.model.Filters;
import com.rfid.employeetracker.gui.panel.KaryawanPanel;
import com.rfid.employeetracker.objects.Karyawan;
import com.rfid.employeetracker.util.EncryptionUtils;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import org.bson.conversions.Bson;

public class KaryawanService {

    private final GenericDAO<Karyawan> DAO;

    public KaryawanService() {
        this.DAO = new GenericDAO<>("karyawan", Karyawan.class);
    }

    /**
     * 1.CREATE: Fungsi untuk menyimpan data karyawan baru ke MongoDB [2], [3]
     *
     * @param karyawanBaru
     */
    public void tambahKaryawan(Karyawan karyawanBaru) {
        DAO.save(karyawanBaru); // Memanggil insertOne melalui GenericDAO [3]
    }

    public void tambahKaryawan(
            String uidRfid,
            String IdKaryawan,
            String namaLengkap,
            String email,
            String noHp,
            String jabatan,
            String alamat,
            String foto
    ) {

        Karyawan karyawanBaru = new Karyawan(
                uidRfid,
                IdKaryawan,
                namaLengkap,
                email,
                noHp,
                jabatan,
                alamat
        );

        //karyawanBaru.setFoto(foto);
        
        DAO.save(karyawanBaru);
    }

    // =========================
    // TAMPILKAN SEMUA
    // =========================
    public void tampilkanDaftarKaryawan() {
        List<Karyawan> daftar = DAO.findAll();
        System.out.println("=== DAFTAR KARYAWAN ===");
        for (Karyawan k : daftar) {
            System.out.println(k.toString());
        }
    }

    /**
     * 2.READ (All): Fungsi untuk mengambil semua data karyawan [5], [6]
     *
     * @param panelTarget
     * @param key
     */
    public void tampilKaryawan(JPanel panelTarget, String key) {
        //1. 
        // Menampilkan data berdasarkan request
        // key "null/kosong" = get all data
        // key "filled" = get specific data

        List<Karyawan> daftarKaryawan;
        if (key.isEmpty()) {
            //Mengambil data dari database menggunakan GenericDAO
            daftarKaryawan = DAO.findAll();
        } else {
            //Mengambil data dari database menggunakan GenericDAO
            //berdasarkan kata kunci yang diketik
            daftarKaryawan = cariKaryawan(key);
        }
        // 2. Membersihkan panel target utama sebelum memuat data baru
        panelTarget.removeAll();

        // Mengubah layout panel target menjadi BorderLayout
        panelTarget.setLayout(new BorderLayout());
        // Mengatur warna background utama
        panelTarget.setBackground(new Color(235, 227, 213));

        // Membuat panel grid khusus untuk menampung kotak/card (2 kolom agar info tidak terpotong)
        JPanel gridPanel = new JPanel(new GridLayout(0, 2, 12, 12));
        gridPanel.setOpaque(false); // Transparan agar warna biru panelTarget terlihat
        gridPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ); // Memberi jarak dari tepi layar

        try{
           for (Karyawan k : daftarKaryawan) {
                // Membuat panel 'Card' (box orange) untuk 1 karyawan
                // Layout 4 baris 1 kolom agar kolom berisi Nama,ID, Departemen, panel control 
                JPanel cardPanel = new JPanel(new BorderLayout(10, 10));
                cardPanel.setBackground(new Color(243, 238, 234));

                // Memberikan garis tepi tipis membulat (rounded) dan padding/jarak ke dalam
                cardPanel.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder((new Color(119, 107, 93)), 1, true),
                        BorderFactory.createEmptyBorder(20, 20, 20, 20)
                ));

                // Membuat Label Nama & Set warna teks jadi Hitam
                JPanel infoPanel = new JPanel();
                infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
                infoPanel.setBackground(new Color(243, 238, 234));
                infoPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 0)); // Padding between photo and text
                
                JLabel lblNama = new JLabel(I18nService.get("ui.label.name") + " " + k.getNamaLengkap());
                lblNama.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
                lblNama.setForeground(Color.BLACK);

                // Membuat Label ID Karyawan & Set warna teks jadi Hitam
                JLabel lblUid = new JLabel(I18nService.get("ui.emp.uid") + " RFID: " + k.getUidRfid());
                lblUid.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
                lblUid.setForeground(Color.BLACK);
                
                // Membuat Label ID Karyawan & Set warna teks jadi Hitam
                JLabel lblidKaryawan = new JLabel(I18nService.get("ui.emp.id") + ": " + EncryptionUtils.decrypt(k.getIdKaryawan())); 
                lblidKaryawan.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
                lblidKaryawan.setForeground(Color.BLACK);

                JLabel lblEmail = new JLabel(I18nService.get("ui.emp.email") + ": " + k.getEmail());
                lblEmail.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
                lblEmail.setForeground(Color.BLACK);

                JLabel lblJabatan = new JLabel(I18nService.get("ui.emp.pst") + ": " + I18nService.get(k.getJabatan()));
                lblJabatan.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
                lblJabatan.setForeground(Color.BLACK);
                
                infoPanel.add(lblNama);
                infoPanel.add(javax.swing.Box.createVerticalStrut(6));
                infoPanel.add(lblidKaryawan);
                infoPanel.add(javax.swing.Box.createVerticalStrut(4));
                infoPanel.add(lblEmail);
                infoPanel.add(javax.swing.Box.createVerticalStrut(4));
                infoPanel.add(lblJabatan);
                
                JPanel fotoPanel = new JPanel(new BorderLayout());
                fotoPanel.setBackground(new Color(243, 238, 234));
                
                JLabel lblFoto = new JLabel();
                lblFoto.setHorizontalAlignment(JLabel.CENTER);
                lblFoto.setPreferredSize(new Dimension(110, 110));
                lblFoto.setCursor(new Cursor(Cursor.HAND_CURSOR));
                lblFoto.setToolTipText(I18nService.get("ui.emp.photo_tooltip"));
                
                if (k.getFoto() != null && !k.getFoto().isEmpty()) {
                    try {
                        ImageIcon icon = new ImageIcon(
                          new ImageIcon(k.getFoto())
                               .getImage()
                               .getScaledInstance(100, 100, Image.SCALE_SMOOTH)
                        );
                        lblFoto.setIcon(icon);
                    } catch (Exception e) {
                        lblFoto.setText("No Image");
                    }
                } else {
                    lblFoto.setText("No Image");
                }

                // Listener klik pada foto untuk memilih file gambar
                lblFoto.addMouseListener(new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseClicked(java.awt.event.MouseEvent evt) {
                        javax.swing.JFileChooser fileChooser = new javax.swing.JFileChooser();
                        fileChooser.setDialogTitle("Select Employee Photo");
                        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Image Files (JPG, PNG)", "jpg", "jpeg", "png"));
                        int result = fileChooser.showOpenDialog(null);
                        if (result == javax.swing.JFileChooser.APPROVE_OPTION) {
                            java.io.File selectedFile = fileChooser.getSelectedFile();
                            k.setFoto(selectedFile.getAbsolutePath());
                            updateKaryawan(k);
                            KaryawanPanel.showData("");
                        }
                    }
                });
                
                fotoPanel.add(lblFoto, BorderLayout.CENTER);

                // Membuat panel kontrol 1 baris 2 kolom, berisi tombol edit dan hapus
                JPanel controlPanel = new JPanel(new GridLayout(1, 2, 10, 5));
                controlPanel.setBackground(new Color(243, 238, 234));
                controlPanel.setPreferredSize(new Dimension(0, 36));

                // ================= EDIT =================
                JButton tombolEdit = new JButton(I18nService.get("ui.btn.update"));
                tombolEdit.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
                tombolEdit.setBackground(Color.ORANGE);
                tombolEdit.setCursor(new Cursor(Cursor.HAND_CURSOR));
                tombolEdit.addActionListener((ActionEvent e) -> {
                    KaryawanPanel.KR = k;
                    KaryawanPanel.txtUid.setText(k.getUidRfid());
                    KaryawanPanel.txtKRID.setText(EncryptionUtils.decrypt(k.getIdKaryawan()));
                    KaryawanPanel.txtNama.setText(k.getNamaLengkap());
                    KaryawanPanel.txtEmail.setText(k.getEmail());
                    KaryawanPanel.txtNoHp.setText(k.getNoHp());
                    KaryawanPanel.txtJabatan.setSelectedItem(k.getJabatan());
                    KaryawanPanel.txtAlamat.setText(k.getAlamat());
                    KaryawanPanel.txtFoto.setText(k.getFoto() != null ? k.getFoto() : "");
                    KaryawanPanel.updateFotoPreview();
                    KaryawanPanel.btnSave.setEnabled(false);
                    KaryawanPanel.btnUpdate.setEnabled(true);

                });
                // ================= DELETE =================
                JButton tombolDelete = new JButton(I18nService.get("ui.btn.delete"));
                tombolDelete.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
                tombolDelete.setBackground(Color.RED);
                tombolDelete.setForeground(Color.WHITE);
                tombolDelete.setCursor(new Cursor(Cursor.HAND_CURSOR));
                tombolDelete.addActionListener((ActionEvent e) -> {
                    Object[] options = {I18nService.get("ui.confirm.yes"), I18nService.get("ui.confirm.cancel")};
                    int choice = JOptionPane.showOptionDialog(
                            null,
                            I18nService.get("ui.confirm.delete") + " "
                            + k.getNamaLengkap() + " ?",
                            I18nService.get("ui.confirm.title"),
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE, // Message type
                            null,
                            options,
                            options[0]
                    );

                    switch (choice){
                        case JOptionPane.YES_OPTION -> hapusKaryawan(k.getUidRfid());
                        case JOptionPane.NO_OPTION -> System.out.println("User memilih: Batal");
                        default -> {
                        }
                    }

                });

                controlPanel.add(tombolEdit);
                controlPanel.add(tombolDelete);

                // Memasukkan label ke dalam cardPanel
                cardPanel.add(fotoPanel, BorderLayout.WEST);    // KIRI
                cardPanel.add(infoPanel, BorderLayout.CENTER);   // KANAN
                cardPanel.add(controlPanel, BorderLayout.SOUTH);

                // Memasukkan cardPanel utuh ke dalam gridPanel
                gridPanel.add(cardPanel);
            }

           // Memasukkan gridPanel ke bagian ATAS (NORTH) dari panel target.
            panelTarget.add(gridPanel, BorderLayout.NORTH);

            // 4. Me-refresh panel agar perubahan muncul di GUI
            panelTarget.revalidate();
            panelTarget.repaint(); 
        } catch (Exception e) {
        }
        
    }

    /**
     * 3.READ (One): Mencari satu karyawan spesifik berdasarkan UID RFID [5],
     * [6] Sangat krusial untuk alur Tap Kartu pada Pertemuan 14 [8].
     *
     * @param key
     * @return
     */
    public List<Karyawan> cariKaryawan(String key) {
        List<Bson> filters = new ArrayList<>();
        // Get all fields from the Karyawan class
        for (Field field : Karyawan.class.getDeclaredFields()) {
            if (field.getName().equals("uidRfid")) {
                continue;
            }
            filters.add(
                    Filters.regex(field.getName(), key, "i")
            );
        }
        // Search and return Karyawan objects directly
        List<Karyawan> results = DAO.findMany(Filters.or(filters));
        return results;
    }
    
    public Karyawan findByUid(String hashedUid) {
        Bson filter = com.mongodb.client.model.Filters.eq("uidRfid", hashedUid);
        return DAO.findOne(filter);
    }

    /**
     * 4.UPDATE: Memperbarui data karyawan menggunakan filter Bson [5], [6]
     *
     * @param newK
     */
    public void updateKaryawan(Karyawan newK) {
        Bson filter = Filters.eq("_id", newK.getId());
        Karyawan k = DAO.findOne(filter);
        if (k != null) {
            DAO.update(filter, newK);
            KaryawanPanel.showData("");
            JOptionPane.showMessageDialog(null, "Data berhasil diperbarui!");
        }
    }

    /**
     * 5.DELETE: Menghapus data karyawan dari database [5], [6]
     *
     * @param idK
     */
    public void hapusKaryawan(String uidRfid) {
        Bson filter = Filters.eq("uidRfid", uidRfid);
        DAO.delete(filter);
        KaryawanPanel.showData("");
        JOptionPane.showMessageDialog(null, "Data karyawan berhasil dihapus.");
    }
}