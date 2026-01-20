package view;

import javax.swing.ImageIcon;
import javax.swing.JDialog; 
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.BorderLayout;

import view.panel.GVTrangchu;       
import view.panel.GVBomonday;   
import view.panel.GVBangDiem;   
import view.panel.GVThongkeKQ;

public class MainGiangVien extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainGiangVien.class.getName());
    
    private String maGV;
    
    private GVTrangchu ucTrangChu;
    private GVBomonday ucBoMonDay;
    private GVBangDiem ucBangDiem;
    private GVThongkeKQ ucThongKe;
    
    public MainGiangVien(String maGV) {
        initComponents();
        this.maGV = maGV;
        this.setLocationRelativeTo(null);
        // Set Icon nếu có
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/resources/Logo.png"));
            this.setIconImage(icon.getImage());
        } catch (Exception e) {
            // Bỏ qua nếu chưa có ảnh
        }

        panelMain.setLayout(new BorderLayout());
        
        ucTrangChu = new GVTrangchu(this.maGV);
        ucBoMonDay = new GVBomonday(this.maGV);
        ucBangDiem = new GVBangDiem(this.maGV);
        ucThongKe = new GVThongkeKQ(this.maGV);

        changePanel(ucTrangChu);
    }
    private void changePanel(JPanel panel) {
        panelMain.removeAll(); 
        panelMain.add(panel, BorderLayout.CENTER); 
        panelMain.revalidate(); 
        panelMain.repaint();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMenu = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnTrangchu1 = new javax.swing.JButton();
        btnBomonday = new javax.swing.JButton();
        btnBangdiem = new javax.swing.JButton();
        btnThongkeKQ = new javax.swing.JButton();
        btnDoimatkhau = new javax.swing.JButton();
        btnDangxuat = new javax.swing.JButton();
        panelMain = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panelMenu.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 153, 255));
        jLabel1.setText("Student");

        btnTrangchu1.setBackground(new java.awt.Color(94, 148, 255));
        btnTrangchu1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnTrangchu1.setForeground(new java.awt.Color(255, 255, 255));
        btnTrangchu1.setText("Trang chủ");
        btnTrangchu1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTrangchu1ActionPerformed(evt);
            }
        });

        btnBomonday.setBackground(new java.awt.Color(94, 148, 255));
        btnBomonday.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnBomonday.setForeground(new java.awt.Color(255, 255, 255));
        btnBomonday.setText("Bộ môn dạy");
        btnBomonday.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBomondayActionPerformed(evt);
            }
        });

        btnBangdiem.setBackground(new java.awt.Color(94, 148, 255));
        btnBangdiem.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnBangdiem.setForeground(new java.awt.Color(255, 255, 255));
        btnBangdiem.setText("Bảng điểm sinh viên");
        btnBangdiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBangdiemActionPerformed(evt);
            }
        });

        btnThongkeKQ.setBackground(new java.awt.Color(94, 148, 255));
        btnThongkeKQ.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnThongkeKQ.setForeground(new java.awt.Color(255, 255, 255));
        btnThongkeKQ.setText("Thống kê kết quả");
        btnThongkeKQ.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThongkeKQActionPerformed(evt);
            }
        });

        btnDoimatkhau.setBackground(new java.awt.Color(94, 148, 255));
        btnDoimatkhau.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnDoimatkhau.setForeground(new java.awt.Color(255, 255, 255));
        btnDoimatkhau.setText("Đổi mật khẩu");
        btnDoimatkhau.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDoimatkhauActionPerformed(evt);
            }
        });

        btnDangxuat.setBackground(new java.awt.Color(94, 148, 255));
        btnDangxuat.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnDangxuat.setForeground(new java.awt.Color(255, 255, 255));
        btnDangxuat.setText("Đăng xuất");
        btnDangxuat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDangxuatActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelMenuLayout = new javax.swing.GroupLayout(panelMenu);
        panelMenu.setLayout(panelMenuLayout);
        panelMenuLayout.setHorizontalGroup(
            panelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnTrangchu1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnBangdiem, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnThongkeKQ, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnBomonday, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnDoimatkhau, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(panelMenuLayout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(btnDangxuat, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        panelMenuLayout.setVerticalGroup(
            panelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMenuLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnTrangchu1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnBomonday, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnBangdiem, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnThongkeKQ, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnDoimatkhau, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnDangxuat, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(90, Short.MAX_VALUE))
        );

        panelMain.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout panelMainLayout = new javax.swing.GroupLayout(panelMain);
        panelMain.setLayout(panelMainLayout);
        panelMainLayout.setHorizontalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 650, Short.MAX_VALUE)
        );
        panelMainLayout.setVerticalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panelMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTrangchu1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTrangchu1ActionPerformed
        // TODO add your handling code here:
        changePanel(ucTrangChu);
    }//GEN-LAST:event_btnTrangchu1ActionPerformed

    private void btnBomondayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBomondayActionPerformed
        // TODO add your handling code here:
        changePanel(ucBoMonDay);
    }//GEN-LAST:event_btnBomondayActionPerformed

    private void btnBangdiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBangdiemActionPerformed
        // TODO add your handling code here:
        changePanel(ucBangDiem);
    }//GEN-LAST:event_btnBangdiemActionPerformed

    private void btnThongkeKQActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThongkeKQActionPerformed
        // TODO add your handling code here:
        changePanel(ucThongKe);
    }//GEN-LAST:event_btnThongkeKQActionPerformed

    private void btnDoimatkhauActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDoimatkhauActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnDoimatkhauActionPerformed

    private void btnDangxuatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDangxuatActionPerformed
        // TODO add your handling code here:
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn đăng xuất?", "Xác nhận", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose(); 
        }
    }//GEN-LAST:event_btnDangxuatActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
//        java.awt.EventQueue.invokeLater(() -> new MainGiangVien().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBangdiem;
    private javax.swing.JButton btnBomonday;
    private javax.swing.JButton btnDangxuat;
    private javax.swing.JButton btnDoimatkhau;
    private javax.swing.JButton btnThongkeKQ;
    private javax.swing.JButton btnTrangchu1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelMenu;
    // End of variables declaration//GEN-END:variables
}
