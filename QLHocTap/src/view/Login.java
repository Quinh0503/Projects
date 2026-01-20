package view;

import javax.swing.ImageIcon;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import services.UserService;
import utilities.HashPass;
import java.util.List;

public class Login extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Login.class.getName());

    private UserService userService;
    private int failedLoginAttempts = 0;
    private long lockEndTime = 0;
    private Timer lockTimer;
    
    public Login() {
        initComponents();
        ImageIcon icon = new ImageIcon(getClass().getResource("/resources/Logo.png"));
        this.setIconImage(icon.getImage());
        userService = new UserService();
        txtPassword.setEchoChar('●');

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelLogin = new javax.swing.JPanel();
        btnDangnhap = new javax.swing.JButton();
        txtUsername = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblForgotPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        toggleShowPass = new javax.swing.JToggleButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Students");
        setBackground(new java.awt.Color(255, 255, 255));
        setSize(new java.awt.Dimension(1581, 1016));

        panelLogin.setBackground(new java.awt.Color(255, 255, 255));

        btnDangnhap.setBackground(new java.awt.Color(94, 148, 255));
        btnDangnhap.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnDangnhap.setForeground(new java.awt.Color(255, 255, 255));
        btnDangnhap.setText("Đăng nhập");
        btnDangnhap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDangnhapActionPerformed(evt);
            }
        });

        txtUsername.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel2.setText("Tài khoản:");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(94, 148, 255));
        jLabel1.setText("Đăng nhập");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Đăng nhập tài khoản của bạn");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel4.setText("Mật khẩu:");

        lblForgotPassword.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblForgotPassword.setForeground(new java.awt.Color(94, 148, 255));
        lblForgotPassword.setText("Quên mật khẩu?");
        lblForgotPassword.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblForgotPassword.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblForgotPasswordMouseClicked(evt);
            }
        });

        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        toggleShowPass.setBackground(new java.awt.Color(94, 148, 255));
        toggleShowPass.setForeground(new java.awt.Color(255, 255, 255));
        toggleShowPass.setText("Hiện");
        toggleShowPass.setToolTipText("Hiện");
        toggleShowPass.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        toggleShowPass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                toggleShowPassActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelLoginLayout = new javax.swing.GroupLayout(panelLogin);
        panelLogin.setLayout(panelLoginLayout);
        panelLoginLayout.setHorizontalGroup(
            panelLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLoginLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(panelLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jLabel2)
                    .addGroup(panelLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(btnDangnhap, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(panelLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtUsername, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 343, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelLoginLayout.createSequentialGroup()
                                .addComponent(txtPassword)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(toggleShowPass)))
                        .addComponent(lblForgotPassword)))
                .addContainerGap(29, Short.MAX_VALUE))
        );
        panelLoginLayout.setVerticalGroup(
            panelLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLoginLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addGap(50, 50, 50)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(toggleShowPass))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblForgotPassword)
                .addGap(18, 18, 18)
                .addComponent(btnDangnhap, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(77, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelLogin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelLogin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    private void lblForgotPasswordMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblForgotPasswordMouseClicked
        // TODO add your handling code here:
        dlgForgotPassword dialog = new dlgForgotPassword(this, true);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }//GEN-LAST:event_lblForgotPasswordMouseClicked

    private void toggleShowPassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_toggleShowPassActionPerformed
        // TODO add your handling code here:
        if (toggleShowPass.isSelected()) {
            txtPassword.setEchoChar((char) 0); 
            toggleShowPass.setText("Ẩn"); 
        } else {
            txtPassword.setEchoChar('•'); 
            toggleShowPass.setText("Hiện");
        }
    }//GEN-LAST:event_toggleShowPassActionPerformed

    private void btnDangnhapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDangnhapActionPerformed
        // TODO add your handling code here:
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim(); 

        String hashedPassword = HashPass.hashPassword(password); 

        // Kiểm tra rỗng (đơn giản hơn)
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<String> userResult = null;
        try {
            userResult = userService.validateUser(username, hashedPassword); 
        } catch (Exception ex) { 
            JOptionPane.showMessageDialog(this, "Lỗi kết nối CSDL: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace(); 
            return;
        }

        if (userResult != null && userResult.size() == 3) {
            String userID_from_db = userResult.get(0);
            String role_from_db = userResult.get(1);
            String status_from_db = userResult.get(2);

            if (status_from_db.trim().equalsIgnoreCase("Bị khóa")) {
                JOptionPane.showMessageDialog(this, "Tài khoản này đã bị Quản trị viên khóa vĩnh viễn.", "Tài khoản bị khóa", JOptionPane.ERROR_MESSAGE);
                return; 
            } else {
                failedLoginAttempts = 0;
                this.dispose();
                
                switch (role_from_db) {
                    case "SinhVien":
                        StudentMain studentForm = new StudentMain(userID_from_db);
                        studentForm.setVisible(true); 
                        break;
                    case "GiangVien":
                        MainGiangVien teacherForm = new MainGiangVien(userID_from_db);
                        teacherForm.setVisible(true);
                        // new MainTeacher(userID_from_db).setVisible(true);
//                        System.out.println("Mở form GiangVien với ID: " + userID_from_db);
                        break;
                    case "Admin":
                        // new MainAdmin(userID_from_db).setVisible(true);
                        System.out.println("Mở form Admin với ID: " + userID_from_db);
                        break;
                    default:
                        JOptionPane.showMessageDialog(this, "Vai trò không được hỗ trợ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                        new Login().setVisible(true); // Nếu lỗi vai trò, mở lại cửa sổ Login
                        break;
                }
//                txtPassword.setText("");
//                this.setVisible(true);
            }
        } else {
            // Đăng nhập thất bại
            failedLoginAttempts++;
            JOptionPane.showMessageDialog(this, "Sai tên đăng nhập hoặc mật khẩu!", "Đăng nhập thất bại", JOptionPane.ERROR_MESSAGE);
            
            if (failedLoginAttempts >= 3) {
                lockAccount();
                JOptionPane.showMessageDialog(this, "Bạn đã nhập sai 3 lần. Tài khoản bị khóa trong 1 phút.", "Tài khoản bị khóa", JOptionPane.WARNING_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnDangnhapActionPerformed
    private void lockAccount() {
        lockEndTime = System.currentTimeMillis() + 60000; 
        btnDangnhap.setEnabled(false);
        failedLoginAttempts = 0;

        lockTimer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lockTimerTick();
            }
        });
        lockTimer.start();
    }

    private void lockTimerTick() {
        long remainingTime = lockEndTime - System.currentTimeMillis();
        
        if (remainingTime <= 0) {
            lockTimer.stop();
            btnDangnhap.setEnabled(true);
            btnDangnhap.setText("Đăng nhập");
        } else {
            long seconds = remainingTime / 1000;
            long minutes = seconds / 60;
            seconds = seconds % 60;
            btnDangnhap.setText(String.format("Đợi %02d:%02d", minutes, seconds));
        }
    }
    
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
        java.awt.EventQueue.invokeLater(() -> new Login().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDangnhap;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel lblForgotPassword;
    private javax.swing.JPanel panelLogin;
    private javax.swing.JToggleButton toggleShowPass;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
