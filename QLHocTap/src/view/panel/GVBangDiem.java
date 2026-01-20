package view.panel;

import java.awt.event.ActionEvent;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import services.ClassService;
import services.ScoreService;

public class GVBangDiem extends javax.swing.JPanel {
    
    private ClassService classService;
    private ScoreService scoreService;
    private String maGV;
    
    public GVBangDiem(String maGV) {
        initComponents();
        this.maGV = maGV;
        this.classService = new ClassService();
        this.scoreService = new ScoreService();
        // 2. Sau đó mới load dữ liệu
        loadHocKyComboBox();
    }
    
    // --- Class phụ trợ để lưu Mã (Key) và Tên (Value) cho ComboBox ---
    private class ComboItem {
        private String key;
        private String value;

        public ComboItem(String key, String value) {
            this.key = key;
            this.value = value;
        }

        public String getKey() { return key; }

        @Override
        public String toString() { return value; } // Hàm này giúp ComboBox hiện tên đúng
    }
    // ---------------------------------------------------------------

    private void loadHocKyComboBox() {
        try {
            // Lấy dữ liệu từ Service (List<Map>)
            List<Map<String, Object>> listHocKy = classService.getHocKy(this.maGV);
            
            cmbHocky.removeAllItems();

            if (listHocKy != null) {
                for (Map<String, Object> row : listHocKy) {
                    // Giả sử tên cột trong DB là 'hocky_nienhoc'
                    Object val = row.get("hocky_nienhoc"); 
                    if (val != null) {
                        String sVal = val.toString();
//                        cmbHocky.addItem(new ComboItem(sVal, sVal));
                    }
                }
            }
            cmbHocky.setSelectedIndex(0);
            
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải học kỳ: " + ex.getMessage());
        }
    }

