package view;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.format.DateTimeFormatter;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

import model.StudentModel; 
import services.StudentService; 
import services.ClassService;
import utilities.Validator;

public class dlgEditStudent extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(dlgEditStudent.class.getName());
    
    private StudentModel currentStudent; 
    private String newImagePath = null; 
    private boolean updateSuccess = false;

    public dlgEditStudent(java.awt.Frame parent, boolean modal, StudentModel studentToEdit) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(parent); 
        
        this.currentStudent = studentToEdit;
        
        loadStudentData();
    }
    
    private void loadStudentData() {
        if (currentStudent == null) {
            JOptionPane.showMessageDialog(this, "Không có dữ liệu sinh viên để tải.");
            this.dispose();
            return;
        }

        txtMaSV.setText(currentStudent.getMaSV());
        txtMaSV.setEditable(false);
        txtHoTen.setText(currentStudent.getHoTen());
        dtpNgaySinh.setDate(currentStudent.getNgaySinh()); 
        txtDienThoai.setText(currentStudent.getDienThoai());
        txtEmail.setText(currentStudent.getEmail());

//        cmbGioiTinh.addItem("Nam");
//        cmbGioiTinh.addItem("Nữ");
//        cmbGioiTinh.addItem("Khác");
        cmbGioiTinh.setSelectedItem(currentStudent.getGioiTinh());

        // Load ComboBox Bậc đào tạo
//        cmbBacDaoTao.addItem("Đại học");
//        cmbBacDaoTao.addItem("Cao đẳng");
//        cmbBacDaoTao.addItem("Sau đại học");
        cmbBacDaoTao.setSelectedItem(currentStudent.getBacDaoTao());

        // LƯU Ý: Logic này (giống C#) không cho phép ĐỔI LỚP
        // Bạn chỉ thêm lớp hiện tại của SV vào
        cmbLopHoc.addItem(currentStudent.getLopHoc());
        cmbLopHoc.setSelectedItem(currentStudent.getLopHoc());
        // (Nếu muốn cho phép đổi lớp, bạn cần gọi ClassService.getAllLop() ở đây)

        // Load ảnh (dùng hàm an toàn)
        if (currentStudent.getAnhDaiDien() != null && !currentStudent.getAnhDaiDien().isEmpty()) {
            String baseDirectory = System.getProperty("user.dir");
            String imagePath = baseDirectory + File.separator + currentStudent.getAnhDaiDien();
            loadStudentImage(imagePath, lblAnhDaiDien);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnDoiAnh = new javax.swing.JButton();
        btnHuy = new javax.swing.JButton();
        btnLuu = new javax.swing.JButton();
        lblAnhDaiDien = new javax.swing.JLabel();
        cmbLopHoc = new javax.swing.JComboBox<>();
        cmbGioiTinh = new javax.swing.JComboBox<>();
        cmbBacDaoTao = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtMaSV = new javax.swing.JTextField();
        txtHoTen = new javax.swing.JTextField();
        dtpNgaySinh = new com.toedter.calendar.JDateChooser();
        txtDienThoai = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        btnDoiAnh.setBackground(new java.awt.Color(94, 148, 255));
        btnDoiAnh.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDoiAnh.setForeground(new java.awt.Color(255, 255, 255));
        btnDoiAnh.setText("Chọn ảnh");
        btnDoiAnh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDoiAnhActionPerformed(evt);
            }
        });

        btnHuy.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnHuy.setText("Hủy");
        btnHuy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHuyActionPerformed(evt);
            }
        });

        btnLuu.setBackground(new java.awt.Color(94, 148, 255));
        btnLuu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLuu.setForeground(new java.awt.Color(255, 255, 255));
        btnLuu.setText("Lưu");
        btnLuu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLuuActionPerformed(evt);
            }
        });

        lblAnhDaiDien.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));

        cmbLopHoc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        cmbGioiTinh.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbGioiTinh.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nam", "Nữ", "Khác" }));

        cmbBacDaoTao.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbBacDaoTao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Cao đẳng ", "Đại học" }));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Mã sinh viên:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Họ tên");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Ngày sinh:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("Giới tính:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("Điện thoại:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setText("Email:");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setText("Lớp học:");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel9.setText("Bậc đào tạo:");

        txtMaSV.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        txtHoTen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        txtDienThoai.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        txtEmail.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lblAnhDaiDien, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(66, 66, 66)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmbGioiTinh, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5)
                            .addComponent(jLabel4)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(txtHoTen)
                            .addComponent(txtMaSV)
                            .addComponent(dtpNgaySinh, javax.swing.GroupLayout.DEFAULT_SIZE, 234, Short.MAX_VALUE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(btnDoiAnh))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnLuu, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(115, 115, 115)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addComponent(btnHuy, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 163, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(cmbBacDaoTao, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtDienThoai, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbLopHoc, javax.swing.GroupLayout.Alignment.LEADING, 0, 226, Short.MAX_VALUE)
                            .addComponent(txtEmail, javax.swing.GroupLayout.Alignment.LEADING))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblAnhDaiDien, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(btnDoiAnh)
                .addGap(200, 200, 200))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMaSV, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtHoTen, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cmbLopHoc, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                    .addComponent(dtpNgaySinh, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cmbBacDaoTao)
                    .addComponent(cmbGioiTinh, javax.swing.GroupLayout.DEFAULT_SIZE, 31, Short.MAX_VALUE))
                .addGap(49, 49, 49)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHuy)
                    .addComponent(btnLuu))
                .addGap(47, 47, 47))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLuuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLuuActionPerformed
        // TODO add your handling code here:
        if (Validator.isTextEmpty(txtHoTen)) {
            JOptionPane.showMessageDialog(this, "Họ tên không được để trống.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (Validator.isDateInvalid(dtpNgaySinh)) {
            JOptionPane.showMessageDialog(this, "Ngày sinh không hợp lệ.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (Validator.isPhoneInvalid(txtDienThoai)) {
             JOptionPane.showMessageDialog(this, "SĐT phải là 10 số, bắt đầu bằng 0.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (Validator.isEmailInvalid(txtEmail)) {
             JOptionPane.showMessageDialog(this, "Email không đúng định dạng.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (Validator.isComboSelected(cmbGioiTinh)) {
             JOptionPane.showMessageDialog(this, "Vui lòng chọn giới tính.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (Validator.isComboSelected(cmbLopHoc)) {
             JOptionPane.showMessageDialog(this, "Vui lòng chọn lớp học.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (Validator.isComboSelected(cmbBacDaoTao)) {
             JOptionPane.showMessageDialog(this, "Vui lòng chọn bậc đào tạo.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // --- 2. IMAGE HANDLING (Tương đương C#) ---
            if (newImagePath != null) {
                // Tương đương AppDomain.CurrentDomain.BaseDirectory
                String baseDirectory = System.getProperty("user.dir");
                // Tương đương Path.Combine
                Path imagesFolder = Paths.get(baseDirectory, "Images");

                if (!Files.exists(imagesFolder)) {
                    Files.createDirectories(imagesFolder); // Tương đương Directory.CreateDirectory
                }

                String extension = getFileExtension(newImagePath);
                String newFileName = currentStudent.getMaSV() + extension;
                Path destPath = imagesFolder.resolve(newFileName); // Tương đương Path.Combine
                Path sourcePath = Paths.get(newImagePath);
                
                // Tương đương File.Copy(..., true)
                Files.copy(sourcePath, destPath, StandardCopyOption.REPLACE_EXISTING);
                
                // Tương đương Path.Combine("Images", newFileName)
                currentStudent.setAnhDaiDien(Paths.get("Images", newFileName).toString());
            }
            
            // --- 3. UPDATE DATA (Tương đương C#) ---
            currentStudent.setHoTen(txtHoTen.getText().trim());
            currentStudent.setNgaySinh(dtpNgaySinh.getDate()); // Lấy java.util.Date
            currentStudent.setGioiTinh(cmbGioiTinh.getSelectedItem().toString());
            currentStudent.setDienThoai(txtDienThoai.getText().trim());
            currentStudent.setEmail(txtEmail.getText().trim());
            currentStudent.setBacDaoTao(cmbBacDaoTao.getSelectedItem().toString());
            // (Nếu bạn cho phép đổi lớp, hãy lấy SelectedValue từ cmbLopHoc)
            
            // --- 4. SERVICE CALL (Tương đương C#) ---
            StudentService service = new StudentService();
            boolean success = service.updateStudent(currentStudent); // Giả sử hàm trả về boolean

            if (success) {
                JOptionPane.showMessageDialog(this, "Cập nhật thông tin thành công!");
                this.updateSuccess = true; // Đặt cờ thành công
                this.dispose(); // Tương đương this.Close()
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật thất bại.");
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi lưu: " + ex.getMessage());
            ex.printStackTrace();
        }
    }//GEN-LAST:event_btnLuuActionPerformed

    private void btnHuyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyActionPerformed
        // TODO add your handling code here:
        this.updateSuccess = false;
        this.dispose(); // Tương đương this.Close()
    }//GEN-LAST:event_btnHuyActionPerformed

    private void btnDoiAnhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDoiAnhActionPerformed
        // TODO add your handling code here:
        JFileChooser fileChooser = new JFileChooser();
        // Tương đương Filter
        fileChooser.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "jpeg", "png", "gif", "bmp"));
        fileChooser.setDialogTitle("Chọn ảnh đại diện");

        // Tương đương ShowDialog() == DialogResult.OK
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                File selectedFile = fileChooser.getSelectedFile();
                newImagePath = selectedFile.getAbsolutePath(); // Tương đương openFileDialog1.FileName

                // Tương đương picAnhDaiDien.Image?.Dispose() (Không cần trong Java)
                
                // Tải ảnh xem trước (Tương đương LoadImageSafely)
                loadStudentImage(newImagePath, lblAnhDaiDien);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi khi tải ảnh: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                newImagePath = null;
            }
        }
    }//GEN-LAST:event_btnDoiAnhActionPerformed
    private void loadStudentImage(String path, javax.swing.JLabel label) {
        try {
            File file = new File(path);
            if (!file.exists()) {
                label.setIcon(null);
                label.setText("Không có ảnh");
                return;
            }
            
            byte[] fileBytes = Files.readAllBytes(file.toPath());
            try (ByteArrayInputStream bis = new ByteArrayInputStream(fileBytes)) {
                BufferedImage img = ImageIO.read(bis); 
                
                Image scaledImg = img.getScaledInstance(label.getWidth(), label.getHeight(), Image.SCALE_SMOOTH);
                
                label.setIcon(new ImageIcon(scaledImg));
                label.setText(""); 
            }
        } catch (IOException ex) {
            System.err.println("Lỗi LoadImageSafely: " + ex.getMessage());
            label.setIcon(null);
            label.setText("Lỗi ảnh");
        }
    }

    private String getFileExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf('.');
        return (dotIndex == -1) ? "" : fileName.substring(dotIndex);
    }

    public boolean isUpdateSuccess() {
        return this.updateSuccess;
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

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Tạo một JFrame (giả) làm cha
                javax.swing.JFrame testParentFrame = new javax.swing.JFrame();
                
                // === ĐÃ BỎ testStudent VÀ THAY BẰNG null ===
                // Khi chạy file này trực tiếp, nó sẽ không có dữ liệu
                // và hàm loadStudentData() sẽ tự động đóng cửa sổ lại.
                // Đây là hành vi đúng khi không có student.
                dlgEditStudent dialog = new dlgEditStudent(testParentFrame, true, null); 
                
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDoiAnh;
    private javax.swing.JButton btnHuy;
    private javax.swing.JButton btnLuu;
    private javax.swing.JComboBox<String> cmbBacDaoTao;
    private javax.swing.JComboBox<String> cmbGioiTinh;
    private javax.swing.JComboBox<String> cmbLopHoc;
    private com.toedter.calendar.JDateChooser dtpNgaySinh;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblAnhDaiDien;
    private javax.swing.JTextField txtDienThoai;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtMaSV;
    // End of variables declaration//GEN-END:variables
}
