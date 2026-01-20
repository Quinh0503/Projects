package view.panel;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import services.ClassService;
import services.ScoreService;

public class GVThongkeKQ extends javax.swing.JPanel {
    
    private ClassService lopHocPhanService;
    private ScoreService scoreService;
    private String maGV;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> rowSorter;
    
    public GVThongkeKQ(String maGV) {
        this.maGV = maGV;
        this.lopHocPhanService = new ClassService();
        this.scoreService = new ScoreService();
        initComponents();
        setupSearchListener();
        loadComboBoxHocKy();
    }
    
    private class ComboItem {
        private String key;
        private String value;

        public ComboItem(String key, String value) {
            this.key = key;
            this.value = value;
        }

        public String getKey() { return key; }
        
        @Override
        public String toString() { return value; }
    }
    
    private void loadComboBoxHocKy() {
        try {
            List<Map<String, Object>> listHocKy = lopHocPhanService.getHocKy(this.maGV);
            cmbHocky.removeAllItems();
            
            // Item giả để chọn
            cmbHocky.addItem(new ComboItem("", "Chọn học kỳ"));

            if (listHocKy != null) {
                for (Map<String, Object> row : listHocKy) {
                    // Giả sử key trả về là 'hocky_nienhoc'
                    String val = row.get("hocky_nienhoc").toString();
                    cmbHocky.addItem(new ComboItem(val, val));
                }
            }
            cmbHocky.setSelectedIndex(0);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi tải học kỳ: " + ex.getMessage());
        }
    }
    
    private void loadComboBoxMonHoc(String hocKy) {
        try {
            List<Map<String, Object>> listMon = lopHocPhanService.getMonHoc(this.maGV, hocKy);
            cmbMonhoc.removeAllItems();
            cmbMonhoc.addItem(new ComboItem("", "Chọn môn học"));

            if (listMon != null) {
                for (Map<String, Object> row : listMon) {
                    String maMon = row.get("mamon").toString();
                    String tenMon = row.get("tenmon").toString();
                    cmbMonhoc.addItem(new ComboItem(maMon, tenMon));
                }
            }
            cmbMonhoc.setSelectedIndex(0);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    
    private void loadComboBoxLopHP(String hocKy, String maMon) {
        try {
            List<Map<String, Object>> listLop = lopHocPhanService.getLopHocPhan(this.maGV, hocKy, maMon);
            cmbLopHocPhan.removeAllItems();
            cmbLopHocPhan.addItem(new ComboItem("", "Chọn lớp HP"));

            if (listLop != null) {
                for (Map<String, Object> row : listLop) {
                    String maLop = row.get("malophp").toString();
                    // DisplayMember và ValueMember đều là malophp theo code C# cũ
                    cmbLopHocPhan.addItem(new ComboItem(maLop, maLop));
                }
            }
            cmbLopHocPhan.setSelectedIndex(0);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    
    private void loadBangKetQua(String maLopHP) {
        try {
            // Giả sử service trả về DefaultTableModel
            // Nếu service trả về List<Map>, cần convert sang Vector như ví dụ trước
//            tableModel = scoreService.getKetQua(maLopHP);
             List<Map<String, Object>> listDiem = scoreService.getKetQua(maLopHP);
            
            if (tableModel == null) tableModel = new DefaultTableModel();

            tableThongkeKQ.setModel(tableModel);
            
            // Cài đặt bộ lọc (BindingSource.Filter)
            rowSorter = new TableRowSorter<>(tableModel);
            tableThongkeKQ.setRowSorter(rowSorter);
            
            // Auto resize cột (Tương đối)
            tableThongkeKQ.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi tải bảng điểm: " + ex.getMessage());
        }
    }
    
    private void setupSearchListener() {
        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filter(); }
            public void removeUpdate(DocumentEvent e) { filter(); }
            public void changedUpdate(DocumentEvent e) { filter(); }
        });
    }
    private void filter() {
        if (rowSorter == null) return;
        String text = txtSearch.getText();
        if (text.trim().length() == 0) {
            rowSorter.setRowFilter(null);
        } else {
            // Tìm kiếm text trên tất cả các cột hoặc cột cụ thể (Mã SV, Họ tên)
            // (?i) để không phân biệt hoa thường
            try {
                rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
            } catch (Exception e) {}
        }
    }
    
    private void exportToCSV() {
        if (tableThongkeKQ.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Không có dữ liệu để xuất.");
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Lưu file điểm");
        ComboItem selectedLop = (ComboItem) cmbLopHocPhan.getSelectedItem();
        String fileName = "BangDiem_" + (selectedLop != null ? selectedLop.getKey() : "") + ".csv";
        fileChooser.setSelectedFile(new File(fileName));
        fileChooser.setFileFilter(new FileNameExtensionFilter("CSV Files", "csv"));

        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                File file = fileChooser.getSelectedFile();
                if (!file.getName().endsWith(".csv")) {
                    file = new File(file.getAbsolutePath() + ".csv");
                }

                BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8));
                bw.write("\ufeff"); // BOM cho Excel đọc tiếng Việt

                // Header
                for (int i = 0; i < tableThongkeKQ.getColumnCount(); i++) {
                    bw.write(tableThongkeKQ.getColumnName(i));
                    if (i < tableThongkeKQ.getColumnCount() - 1) bw.write(",");
                }
                bw.newLine();

                // Data
                for (int i = 0; i < tableThongkeKQ.getRowCount(); i++) {
                    for (int j = 0; j < tableThongkeKQ.getColumnCount(); j++) {
                        Object val = tableThongkeKQ.getValueAt(i, j);
                        String str = (val == null) ? "" : val.toString();
                        bw.write(str.replace(",", ";")); // Replace phẩy
                        if (j < tableThongkeKQ.getColumnCount() - 1) bw.write(",");
                    }
                    bw.newLine();
                }
                bw.close();
                JOptionPane.showMessageDialog(this, "Xuất file thành công!");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi xuất file: " + ex.getMessage());
            }
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMain = new javax.swing.JPanel();
        txtThongkeKQ = new javax.swing.JLabel();
        sepThongkeKQ = new javax.swing.JSeparator();
        cmbHocky = new javax.swing.JComboBox<>();
        cmbMonhoc = new javax.swing.JComboBox<>();
        cmbLopHocPhan = new javax.swing.JComboBox<>();
        scpnThongkeKQ = new javax.swing.JScrollPane();
        tableThongkeKQ = new javax.swing.JTable();
        txtSearch = new javax.swing.JTextField();
        btnXuatfile = new javax.swing.JButton();

