package Components;
import Database.DbConnection;
import java.awt.Cursor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.swing.BorderFactory;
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
public class DBijiKopi extends javax.swing.JPanel {
    private Connection connection = DbConnection.GetConnection();
    private Map<Integer, String> bijikopis = new HashMap<>();
    
   
    public DBijiKopi() {
        initComponents();
        this.showDataTables();
        this.showbijikopis();
        txt_Search.getDocument().addDocumentListener(new DocumentListener() {
        public void insertUpdate(DocumentEvent e) { showDataTables(); }
        public void removeUpdate(DocumentEvent e) { showDataTables(); }
        public void changedUpdate(DocumentEvent e) { showDataTables(); }
        });
        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
        btnReset.setEnabled(false);       
//    }
    }

    public void showbijikopis() {
        String query = "SELECT id, name FROM types";
        
        try {
            Statement stmt = this.connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            bijikopis.clear();

            while (rs.next()) {
                int id = rs.getInt("id");
                String position = rs.getString("name");
                bijikopis.put(id, position);
                cbtypes.addItem(position);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void showDataTables() {
    try {
        String keyword = txt_Search.getText().trim(); // Ambil teks pencarian dari txt_Search
        Statement st = this.connection.createStatement();
        
        String q = "SELECT e.id, e.name, e.asal, p.name as types_name " +
                   "FROM dbijikopi as e " +
                   "JOIN types as p ON p.id = e.types " +
                   "WHERE e.id LIKE '%" + keyword + "%' " +
                   "OR e.name LIKE '%" + keyword + "%' " +
                   "OR e.asal LIKE '%" + keyword + "%' " +
                   "OR p.name LIKE '%" + keyword + "%'";

        ResultSet rs = st.executeQuery(q);

        DefaultTableModel tableModel = (DefaultTableModel) CKtable.getModel();
        tableModel.setRowCount(0);
        TableColumnModel columnModel = CKtable.getColumnModel();
        columnModel.getColumn(4).setPreferredWidth(100);

        int nomor = 0;
        while (rs.next()) {
            nomor++;
            String id = rs.getString("id");
            String name = rs.getString("name");
            String asal = rs.getString("asal");
            String jenis = rs.getString("types_name");

            Object[] tableData = {nomor, id, name, asal, jenis};
            tableModel.addRow(tableData);
        }

        // Center the header
        DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) CKtable.getTableHeader().getDefaultRenderer();
        headerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setHeaderRenderer(headerRenderer);
        }

        // Center the cell content
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setCellRenderer(centerRenderer);
        }

        rs.close();
        st.close();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
 
    public void clearInputField() {
        txtid.setText("");
        txtname.setText("");
        txtasal.setText("");
        
    }
    
    public void clearDataTables() {
        DefaultTableModel tableModel = (DefaultTableModel) CKtable.getModel();
        tableModel.setRowCount(0);
    }
    
    public int getPositionId(String name) {
        for (Map.Entry<Integer, String> entry : bijikopis.entrySet()) {
            if (entry.getValue().equals(name)) {
                return entry.getKey(); 
            }
        }
        
        return 0;
    }
    
    void bersih(){
        txt_Search.setText("Pencarian");
    }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtid = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtname = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        CKtable = new javax.swing.JTable();
        btnSave = new rojerusan.RSMaterialButtonRectangle();
        btnEdit = new rojerusan.RSMaterialButtonRectangle();
        btnReset = new rojerusan.RSMaterialButtonRectangle();
        btnDelete = new rojerusan.RSMaterialButtonRectangle();
        jLabel7 = new javax.swing.JLabel();
        txtasal = new javax.swing.JTextField();
        cbtypes = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        txt_Search = new javax.swing.JTextField();

        setLayout(new java.awt.CardLayout());

        jPanel1.setBackground(new java.awt.Color(215, 215, 215));
        jPanel1.setPreferredSize(new java.awt.Dimension(900, 640));

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/foto/coffee-beans.png"))); // NOI18N
        jLabel2.setText("  - DATA BIJI KOPI");

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 51, 51));
        jLabel1.setText("ID");

