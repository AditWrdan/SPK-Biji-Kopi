/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Components;

import Database.DbConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;

/**
 *
 * @author HP
 */
public class Penilaiankriteria extends javax.swing.JPanel {
    private Connection connection = DbConnection.GetConnection();
    private Map<String, String> Dbiji = new HashMap<String, String>();
    private Map<String, String> TPenilai = new HashMap<String, String>();

    /**
     * Creates new form CK
     */
    public Penilaiankriteria() {
        initComponents();
        this.showDataTables();
        txt_Search.getDocument().addDocumentListener(new DocumentListener() {
        public void insertUpdate(DocumentEvent e) { showDataTables(); }
        public void removeUpdate(DocumentEvent e) { showDataTables(); }
        public void changedUpdate(DocumentEvent e) { showDataTables(); }
        });
        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
        this.getDbiji();
        this.getTPenilai();
    }
    
    public void getTPenilai() {
        // Bersihkan ComboBox
        this.cbTPenilai.removeAllItems();
        this.cbTPenilai.addItem("Pilih Tim Penilai");
        this.TPenilai.clear(); // Bersihkan map sebelum menambah data baru

        String query = "SELECT id, name FROM evaluation";

        try (Statement st = this.connection.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                String id = rs.getString("id");  // Ambil ID sebagai String
                String name = rs.getString("name");

                // Tambahkan ke ComboBox dan Map
                this.cbTPenilai.addItem(name);
                this.TPenilai.put(id, name);
            }
            
//            System.out.println("Data CKaryawan: " + CKaryawan); // Debugging
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal mengambil data Tim Penilai: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private String getTPenilaiId(String name) {
        for (Map.Entry<String, String> entry : TPenilai.entrySet()) {
            if (entry.getValue().equals(name)) {
                return entry.getKey();
            }
        }
        return null;
    }

    
    
    //DATA BIJI KOPI

    public void getDbiji() {
        // Bersihkan ComboBox
        this.cbNamaBiji.removeAllItems();
        this.cbNamaBiji.addItem("Pilih Nama Biji Kopi");
        this.Dbiji.clear(); // Bersihkan map sebelum menambah data baru

        String query = "SELECT id, name FROM dbijikopi";

        try (Statement st = this.connection.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                String id = rs.getString("id");  // Ambil ID sebagai String
                String name = rs.getString("name");

                // Tambahkan ke ComboBox dan Map
                this.cbNamaBiji.addItem(name);
                this.Dbiji.put(id, name);
            }
            
//            System.out.println("Data CKaryawan: " + CKaryawan); // Debugging
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal mengambil data Biji Kopi: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    

    private String getDbijikopiId(String name) {
        for (Map.Entry<String, String> entry : Dbiji.entrySet()) {
            if (entry.getValue().equals(name)) {
                return entry.getKey();
            }
        }
        return null;
    }

    private void getDetailDbijikopi(String DbijikopiId) {
        if (DbijikopiId == null) {
            JOptionPane.showMessageDialog(null, "ID tidak ditemukan!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String query = "SELECT p.id, p.name, p.asal, e.name AS types " +
                       "FROM dbijikopi AS p " +
                       "JOIN types AS e ON e.id = p.types " +
                       "WHERE p.id = ?";

        try (PreparedStatement pst = this.connection.prepareStatement(query)) {
            pst.setString(1, DbijikopiId); // Gunakan setString

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    String id = rs.getString("id");
                    String types = rs.getString("types");

                    this.txtId.setText(id);
                    this.txtjenis.setText(types);
                    
                    
//                    System.out.println("Detail Karyawan - ID: " + id + ", Education: " + education + ", Major: " + major);
                } else {
                    JOptionPane.showMessageDialog(null, "Biji Kopi tidak ditemukan!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal mengambil data Biji Kopi: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
     public void showDataTables() {
    try {
        Statement st = this.connection.createStatement();

        // Ambil keyword dari field pencarian
        String keyword = txt_Search.getText().trim();

        // Query dengan filter jika ada input pencarian
        String q = "SELECT id, name, TimPenilai, Deffect, KualitasAir, Warna, Bau FROM kriteria";
        if (!keyword.isEmpty()) {
            q += " WHERE name LIKE '%" + keyword + "%'";
        }

        ResultSet rs = st.executeQuery(q);

        DefaultTableModel tableModel = (DefaultTableModel) TPenilaianKriteria.getModel();
        TableColumnModel columnModel = TPenilaianKriteria.getColumnModel();

        // Set kolom jika belum diinisialisasi
        if (tableModel.getColumnCount() < 7) {
            tableModel.setColumnIdentifiers(new String[]{"ID", "Name", "Tim Penilai", "Deffect", "KualitasAir", "Warna", "Bau"});
        }

        tableModel.setRowCount(0); // clear data

        
        while (rs.next()) {
            String id = rs.getString("id");
            String name = rs.getString("name");
            String TPenilai = rs.getString("TimPenilai");
            String Deffect = rs.getString("Deffect");
            String KualitasAir = rs.getString("KualitasAir");
            String Warna = rs.getString("Warna");
            String Bau = rs.getString("Bau");

            Object[] tableData = {id, name, TPenilai, Deffect, KualitasAir, Warna, Bau};
            tableModel.addRow(tableData);
        }

        // Set preferensi lebar kolom jika kolom cukup
        if (columnModel.getColumnCount() > 7) {
            columnModel.getColumn(3).setPreferredWidth(300);
        }

        // Rata tengah header
        DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) TPenilaianKriteria.getTableHeader().getDefaultRenderer();
        headerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setHeaderRenderer(headerRenderer);
        }

        // Rata tengah isi tabel
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setCellRenderer(centerRenderer);
        }

        // Sembunyikan kolom ID
        if (columnModel.getColumnCount() > 0) {
            TableColumn idColumn = columnModel.getColumn(0);
            idColumn.setMinWidth(0);
            idColumn.setMaxWidth(0);
            idColumn.setPreferredWidth(0);
        }

        rs.close();
        st.close();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    
    public void clearInputField() {
        txtId.setText("");
        txtjenis.setText("");
        txtDeffect.setText("");
        txtKualitasAir.setText("");
        txtWarna.setText("");
        txtBau.setText("");

    }
    
    public void clearDataTables() {
        DefaultTableModel tableModel = (DefaultTableModel) TPenilaianKriteria.getModel();
        tableModel.setRowCount(0);
    }
    
//    public int getPositionId(String name) {
//        for (Map.Entry<Integer, String> entry : positions.entrySet()) {
//            if (entry.getValue().equals(name)) {
//                return entry.getKey(); 
//            }
//        }
//        
//        return 0;
//    }
    
    void bersih(){
        txt_Search.setText("Pencarian");
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtjenis = new javax.swing.JTextField();
        btnSave = new rojerusan.RSMaterialButtonRectangle();
        btnEdit = new rojerusan.RSMaterialButtonRectangle();
        btnReset = new rojerusan.RSMaterialButtonRectangle();
        btnDelete = new rojerusan.RSMaterialButtonRectangle();
        jLabel6 = new javax.swing.JLabel();
        cbNamaBiji = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        txt_Search = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        cbTPenilai = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txtDeffect = new javax.swing.JTextField();
        txtKualitasAir = new javax.swing.JTextField();
        txtWarna = new javax.swing.JTextField();
        txtBau = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        TPenilaianKriteria = new javax.swing.JTable();

        jTable1.setBackground(new java.awt.Color(51, 102, 255));
        jTable1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jTable1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Nama Calon", "Tim Penilai", "Hasil Tes", "Hasil Wawancara", "Kemampuan Bidang", "Kepemimpinan"
            }
        ));
        jTable1.setGridColor(new java.awt.Color(255, 255, 255));
        jTable1.setName(""); // NOI18N
        jScrollPane1.setViewportView(jTable1);

        setLayout(new java.awt.CardLayout());

        jPanel1.setBackground(new java.awt.Color(215, 215, 215));
        jPanel1.setPreferredSize(new java.awt.Dimension(900, 640));

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/foto/goals.png"))); // NOI18N
        jLabel2.setText(" - PENILAIAN KRITERIA");

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 51, 51));
        jLabel3.setText("Nama Biji Kopi");

        txtjenis.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        txtjenis.setForeground(new java.awt.Color(51, 51, 51));
        txtjenis.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtjenis.setText("  ");
        txtjenis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtjenisActionPerformed(evt);
            }
        });

        btnSave.setText("SAVE");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnEdit.setText("EDIT");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        btnDelete.setBackground(new java.awt.Color(204, 0, 0));
        btnDelete.setText("DELETE");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(51, 51, 51));
        jLabel6.setText("Jenis");

        cbNamaBiji.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        cbNamaBiji.setForeground(new java.awt.Color(51, 51, 51));
        cbNamaBiji.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbNamaBijiItemStateChanged(evt);
            }
        });
        cbNamaBiji.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbNamaBijiActionPerformed(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/foto/search.png"))); // NOI18N

        txt_Search.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txt_Search.setForeground(new java.awt.Color(102, 102, 102));
        txt_Search.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txt_Search.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txt_Search.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txt_SearchFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_SearchFocusLost(evt);
            }
        });
        txt_Search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_SearchActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_Search, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
            .addComponent(txt_Search, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        jLabel9.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(51, 51, 51));
        jLabel9.setText("Tim Penilaian");

        cbTPenilai.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        cbTPenilai.setForeground(new java.awt.Color(51, 51, 51));
        cbTPenilai.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbTPenilaiItemStateChanged(evt);
            }
        });
        cbTPenilai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbTPenilaiActionPerformed(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 2));

        jLabel4.setBackground(new java.awt.Color(102, 102, 102));
        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 51, 51));
        jLabel4.setText("Deffect");

        jLabel5.setBackground(new java.awt.Color(51, 51, 51));
        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 51, 51));
        jLabel5.setText("Kualitas Air");

        jLabel10.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(51, 51, 51));
        jLabel10.setText("Nilai Warna");

        jLabel11.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(51, 51, 51));
        jLabel11.setText("Nilai Bau");

        txtDeffect.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        txtDeffect.setForeground(new java.awt.Color(102, 102, 102));
        txtDeffect.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtDeffect.setText("0-100");
        txtDeffect.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtDeffectFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtDeffectFocusLost(evt);
            }
        });
        txtDeffect.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDeffectActionPerformed(evt);
            }
        });

        txtKualitasAir.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        txtKualitasAir.setForeground(new java.awt.Color(102, 102, 102));
        txtKualitasAir.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtKualitasAir.setText("0-100");
        txtKualitasAir.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtKualitasAirFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtKualitasAirFocusLost(evt);
            }
        });
        txtKualitasAir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtKualitasAirActionPerformed(evt);
            }
        });

        txtWarna.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        txtWarna.setForeground(new java.awt.Color(102, 102, 102));
        txtWarna.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtWarna.setText("0-100");
        txtWarna.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtWarnaFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtWarnaFocusLost(evt);
            }
        });
        txtWarna.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtWarnaActionPerformed(evt);
            }
        });

        txtBau.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        txtBau.setForeground(new java.awt.Color(102, 102, 102));
        txtBau.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtBau.setText("0-100");
        txtBau.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtBauFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtBauFocusLost(evt);
            }
        });
        txtBau.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBauActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 74, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtBau, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                            .addComponent(txtDeffect, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(42, 42, 42))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtKualitasAir, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtWarna, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addContainerGap()))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtDeffect, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtKualitasAir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(11, 11, 11)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtWarna, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txtBau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel12.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(51, 51, 51));
        jLabel12.setText("ID");

        txtId.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        txtId.setForeground(new java.awt.Color(51, 51, 51));
        txtId.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtId.setText("  ");
        txtId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdActionPerformed(evt);
            }
        });

        jPanel4.setBackground(new java.awt.Color(204, 204, 204));
        jPanel4.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jPanel4.setForeground(new java.awt.Color(51, 51, 51));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("Keterangan!");

        jLabel13.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(102, 102, 102));
        jLabel13.setText("> 100 (Sangat Baik)");

        jLabel14.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(102, 102, 102));
        jLabel14.setText("> 75 (Baik)");

        jLabel15.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(102, 102, 102));
        jLabel15.setText("> 50 ( Cukup Baik)");

        jLabel16.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(102, 102, 102));
        jLabel16.setText("> 30 (Cukup)");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel13)
                    .addComponent(jLabel14))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel15)
                    .addComponent(jLabel16))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel13)
                    .addComponent(jLabel15))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(jLabel16))
                .addContainerGap())
        );

        TPenilaianKriteria.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        TPenilaianKriteria.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        TPenilaianKriteria.setForeground(new java.awt.Color(102, 102, 102));
        TPenilaianKriteria.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nama", "Tim Penilai", "Deffect", "Kualitas Air", "Nilai Warna", "Nilai Bau"
            }
        ));
        TPenilaianKriteria.setAutoscrolls(false);
        TPenilaianKriteria.setGridColor(new java.awt.Color(255, 255, 255));
        TPenilaianKriteria.setName(""); // NOI18N
        TPenilaianKriteria.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TPenilaianKriteriaMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(TPenilaianKriteria);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(146, 146, 146)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtjenis, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbNamaBiji, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbTPenilai, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel2)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel12)
                            .addComponent(jLabel6)
                            .addComponent(jLabel3)
                            .addComponent(jLabel9))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 48, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(74, 74, 74))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(158, 158, 158)
                .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel2)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbNamaBiji, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtjenis, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cbTPenilai, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel9))
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 73, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        add(jPanel1, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void txtjenisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtjenisActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtjenisActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
String id = txtId.getText();
String jenis = txtjenis.getText();
String Deffect = txtDeffect.getText();
String KualitasAir = txtKualitasAir.getText();
String Warna = txtWarna.getText();
String Bau = txtBau.getText();
String NBiji = (String) cbNamaBiji.getSelectedItem();
String TPenilai = (String) cbTPenilai.getSelectedItem(); // Gunakan Nama, bukan ID

// Validasi input agar tidak ada yang kosong
if ( id.isEmpty() || NBiji.isEmpty() || jenis.isEmpty() ||
    TPenilai.isEmpty() || Deffect.isEmpty() || KualitasAir.isEmpty() || Warna.isEmpty() || Bau.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Mohon isi semua field", "Error", JOptionPane.ERROR_MESSAGE);
    return;
}

String NBijiId = this.getDbijikopiId(NBiji); 



// Query untuk memasukkan data ke dalam tabel 'kriteria' dengan nama tim penilai
String query = "INSERT INTO kriteria ( id,name, jenis, Deffect, KualitasAir, Warna, Bau, TimPenilai) VALUES (?, ?, ?, ?, ?, ?, ?, ?);";

try (PreparedStatement statement = connection.prepareStatement(query)) {
    statement.setString(1, id); 
    statement.setString(2, NBiji);    
    statement.setString(3, jenis);
    statement.setString(4, Deffect);
    statement.setString(5, KualitasAir);
    statement.setString(6, Warna);
    statement.setString(7, Bau);
    statement.setString(8, TPenilai);  

    int rowsAffected = statement.executeUpdate();

    if (rowsAffected > 0) {
        JOptionPane.showMessageDialog(this, "Berhasil menyimpan data!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
        this.clearInputField();
        this.clearDataTables();
        this.showDataTables();
    } else {
        JOptionPane.showMessageDialog(this, "Gagal menyimpan data.", "Error", JOptionPane.ERROR_MESSAGE);
    }
} catch (SQLException e) {
    JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
}


    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        String id = txtId.getText();
        String jenis = txtjenis.getText();
        String Deffect = txtDeffect.getText();
        String KualitasAir = txtKualitasAir.getText();
        String Warna = txtWarna.getText();
        String Bau = txtBau.getText();
        String NBiji = cbNamaBiji.getSelectedItem().toString();
        String TPenilai = cbTPenilai.getSelectedItem().toString();

        if (NBiji.isEmpty() || id.isEmpty() || jenis.isEmpty() || TPenilai.isEmpty() || Deffect.isEmpty() || KualitasAir.isEmpty() || Warna.isEmpty() || Bau.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mohon isi semua field", "Error", JOptionPane.ERROR_MESSAGE, null);
            return;
        }



        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin mengubah?", "Konfirmasi Ubah", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String sql = "UPDATE kriteria \n" +
                         "SET name = ?, jenis = ?, TimPenilai = ?, Deffect = ?, \n" +
                         "KualitasAir = ?, Warna = ?, Bau = ? \n" +
                         "WHERE id = ?";
            

            try {
                PreparedStatement preparedStatement = connection.prepareStatement(sql);

                preparedStatement.setString(1, NBiji);
                preparedStatement.setString(2, jenis);
                preparedStatement.setString(3, TPenilai);
                preparedStatement.setString(4, Deffect);
                preparedStatement.setString(5, KualitasAir);
                preparedStatement.setString(6, Warna);
                preparedStatement.setString(7, Bau);
                preparedStatement.setString(8, id);

                preparedStatement.executeUpdate();

                preparedStatement.close();
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                JOptionPane.showMessageDialog(this, "Berhasil ubah!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
                this.clearDataTables();
                this.showDataTables();
                this.clearInputField();
                btnEdit.setEnabled(false);
                btnDelete.setEnabled(false);
                btnSave.setEnabled(true);
            }
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
     cbTPenilai.setSelectedIndex(0);
     cbNamaBiji.setSelectedIndex(0);
     this.clearInputField();
     txtId.setEditable(true);
     TPenilaianKriteria.clearSelection();
     btnSave.setEnabled(true);
     btnEdit.setEnabled(false);
     btnDelete.setEnabled(false);
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
    int selectedRow = TPenilaianKriteria.getSelectedRow();

    // Cek apakah ada baris yang dipilih
    if (selectedRow == -1) {
    JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!", "Error", JOptionPane.ERROR_MESSAGE);
    return;
    }

    // Ambil ID dari tabel (pastikan indeks kolom ID benar)
    Object idObj = TPenilaianKriteria.getValueAt(selectedRow, 0); // Sesuaikan indeks jika perlu
    if (idObj == null) {
    JOptionPane.showMessageDialog(this, "ID tidak valid!", "Error", JOptionPane.ERROR_MESSAGE);
    return;
    }

    String CKid = idObj.toString(); // Konversi ke string untuk memastikan tidak null
//    System.out.println("ID yang dihapus: " + CKid); // Debugging

// Konfirmasi penghapusan
int confirm = JOptionPane.showConfirmDialog(this, "Hapus Data Kriteria " + CKid + "?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
if (confirm == JOptionPane.YES_OPTION) {   
    String sql = "DELETE FROM kriteria WHERE id = ?";

    try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
        // Jika ID bertipe Integer di database, gunakan setInt
        try {
            int idInt = Integer.parseInt(CKid);
            preparedStatement.setInt(1, idInt);
        } catch (NumberFormatException e) {
            preparedStatement.setString(1, CKid);
        }

        int rowsAffected = preparedStatement.executeUpdate();
//        System.out.println("Rows affected: " + rowsAffected); // Debugging

        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(this, "Berhasil menghapus data!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
            
            // Reset UI
            btnSave.setEnabled(true);
            btnEdit.setEnabled(false);
            btnReset.setEnabled(true);
            btnDelete.setEnabled(false);
            
            this.clearInputField();
            this.clearDataTables();
            this.showDataTables();

            // Pastikan kolom ID bisa diinput lagi
            txtId.setEnabled(true);
            txtId.setEditable(true);
            txtId.requestFocus();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menghapus data. Data mungkin tidak ditemukan.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace(); // Debugging untuk melihat error di console
    }
}

    }//GEN-LAST:event_btnDeleteActionPerformed

    private void cbNamaBijiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbNamaBijiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbNamaBijiActionPerformed

    private void txt_SearchFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_SearchFocusGained
    
    }//GEN-LAST:event_txt_SearchFocusGained

    private void txt_SearchFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_SearchFocusLost
    
    }//GEN-LAST:event_txt_SearchFocusLost

    private void txt_SearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_SearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_SearchActionPerformed

    private void cbTPenilaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbTPenilaiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbTPenilaiActionPerformed

    private void txtDeffectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDeffectActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDeffectActionPerformed

    private void txtKualitasAirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKualitasAirActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtKualitasAirActionPerformed

    private void txtWarnaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtWarnaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtWarnaActionPerformed

    private void txtBauActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBauActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBauActionPerformed

    private void txtDeffectFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtDeffectFocusGained
    String Deffect= txtDeffect.getText();
        if (Deffect.equals("0-100")){
            txtDeffect.setText("");
        }
    }//GEN-LAST:event_txtDeffectFocusGained

    private void txtDeffectFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtDeffectFocusLost
    String Deffect= txtDeffect.getText();
        if (Deffect.equals("") || Deffect.equals("0-100")){
            txtDeffect.setText("0-100");
        }
    }//GEN-LAST:event_txtDeffectFocusLost

    private void txtKualitasAirFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtKualitasAirFocusGained
     String KualitasAir= txtKualitasAir.getText();
        if (KualitasAir.equals("0-100")){
            txtKualitasAir.setText("");
        }
    }//GEN-LAST:event_txtKualitasAirFocusGained

    private void txtKualitasAirFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtKualitasAirFocusLost
    String KualitasAir= txtKualitasAir.getText();
        if (KualitasAir.equals("") || KualitasAir.equals("0-100")){
            txtKualitasAir.setText("0-100");
        }
    }//GEN-LAST:event_txtKualitasAirFocusLost

    private void txtWarnaFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtWarnaFocusGained
    String Warna= txtWarna.getText();
        if (Warna.equals("0-100")){
            txtWarna.setText("");
        }
    }//GEN-LAST:event_txtWarnaFocusGained

    private void txtWarnaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtWarnaFocusLost
    String Warna= txtWarna.getText();
        if (Warna.equals("") || Warna.equals("0-100")){
            txtWarna.setText("0-100");
        }
    }//GEN-LAST:event_txtWarnaFocusLost

    private void txtBauFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBauFocusGained
    String Bau= txtBau.getText();
        if (Bau.equals("0-100")){
            txtBau.setText("");
        }
    }//GEN-LAST:event_txtBauFocusGained

    private void txtBauFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBauFocusLost
    String Bau= txtBau.getText();
        if (Bau.equals("") || Bau.equals("0-100")){
            txtBau.setText("0-100");
        }
    }//GEN-LAST:event_txtBauFocusLost

    private void txtIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdActionPerformed

    private void cbNamaBijiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbNamaBijiItemStateChanged
       if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
            String selectedName = this.cbNamaBiji.getSelectedItem().toString();
            
            if (!selectedName.equals("Pilih Nama Biji Kopi")) {
                String DbijikopiId = this.getDbijikopiId(selectedName);
                if (DbijikopiId != null) {
                    this.getDetailDbijikopi(DbijikopiId);
                } else {
                    JOptionPane.showMessageDialog(null, "ID tidak ditemukan untuk Data Biji ini.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }//GEN-LAST:event_cbNamaBijiItemStateChanged

    private void TPenilaianKriteriaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TPenilaianKriteriaMouseClicked
        txtId.setEditable(false);
        btnSave.setEnabled(false);
        btnEdit.setEnabled(true);
        btnDelete.setEnabled(true);
        btnReset.setEnabled(true);

        txtId.setText(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 2).toString());
        txtjenis.setText(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 4).toString());
        txtDeffect.setText(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 3).toString());
        txtKualitasAir.setText(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 4).toString());
        txtWarna.setText(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 5).toString());
        txtBau.setText(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 6).toString());
        cbNamaBiji.setSelectedItem(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 1).toString()); 
        cbTPenilai.setSelectedItem(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 2).toString());  
    }//GEN-LAST:event_TPenilaianKriteriaMouseClicked

    private void cbTPenilaiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbTPenilaiItemStateChanged
//    if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
//            String selectedName = this.cbTPenilai.getSelectedItem().toString();
//            
//            if (!selectedName.equals("Pilih Tim Penilai")) {
//                String TPenilaiId = this.getTPenilaiId(selectedName);
//                if (TPenilaiId != null) {
//                    this.getDetailCkaryawan(TPenilaiId);
//                } else {
//                    JOptionPane.showMessageDialog(null, "ID tidak ditemukan untuk Tim Penilai ini.", "Error", JOptionPane.ERROR_MESSAGE);
//                }
//            }
//        }
    }//GEN-LAST:event_cbTPenilaiItemStateChanged


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TPenilaianKriteria;
    private rojerusan.RSMaterialButtonRectangle btnDelete;
    private rojerusan.RSMaterialButtonRectangle btnEdit;
    private rojerusan.RSMaterialButtonRectangle btnReset;
    private rojerusan.RSMaterialButtonRectangle btnSave;
    private javax.swing.JComboBox<String> cbNamaBiji;
    private javax.swing.JComboBox<String> cbTPenilai;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txtBau;
    private javax.swing.JTextField txtDeffect;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtKualitasAir;
    private javax.swing.JTextField txtWarna;
    private javax.swing.JTextField txt_Search;
    private javax.swing.JTextField txtjenis;
    // End of variables declaration//GEN-END:variables
}