        panelMain.setBackground(new java.awt.Color(255, 255, 255));

        txtThongkeKQ.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtThongkeKQ.setForeground(new java.awt.Color(0, 153, 255));
        txtThongkeKQ.setText("Thống kê kết quả học tập");

        cmbHocky.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbHocky.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Học kỳ 1 (2023-2024)", "Học kỳ 2 (2023-2024)", " " }));
        cmbHocky.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbHockyActionPerformed(evt);
            }
        });

        cmbMonhoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbMonhoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Môn học" }));
        cmbMonhoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbMonhocActionPerformed(evt);
            }
        });

        cmbLopHocPhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbLopHocPhan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Lớp học phần" }));
        cmbLopHocPhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbLopHocPhanActionPerformed(evt);
            }
        });

        tableThongkeKQ.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã SV", "Họ tên", "Lớp", "Điểm TX", "Điểm CK", "Tổng kết", "Xếp loại"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Float.class, java.lang.Float.class, java.lang.Float.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, true, true, true, true, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scpnThongkeKQ.setViewportView(tableThongkeKQ);

        txtSearch.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtSearch.setText("Search");
        txtSearch.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        btnXuatfile.setBackground(new java.awt.Color(0, 153, 255));
        btnXuatfile.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnXuatfile.setForeground(new java.awt.Color(255, 255, 255));
        btnXuatfile.setText("Xuất file");
        btnXuatfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXuatfileActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelMainLayout = new javax.swing.GroupLayout(panelMain);
        panelMain.setLayout(panelMainLayout);
        panelMainLayout.setHorizontalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addComponent(sepThongkeKQ, javax.swing.GroupLayout.PREFERRED_SIZE, 306, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(scpnThongkeKQ)
                            .addGroup(panelMainLayout.createSequentialGroup()
                                .addComponent(txtThongkeKQ)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnXuatfile))
                            .addGroup(panelMainLayout.createSequentialGroup()
                                .addComponent(cmbHocky, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbMonhoc, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbLopHocPhan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addContainerGap())))
        );
        panelMainLayout.setVerticalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtThongkeKQ)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXuatfile))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sepThongkeKQ, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbHocky, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbMonhoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbLopHocPhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scpnThongkeKQ, javax.swing.GroupLayout.DEFAULT_SIZE, 359, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 650, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(panelMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(panelMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmbHockyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbHockyActionPerformed
        if (cmbHocky.getSelectedItem() instanceof ComboItem) {
            ComboItem item = (ComboItem) cmbHocky.getSelectedItem();
            if (!item.getKey().isEmpty()) {
                loadComboBoxMonHoc(item.getKey());
            } else {
                // Reset các combo box con
                cmbMonhoc.removeAllItems();
                cmbLopHocPhan.removeAllItems();
                if(tableModel != null) tableModel.setRowCount(0);
            }
        }
    }//GEN-LAST:event_cmbHockyActionPerformed

    private void cmbMonhocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbMonhocActionPerformed
        if (cmbMonhoc.getSelectedItem() instanceof ComboItem && cmbHocky.getSelectedItem() instanceof ComboItem) {
            ComboItem hocKyItem = (ComboItem) cmbHocky.getSelectedItem();
            ComboItem monHocItem = (ComboItem) cmbMonhoc.getSelectedItem();
            
            if (!hocKyItem.getKey().isEmpty() && !monHocItem.getKey().isEmpty()) {
                loadComboBoxLopHP(hocKyItem.getKey(), monHocItem.getKey());
            } else {
                cmbLopHocPhan.removeAllItems();
                if(tableModel != null) tableModel.setRowCount(0);
            }
        }
    }//GEN-LAST:event_cmbMonhocActionPerformed

    private void cmbLopHocPhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbLopHocPhanActionPerformed
        if (cmbLopHocPhan.getSelectedItem() instanceof ComboItem) {
            ComboItem item = (ComboItem) cmbLopHocPhan.getSelectedItem();
            if (!item.getKey().isEmpty()) {
                loadBangKetQua(item.getKey());
            }
        }
    }//GEN-LAST:event_cmbLopHocPhanActionPerformed

    private void btnXuatfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatfileActionPerformed
        exportToCSV();
    }//GEN-LAST:event_btnXuatfileActionPerformed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnXuatfile;
    private javax.swing.JComboBox<Object> cmbHocky;
    private javax.swing.JComboBox<Object> cmbLopHocPhan;
    private javax.swing.JComboBox<Object> cmbMonhoc;
    private javax.swing.JPanel panelMain;
    private javax.swing.JScrollPane scpnThongkeKQ;
    private javax.swing.JSeparator sepThongkeKQ;
    private javax.swing.JTable tableThongkeKQ;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JLabel txtThongkeKQ;
    // End of variables declaration//GEN-END:variables
}