        txtid.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        txtid.setForeground(new java.awt.Color(51, 51, 51));
        txtid.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtidActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 51, 51));
        jLabel3.setText("Nama");

        txtname.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        txtname.setForeground(new java.awt.Color(51, 51, 51));
        txtname.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnameActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 51, 51));
        jLabel4.setText("Jenis");

        CKtable.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        CKtable.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        CKtable.setForeground(new java.awt.Color(102, 102, 102));
        CKtable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "No", "ID", "Nama", "Asal", "Jenis"
            }
        ));
        CKtable.setGridColor(new java.awt.Color(255, 255, 255));
        CKtable.setName(""); // NOI18N
        CKtable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                CKtableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(CKtable);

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

        jLabel7.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 51, 51));
        jLabel7.setText("Asal");

        txtasal.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        txtasal.setForeground(new java.awt.Color(51, 51, 51));
        txtasal.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtasal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtasalActionPerformed(evt);
            }
        });

        cbtypes.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        cbtypes.setForeground(new java.awt.Color(51, 51, 51));
        cbtypes.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbtypesItemStateChanged(evt);
            }
        });
        cbtypes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbtypesActionPerformed(evt);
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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel7))
                                .addGap(66, 66, 66)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGap(8, 8, 8)
                                                .addComponent(txtid, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addComponent(txtname, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtasal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(71, 71, 71)
                                        .addComponent(jLabel4)
                                        .addGap(30, 30, 30)
                                        .addComponent(cbtypes, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(0, 149, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel2)
                .addGap(37, 37, 37)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtid, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtname, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel4)
                        .addComponent(cbtypes, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtasal, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(41, 41, 41)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 237, Short.MAX_VALUE))
        );

        add(jPanel1, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void txtidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtidActionPerformed

    private void txtnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnameActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        String id = txtid.getText();
        String nama = txtname.getText();
        String jenis = cbtypes.getSelectedItem().toString();
        String asal = txtasal.getText();
        

        if (id.isEmpty() || nama.isEmpty() || asal.isEmpty() || jenis.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mohon isi semua field", "Error", JOptionPane.ERROR_MESSAGE, null);
            return;
        }

        int pendidikanId = this.getPositionId(jenis);

        String query = "INSERT INTO DbijiKopi (id, name, asal, types) VALUES (?, ?, ?, ?);";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, id);
            statement.setString(2, nama);
            statement.setString(3, asal);
            statement.setInt(4, pendidikanId);

            int rowsAffected = statement.executeUpdate(); // Menggunakan executeUpdate()

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Berhasil simpan!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
                btnReset.setEnabled(false);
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
        String id = txtid.getText();
        String nama = txtname.getText();
        String jenis = cbtypes.getSelectedItem().toString();
        String asal = txtasal.getText();

        if (id.isEmpty() || nama.isEmpty() || asal.isEmpty() || jenis.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mohon isi semua field", "Error", JOptionPane.ERROR_MESSAGE, null);
            return;
        }

        int pendidikanId = this.getPositionId(jenis);

        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin mengubah?", "Konfirmasi Ubah", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String sql = "UPDATE DbijiKopi SET name = ?, asal = ?, types = ? WHERE id = ?";
            

            try {
                PreparedStatement preparedStatement = connection.prepareStatement(sql);

                preparedStatement.setString(1, nama);
                preparedStatement.setString(2, asal);
                preparedStatement.setInt(3, pendidikanId);
                preparedStatement.setString(4, id);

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
                btnReset.setEnabled(false);
                btnSave.setEnabled(true);
            }
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        this.clearInputField();
        txtid.setEditable(true);
        CKtable.clearSelection();
        btnSave.setEnabled(true);
        btnEdit.setEnabled(false);
        btnReset.setEnabled(false);
        btnDelete.setEnabled(false);
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
       int selectedRow = CKtable.getSelectedRow();
    
    // Cek apakah ada baris yang dipilih
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Ambil ID dari tabel (pastikan kolom ID benar)
    String CKid = CKtable.getValueAt(selectedRow, 1).toString(); // Ganti 1 jika ID ada di kolom lain
    String name = txtname.getText();

    int confirm = JOptionPane.showConfirmDialog(this, "Hapus Data Biji Kopi " + name + "?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {   
        String sql = "DELETE FROM DbijiKopi WHERE id = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, CKid); // Gunakan setInt jika id adalah integer
            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Berhasil hapus!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
                
                // Reset UI
                btnSave.setEnabled(true);
                btnEdit.setEnabled(false);
                btnReset.setEnabled(true);
                btnDelete.setEnabled(false);
                
                this.clearInputField();
                this.clearDataTables();
                this.showDataTables();

                // Pastikan kolom ID bisa diinput lagi
                txtid.setEnabled(true);
                txtid.setEditable(true);
                txtid.requestFocus();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void cbtypesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbtypesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbtypesActionPerformed

    private void txt_SearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_SearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_SearchActionPerformed

    private void txt_SearchFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_SearchFocusGained
    
    }//GEN-LAST:event_txt_SearchFocusGained

    private void txt_SearchFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_SearchFocusLost
    
    }//GEN-LAST:event_txt_SearchFocusLost

    private void cbtypesItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbtypesItemStateChanged
    
    }//GEN-LAST:event_cbtypesItemStateChanged

    private void CKtableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CKtableMouseClicked
        txtid.setEditable(false);
        btnSave.setEnabled(false);
        btnEdit.setEnabled(true);
        btnDelete.setEnabled(true);
        btnReset.setEnabled(true);

        txtid.setText(CKtable.getValueAt(CKtable.getSelectedRow(), 1).toString());
        txtname.setText(CKtable.getValueAt(CKtable.getSelectedRow(), 2).toString());
        txtasal.setText(CKtable.getValueAt(CKtable.getSelectedRow(), 3).toString());
        cbtypes.setSelectedItem(CKtable.getValueAt(CKtable.getSelectedRow(), 4).toString());
    }//GEN-LAST:event_CKtableMouseClicked

    private void txtasalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtasalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtasalActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable CKtable;
    private rojerusan.RSMaterialButtonRectangle btnDelete;
    private rojerusan.RSMaterialButtonRectangle btnEdit;
    private rojerusan.RSMaterialButtonRectangle btnReset;
    private rojerusan.RSMaterialButtonRectangle btnSave;
    private javax.swing.JComboBox<String> cbtypes;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txt_Search;
    private javax.swing.JTextField txtasal;
    private javax.swing.JTextField txtid;
    private javax.swing.JTextField txtname;
    // End of variables declaration//GEN-END:variables
}
