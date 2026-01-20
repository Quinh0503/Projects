package view.panel;
import java.awt.Font;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

import services.ClassService;

public class GVBomonday extends javax.swing.JPanel {
    
    private ClassService lopHocPhanService;
    private String maGV;
    
    public GVBomonday(String maGV) {
        this.maGV = maGV;
        this.lopHocPhanService = new ClassService();
        loadComboBoxHocKy();
        initComponents();
    }

    private void loadComboBoxHocKy() {
        try {
            // Service trả về danh sách Map hoặc Object chứa thông tin học kỳ
            List<Map<String, Object>> listHocKy = lopHocPhanService.getHocKy(this.maGV);

            cmbHocky.removeAllItems();

            // Item mặc định để khớp logic "Chọn học kỳ"
            cmbHocky.addItem("Chọn học kỳ");

            if (listHocKy != null && !listHocKy.isEmpty()) {
                for (Map<String, Object> row : listHocKy) {
                    Object hk = row.get("hocky_nienhoc"); // Tên cột khớp với CSDL
                    if (hk != null) {
                        cmbHocky.addItem(hk.toString());
                    }
                }
            } 
            
            // Mặc định chọn "Chọn học kỳ" (index 0)
            cmbHocky.setSelectedIndex(0);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi tải học kỳ: " + ex.getMessage());
        }
    }
    
    private void loadDataGrid(String hocKy) {
        try {
            // Gọi Service lấy danh sách môn dạy (Tương đương lopHocPhanService.GetMonHocDaDay)
            // Giả sử trả về List<Map> chứa keys: "MaLopHP", "SoTC", "TenMonHoc"
            List<Map<String, Object>> dtMonDay = lopHocPhanService.getMonHocDaDay(this.maGV, hocKy);

            // Định nghĩa cột bảng
            String[] columnNames = {"Mã Lớp HP", "Số TC", "Tên Môn Học"};
            DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // Chỉ xem, không cho sửa (giống logic C#)
                }
            };

            if (dtMonDay != null) {
                for (Map<String, Object> row : dtMonDay) {
                    Vector<Object> vec = new Vector<>();
                    vec.add(row.get("MaLopHP"));
                    vec.add(row.get("SoTC"));
                    vec.add(row.get("TenMonHoc"));
                    model.addRow(vec);
                }
            }

            tableBomonday.setModel(model);
            formatTableColumns();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi tải danh sách môn: " + ex.getMessage());
        }
    }
    
    private void formatTableColumns() {
        // Tương đương logic set Width trong C#
        if (tableBomonday.getColumnModel().getColumnCount() > 0) {
            TableColumnModel colModel = tableBomonday.getColumnModel();
            
            // dgvMonDay.Columns["Mã Lớp HP"].Width = 150;
            colModel.getColumn(0).setPreferredWidth(150);
            colModel.getColumn(0).setMaxWidth(200);

            // dgvMonDay.Columns["Số TC"].Width = 80;
            colModel.getColumn(1).setPreferredWidth(80);
            colModel.getColumn(1).setMaxWidth(100);

            // Cột Tên Môn Học tự động giãn (Java Swing JTable trong ScrollPane tự handle việc fill)
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMain = new javax.swing.JPanel();
        txtBoMonDay = new javax.swing.JLabel();
        sepBomonday = new javax.swing.JSeparator();
        cmbHocky = new javax.swing.JComboBox<>();
        scpnBangBomonday = new javax.swing.JScrollPane();
        tableBomonday = new javax.swing.JTable();

        panelMain.setBackground(new java.awt.Color(255, 255, 255));

        txtBoMonDay.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtBoMonDay.setForeground(new java.awt.Color(0, 153, 255));
        txtBoMonDay.setText("Bộ môn dạy");
        txtBoMonDay.setName("Bộ môn dạy"); // NOI18N

        cmbHocky.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cmbHocky.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Học kì 1 (2023-2024)", "Học kì 2 (2023-2024)", " " }));
        cmbHocky.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbHockyActionPerformed(evt);
            }
        });

        tableBomonday.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Mã Lớp HP", "Tên môn học", "Số TC"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scpnBangBomonday.setViewportView(tableBomonday);

        javax.swing.GroupLayout panelMainLayout = new javax.swing.GroupLayout(panelMain);
        panelMain.setLayout(panelMainLayout);
        panelMainLayout.setHorizontalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scpnBangBomonday, javax.swing.GroupLayout.DEFAULT_SIZE, 638, Short.MAX_VALUE)
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(sepBomonday, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbHocky, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtBoMonDay))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelMainLayout.setVerticalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtBoMonDay)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sepBomonday, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbHocky, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scpnBangBomonday, javax.swing.GroupLayout.DEFAULT_SIZE, 345, Short.MAX_VALUE)
                .addGap(15, 15, 15))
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
        if (cmbHocky.getSelectedItem() != null) {
            String hocKy = cmbHocky.getSelectedItem().toString();
            
            // Logic tương đương: if (cmbHocKy.SelectedValue != null)
            if (!hocKy.equals("Chọn học kỳ")) {
                loadDataGrid(hocKy);
            } else {
                // Nếu chọn về mặc định thì xóa bảng
                ((DefaultTableModel) tableBomonday.getModel()).setRowCount(0);
            }
        }
    }//GEN-LAST:event_cmbHockyActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cmbHocky;
    private javax.swing.JPanel panelMain;
    private javax.swing.JScrollPane scpnBangBomonday;
    private javax.swing.JSeparator sepBomonday;
    private javax.swing.JTable tableBomonday;
    private javax.swing.JLabel txtBoMonDay;
    // End of variables declaration//GEN-END:variables
}
