package view.panel;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import services.SubjectService;
import services.ScoreService;
import model.SubjectModel;

public class SVClass extends javax.swing.JPanel {
    private String studentID; 
    private SubjectService subjectService;
    private ScoreService scoreService;
    
    public SVClass(String studentID) {
        initComponents();
        this.studentID = studentID;
        this.subjectService = new SubjectService();
        this.scoreService = new ScoreService();

        loadHocKyComboBox();
    }
    
    private void loadHocKyComboBox() {
        try {
            List<String> hocKyList = scoreService.getHocKyDaHoc(this.studentID);
            
            cboHocKy.removeAllItems(); 

            if (hocKyList != null && !hocKyList.isEmpty()) {
                for (String hocKy : hocKyList) {
                    cboHocKy.addItem(hocKy);
                }
                cboHocKy.setSelectedIndex(0); 
            } else {
                cboHocKy.addItem("Chưa có dữ liệu");
                cboHocKy.setEnabled(false);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi tải học kỳ: " + ex.getMessage());
        }
    }

    private void loadMonHoc(String hocky) {
        try {
            List<SubjectModel> dt = subjectService.getMonHocByMaSVAndHocKy(studentID, hocky);

            String[] columnNames = {"STT", "Tên môn", "Số tín", "Số tiết LT", "Số tiết TH"};
            DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                   return false; 
                }
            };

            int stt = 1;
            for (SubjectModel mon : dt) {
                Object[] row = {
                    stt++,
                    mon.getTenMon(),
                    mon.getSoTinChi(),
                    mon.getSoTietLT(),
                    mon.getSoTietTH()
                };
                model.addRow(row);
            }
            dgvMonHoc.setModel(model);
            setupDataGridViewColumns();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi tải bảng môn học: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void setupDataGridViewColumns() {
        dgvMonHoc.getColumnModel().getColumn(0).setPreferredWidth(50);
        dgvMonHoc.getColumnModel().getColumn(0).setMaxWidth(50);

        dgvMonHoc.getColumnModel().getColumn(2).setPreferredWidth(70);
        dgvMonHoc.getColumnModel().getColumn(2).setMaxWidth(70);

        dgvMonHoc.getColumnModel().getColumn(3).setPreferredWidth(100);
        dgvMonHoc.getColumnModel().getColumn(3).setMaxWidth(100);

        dgvMonHoc.getColumnModel().getColumn(4).setPreferredWidth(100);
        dgvMonHoc.getColumnModel().getColumn(4).setMaxWidth(100);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        contentPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        cboHocKy = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        dgvMonHoc = new javax.swing.JTable();

        setBackground(new java.awt.Color(255, 255, 255));

        contentPanel.setBackground(new java.awt.Color(255, 255, 255));
        contentPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(94, 148, 255));
        lblTitle.setText("Lớp học phần");

        cboHocKy.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cboHocKy.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Học kì 1 (2023-2024)", "Học kì 2 (2023-2024)", "Học kì 1 (2024-2025" }));
        cboHocKy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboHocKyActionPerformed(evt);
            }
        });

        dgvMonHoc.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(dgvMonHoc);

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 756, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboHocKy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTitle))
                .addGap(0, 14, Short.MAX_VALUE))
        );
        contentPanelLayout.setVerticalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addComponent(lblTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cboHocKy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 437, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cboHocKyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboHocKyActionPerformed
        // TODO add your handling code here:
            if (cboHocKy.getSelectedItem() != null) {
            String hocky = cboHocKy.getSelectedItem().toString();
            if (!hocky.equals("Chưa có dữ liệu")) {
                loadMonHoc(hocky);
            }
        }
    }//GEN-LAST:event_cboHocKyActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cboHocKy;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JTable dgvMonHoc;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitle;
    // End of variables declaration//GEN-END:variables
}
