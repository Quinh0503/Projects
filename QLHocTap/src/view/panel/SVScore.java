package view.panel;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import services.ScoreService;

public class SVScore extends javax.swing.JPanel {
    private String studentID; 
    private ScoreService scoreService;
    
    public SVScore(String studentID) {
        initComponents();
        this.studentID = studentID;
        this.scoreService = new ScoreService();

        loadHocKyComboBox();
    }

    private void loadHocKyComboBox() {
        try {
            // 1. Gọi service (trả về List<String>)
            List<String> hocKyList = scoreService.getHocKyDaHoc(this.studentID);
            
            cboHocKy.removeAllItems(); // Xóa các item "Item 1, 2, 3"

            if (hocKyList != null && !hocKyList.isEmpty()) {
                // 2. Đổ List vào JComboBox
                for (String hocKy : hocKyList) {
                    cboHocKy.addItem(hocKy);
                }
                cboHocKy.setSelectedIndex(0); // Tự động chọn mục đầu tiên
                // (Sự kiện cboHocKy_SelectedIndexChanged sẽ tự động được gọi)
            } else {
                cboHocKy.addItem("Chưa có dữ liệu");
                cboHocKy.setEnabled(false);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi tải học kỳ: " + ex.getMessage());
        }
    }
    private void loadBangDiem(String hocky) {
        try {
            // 1. Lấy model gốc từ service (không có cột STT)
            DefaultTableModel dt = scoreService.getBangDiemByHocKy(studentID, hocky);

            // 2. Tạo model mới để hiển thị (thêm cột STT)
            final DefaultTableModel displayModel = new DefaultTableModel() {
                @Override
                public boolean isCellEditable(int row, int column) {
                   return false; // Tương đương ReadOnly = true
                }
            };
            
            // 3. Thêm cột "STT"
            displayModel.addColumn("STT");
            
            // 4. Sao chép tên các cột còn lại từ model gốc
            for (int i = 0; i < dt.getColumnCount(); i++) {
                displayModel.addColumn(dt.getColumnName(i));
            }
            
            // 5. Sao chép dữ liệu và thêm STT
            for (int i = 0; i < dt.getRowCount(); i++) {
                Object[] newRow = new Object[dt.getColumnCount() + 1];
                newRow[0] = i + 1; // Thêm STT
                for (int j = 0; j < dt.getColumnCount(); j++) {
                    newRow[j+1] = dt.getValueAt(i, j); // Dữ liệu gốc
                }
                displayModel.addRow(newRow);
            }

            // 6. Gán model mới cho JTable
            dgvBangDiem.setModel(displayModel);
            
            // 7. Cài đặt giao diện cột
            setupDataGridViewColumns(displayModel);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi tải bảng điểm: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
    
    /**
     * Tương đương SetupDataGridViewColumns()
     * (Hàm này tìm tên cột thay vì dùng index cứng, để an toàn hơn)
     */
    private void setupDataGridViewColumns(DefaultTableModel model) {
        // Tìm index của các cột
        int sttIndex = 0; // Luôn là 0
        int tenMonIndex = getColumnIndex(model, "tenmon");
        int soTinChiIndex = getColumnIndex(model, "sotinchi");
        int diemTXIndex = getColumnIndex(model, "diemtx");
        int diemCKIndex = getColumnIndex(model, "diemck");
        int diemTKIndex = getColumnIndex(model, "diemtongket");

        // Cột 0 = STT
        dgvBangDiem.getColumnModel().getColumn(sttIndex).setHeaderValue("STT");
        dgvBangDiem.getColumnModel().getColumn(sttIndex).setPreferredWidth(50);
        dgvBangDiem.getColumnModel().getColumn(sttIndex).setMaxWidth(50);

        if(tenMonIndex != -1) dgvBangDiem.getColumnModel().getColumn(tenMonIndex).setHeaderValue("Tên môn");
        
        if(soTinChiIndex != -1) {
            dgvBangDiem.getColumnModel().getColumn(soTinChiIndex).setHeaderValue("Số tín");
            dgvBangDiem.getColumnModel().getColumn(soTinChiIndex).setPreferredWidth(70);
            dgvBangDiem.getColumnModel().getColumn(soTinChiIndex).setMaxWidth(70);
        }
        if(diemTXIndex != -1) {
            dgvBangDiem.getColumnModel().getColumn(diemTXIndex).setHeaderValue("Điểm TX");
            dgvBangDiem.getColumnModel().getColumn(diemTXIndex).setPreferredWidth(80);
            dgvBangDiem.getColumnModel().getColumn(diemTXIndex).setMaxWidth(80);
        }
        if(diemCKIndex != -1) {
            dgvBangDiem.getColumnModel().getColumn(diemCKIndex).setHeaderValue("Điểm CK");
            dgvBangDiem.getColumnModel().getColumn(diemCKIndex).setPreferredWidth(80);
            dgvBangDiem.getColumnModel().getColumn(diemCKIndex).setMaxWidth(80);
        }
        if(diemTKIndex != -1) {
            dgvBangDiem.getColumnModel().getColumn(diemTKIndex).setHeaderValue("Tổng kết");
            dgvBangDiem.getColumnModel().getColumn(diemTKIndex).setPreferredWidth(90);
            dgvBangDiem.getColumnModel().getColumn(diemTKIndex).setMaxWidth(90);
        }
        
        // dgvBangDiem.RowHeadersVisible = false; // XÓA (Không cần trong JTable)
    }

    private int getColumnIndex(DefaultTableModel model, String columnName) {
         for (int i=0; i < model.getColumnCount(); i++) {
            if (model.getColumnName(i).equalsIgnoreCase(columnName)) {
                return i;
            }
         }
         return -1; 
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        contentPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        cboHocKy = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        dgvBangDiem = new javax.swing.JTable();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        contentPanel.setBackground(new java.awt.Color(255, 255, 255));
        contentPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(94, 148, 255));
        lblTitle.setText("Kết quả học tập");

        cboHocKy.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cboHocKy.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Học kì 1 (2023-2024)", "Học kì 2 (2023-2024)", "Học kì 1 (2024-2025" }));
        cboHocKy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboHocKyActionPerformed(evt);
            }
        });

        dgvBangDiem.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(dgvBangDiem);

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle)
                    .addComponent(cboHocKy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 741, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        contentPanelLayout.setVerticalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cboHocKy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 415, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cboHocKyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboHocKyActionPerformed
        // TODO add your handling code here:
        if (cboHocKy.getSelectedItem() != null) {
            String hocky = cboHocKy.getSelectedItem().toString();
            if (!hocky.equals("Chưa có dữ liệu")) {
                loadBangDiem(hocky);
            }
        }
    }//GEN-LAST:event_cboHocKyActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cboHocKy;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JTable dgvBangDiem;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitle;
    // End of variables declaration//GEN-END:variables
}