    private void loadLopHPComboBox(String hocKy) {
        try {
            // Lấy danh sách lớp theo học kỳ
            // Cần đảm bảo ClassService có hàm getLopHocPhanByHocKy trả về List<Map>
            List<Map<String, Object>> listLop = classService.getLopHocPhanByHocKy(this.maGV, hocKy);
            
            cmbLophocphan.removeAllItems();
            cmbLophocphan.addItem(new ComboItem("", "Chọn lớp học phần"));

            if (listLop != null) {
                for (Map<String, Object> row : listLop) {
                    // Cần khớp tên cột trong SQL, ví dụ: "MaLopHP" và "TenLopHP" (hoặc dùng Ma làm Tên)
                    String maLop = row.get("MaLopHP").toString();
                    // Nếu muốn hiển thị tên môn, cần lấy thêm cột TenMonHoc
                    String hienThi = maLop; 
                    if (row.containsKey("TenMonHoc")) {
                        hienThi = maLop + " - " + row.get("TenMonHoc").toString();
                    }
                    
                    cmbLophocphan.addItem(new ComboItem(maLop, hienThi));
                }
            }
            cmbLophocphan.setSelectedIndex(0);
            
            // Xóa bảng điểm cũ
            if (tableBangdiem.getModel() instanceof DefaultTableModel) {
                ((DefaultTableModel) tableBangdiem.getModel()).setRowCount(0);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải lớp: " + ex.getMessage());
        }
    }
    private void loadBangDiem(String maLopHP) {
        try {
            // Gọi Service lấy bảng điểm (Trả về DefaultTableModel)
            // ScoreService cần có hàm getBangDiemEditable trả về Model có cột DiemTX, DiemCK
            List<Map<String, Object>> data = scoreService.getBangDiemEditable(maLopHP);
            
            // Tạo Model cho bảng, cho phép sửa cột Điểm
            String[] columnNames = {"Mã SV", "Họ tên", "Điểm TX", "Điểm CK", "Tổng kết"};
            DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    // Chỉ cho sửa cột 2 (TX) và 3 (CK)
                    return column == 2 || column == 3;
                }
                
                @Override
                public Class<?> getColumnClass(int columnIndex) {
                    // Định dạng cột điểm là số thực
                    if (columnIndex >= 2) return Float.class;
                    return String.class;
                }
            };

            // Đổ dữ liệu vào Model
            if (data != null) {
                for (Map<String, Object> row : data) {
                    Vector<Object> vec = new Vector<>();
                    vec.add(row.get("MaSV"));
                    vec.add(row.get("HoTen"));
                    
                    // Xử lý điểm (có thể null trong DB)
                    vec.add(parseScore(row.get("DiemTX")));
                    vec.add(parseScore(row.get("DiemCK")));
                    vec.add(parseScore(row.get("DiemTK"))); // Điểm tổng kết thường tính tự động hoặc view trả về
                    
                    model.addRow(vec);
                }
            }

            tableBangdiem.setModel(model);
            
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi tải bảng điểm: " + ex.getMessage());
        }
    }
    
    // Hàm phụ trợ để chuyển Object sang Float an toàn
    private Float parseScore(Object obj) {
        if (obj == null) return 0.0f;
        try {
            return Float.valueOf(obj.toString());
        } catch (Exception e) {
            return 0.0f;
        }
    }

    private void saveBangDiem() {
        // Dừng việc edit trên bảng để đảm bảo dữ liệu được ghi nhận
        if (tableBangdiem.isEditing()) {
            tableBangdiem.getCellEditor().stopCellEditing();
        }

        // Kiểm tra đã chọn lớp chưa
        if (!(cmbLophocphan.getSelectedItem() instanceof ComboItem)) return;
        ComboItem selectedLop = (ComboItem) cmbLophocphan.getSelectedItem();
        if (selectedLop.getKey().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chưa chọn lớp học phần.");
            return;
        }

        String maLopHP = selectedLop.getKey();
        DefaultTableModel model = (DefaultTableModel) tableBangdiem.getModel();
        int rowCount = model.getRowCount();
        int successCount = 0;

        try {
            for (int i = 0; i < rowCount; i++) {
                String maSV = model.getValueAt(i, 0).toString();
                
                // Lấy điểm từ bảng
                float diemTX = Float.parseFloat(model.getValueAt(i, 2).toString());
                float diemCK = Float.parseFloat(model.getValueAt(i, 3).toString());

                // Gọi Service Update
                scoreService.updateDiem(maLopHP, maSV, diemTX, diemCK);
                successCount++;
            }
            JOptionPane.showMessageDialog(this, "Đã lưu thành công " + successCount + " sinh viên.");
            
            // Load lại để cập nhật điểm tổng kết (nếu DB có trigger tính toán)
            loadBangDiem(maLopHP);

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi lưu điểm: " + ex.getMessage());
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMain = new javax.swing.JPanel();
        scpaneBangdiem = new javax.swing.JScrollPane();
        tableBangdiem = new javax.swing.JTable();
        txtBangDiem = new javax.swing.JLabel();
        sepBangdiem = new javax.swing.JSeparator();
        cmbLophocphan = new javax.swing.JComboBox<>();
        cmbHocky = new javax.swing.JComboBox<>();
        btnLuu = new javax.swing.JButton();

        panelMain.setBackground(new java.awt.Color(255, 255, 255));

        tableBangdiem.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Mã SV", "Họ tên", "Điểm TX", "Điểm CK", "Tổng kết"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Float.class, java.lang.Float.class, java.lang.Float.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scpaneBangdiem.setViewportView(tableBangdiem);

        txtBangDiem.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtBangDiem.setForeground(new java.awt.Color(0, 153, 255));
        txtBangDiem.setText("Bảng điểm");

        cmbLophocphan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", " " }));
        cmbLophocphan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbLophocphanActionPerformed(evt);
            }
        });

        cmbHocky.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Học kỳ 1 (2023-2024)", "Học kỳ 2 (2023-2024)", " " }));
        cmbHocky.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbHockyActionPerformed(evt);
            }
        });

        btnLuu.setBackground(new java.awt.Color(204, 204, 204));
        btnLuu.setText("Lưu");
        btnLuu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLuuActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelMainLayout = new javax.swing.GroupLayout(panelMain);
        panelMain.setLayout(panelMainLayout);
        panelMainLayout.setHorizontalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addComponent(cmbHocky, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cmbLophocphan, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 111, Short.MAX_VALUE)
                        .addComponent(btnLuu))
                    .addGroup(panelMainLayout.createSequentialGroup()
                        .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(sepBangdiem, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtBangDiem))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(scpaneBangdiem, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        panelMainLayout.setVerticalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(txtBangDiem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sepBangdiem, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbHocky, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbLophocphan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLuu, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scpaneBangdiem, javax.swing.GroupLayout.PREFERRED_SIZE, 358, javax.swing.GroupLayout.PREFERRED_SIZE)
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
            .addGap(0, 463, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(panelMain, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmbHockyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbHockyActionPerformed
        if (cmbHocky.getSelectedItem() instanceof ComboItem) {
            ComboItem item = (ComboItem) cmbHocky.getSelectedItem();
            if (!item.getKey().isEmpty()) {
                loadLopHPComboBox(item.getKey());
            } else {
                cmbLophocphan.removeAllItems();
                if (tableBangdiem.getModel() instanceof DefaultTableModel) {
                    ((DefaultTableModel) tableBangdiem.getModel()).setRowCount(0);
                }
            }
        }
    }//GEN-LAST:event_cmbHockyActionPerformed

    private void cmbLophocphanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbLophocphanActionPerformed
        if (cmbLophocphan.getSelectedItem() instanceof ComboItem) {
            ComboItem item = (ComboItem) cmbLophocphan.getSelectedItem();
            if (!item.getKey().isEmpty()) {
                loadBangDiem(item.getKey());
            }
        }
    }//GEN-LAST:event_cmbLophocphanActionPerformed

    private void btnLuuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLuuActionPerformed
        saveBangDiem();
    }//GEN-LAST:event_btnLuuActionPerformed
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLuu;
    private javax.swing.JComboBox<String> cmbHocky;
    private javax.swing.JComboBox<Object> cmbLophocphan;
    private javax.swing.JPanel panelMain;
    private javax.swing.JScrollPane scpaneBangdiem;
    private javax.swing.JSeparator sepBangdiem;
    private javax.swing.JTable tableBangdiem;
    private javax.swing.JLabel txtBangDiem;
    // End of variables declaration//GEN-END:variables
}
