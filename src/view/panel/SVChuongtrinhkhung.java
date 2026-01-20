package view.panel;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import services.SubjectService;
import model.SubjectModel;

public class SVChuongtrinhkhung extends javax.swing.JPanel {
    private String studentID;
    private SubjectService subjectService;
    
    public SVChuongtrinhkhung(String studentID) {
        initComponents();
        this.studentID = studentID;
        this.subjectService = new SubjectService();

        loadTatCaMonHoc();
    }
    private void loadTatCaMonHoc() {
        try {
            String[] columnNames = {"STT", "Mã môn", "Tên môn", "Số tín", "Tiết LT", "Tiết TH"};
            DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; 
                }
            };
            List<SubjectModel> listMonHoc = subjectService.getChuongTrinhKhungBySV(this.studentID);

            int stt = 1;
            for (SubjectModel mh : listMonHoc) {
                Object[] row = {
                    stt++,
                    mh.getMaMon(),
                    mh.getTenMon(),
                    mh.getSoTinChi(),
                    mh.getSoTietLT(),
                    mh.getSoTietTH()
                };
                model.addRow(row);
            }
            dgvChuongTrinhKhung.setModel(model);
            setupDataGridViewColumns();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi tải danh sách môn học: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
    private void setupDataGridViewColumns() {

        dgvChuongTrinhKhung.getColumnModel().getColumn(0).setHeaderValue("STT");
        dgvChuongTrinhKhung.getColumnModel().getColumn(0).setPreferredWidth(50);
        dgvChuongTrinhKhung.getColumnModel().getColumn(0).setMaxWidth(50);

        dgvChuongTrinhKhung.getColumnModel().getColumn(1).setHeaderValue("Mã môn");
        dgvChuongTrinhKhung.getColumnModel().getColumn(1).setPreferredWidth(100);
        dgvChuongTrinhKhung.getColumnModel().getColumn(1).setMaxWidth(100);

        dgvChuongTrinhKhung.getColumnModel().getColumn(3).setHeaderValue("Số tín");
        dgvChuongTrinhKhung.getColumnModel().getColumn(3).setPreferredWidth(70);
        dgvChuongTrinhKhung.getColumnModel().getColumn(3).setMaxWidth(70);
        
        dgvChuongTrinhKhung.getColumnModel().getColumn(4).setHeaderValue("Tiết LT");
        dgvChuongTrinhKhung.getColumnModel().getColumn(4).setPreferredWidth(70);
        dgvChuongTrinhKhung.getColumnModel().getColumn(4).setMaxWidth(70);
        
        dgvChuongTrinhKhung.getColumnModel().getColumn(5).setHeaderValue("Tiết TH");
        dgvChuongTrinhKhung.getColumnModel().getColumn(5).setPreferredWidth(70);
        dgvChuongTrinhKhung.getColumnModel().getColumn(5).setMaxWidth(70);
        
        dgvChuongTrinhKhung.getColumnModel().getColumn(2).setHeaderValue("Tên môn");
        dgvChuongTrinhKhung.getColumnModel().getColumn(2).setPreferredWidth(300); 
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        contentPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        dgvChuongTrinhKhung = new javax.swing.JTable();

        contentPanel.setBackground(new java.awt.Color(255, 255, 255));
        contentPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(94, 148, 255));
        lblTitle.setText("Chương trình khung");

        dgvChuongTrinhKhung.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(dgvChuongTrinhKhung);

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 761, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTitle))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        contentPanelLayout.setVerticalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 477, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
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


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel contentPanel;
    private javax.swing.JTable dgvChuongTrinhKhung;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitle;
    // End of variables declaration//GEN-END:variables
}
