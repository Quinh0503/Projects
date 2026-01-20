package view;

import com.toedter.calendar.JDateChooser;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.ZoneId;
import java.util.Date;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

import model.TeacherModel;
import model.SubjectModel; // Class hỗ trợ ComboBox (Mã, Tên)
import services.TeacherService;
import utilities.Validator;

public class dlgEditGV extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(dlgEditGV.class.getName());

    private TeacherModel currentTeacher;
    private TeacherService TeacherService;
    private String newImagePath = null;
    private boolean updateSuccess = false;
    
    public dlgEditGV(java.awt.Frame parent, boolean modal, String maGV) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(parent);
        
        this.TeacherService = new TeacherService();
        
        // Load dữ liệu ban đầu
        loadBoMonComboBox();
        loadTeacherData(maGV);
    }
    
    private void loadBoMonComboBox() {
        // Lấy dữ liệu từ Service
        DefaultTableModel dt = TeacherService.getAllBoMon();
        cmbBoMon.removeAllItems();
        
//        if (dt != null) {
//            for (int i = 0; i < dt.getRowCount(); i++) {
//                String MaMon = dt.getValueAt(i, 0).toString();
//                String TenMon = dt.getValueAt(i, 1).toString();
////                cmbBoMon.addItem(new SubjectModel(MaMon, TenMon));
//            }
//        }
    }
    
    private void loadTeacherData(String maGV) {
        // Lấy thông tin chi tiết GV
        this.currentTeacher = TeacherService.getGiangVienDetails(maGV);
        
        if (currentTeacher == null) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy thông tin giảng viên.");
            this.dispose();
            return;
        }
    
        txtMaGV.setText(currentTeacher.getMaGV());
        txtMaGV.setEditable(false); // ReadOnly
        
        txtHoten.setText(currentTeacher.getHoTen());
        
        // Xử lý Date (LocalDate -> java.util.Date cho JDateChooser)
        if (currentTeacher.getNgaySinh() != null) {
            Date date = Date.from(currentTeacher.getNgaySinh().atStartOfDay(ZoneId.systemDefault()).toInstant());
            dtpNgaysinh.setDate(date);
        }
        
        txtEmail.setText(currentTeacher.getEmail());
        txtSDT.setText(currentTeacher.getSoDienThoai());

        // ComboBox Giới tính
        cmbGioitinh.setSelectedItem(currentTeacher.getGioiTinh());
        
        // ComboBox Bộ môn (Chọn item tương ứng với Mã bộ môn)
        setSelectedBoMon(currentTeacher.getMaBoMon());

        // Load ảnh (Dùng đường dẫn tương đối từ thư mục dự án)
        if (currentTeacher.getAnhDaiDien() != null && !currentTeacher.getAnhDaiDien().isEmpty()) {
            // Giả sử đường dẫn trong DB là "Images/GV001.jpg"
            String baseDirectory = System.getProperty("user.dir");
            String imagePath = baseDirectory + File.separator + currentTeacher.getAnhDaiDien();
            loadTeacherImage(imagePath, lblAnhDaiDien);
        }
    }
    
    private void setSelectedBoMon(String maBoMon) {
        for (int i = 0; i < cmbBoMon.getItemCount(); i++) {
            SubjectModel item = cmbBoMon.getItemAt(i);
            if (item.getMaMon().equals(maBoMon)) {
                cmbBoMon.setSelectedIndex(i);
                break;
            }
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        dtpNgaysinh = new com.toedter.calendar.JDateChooser();
        cmbGioitinh = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblAnhDaiDien = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        btnChonAnh = new javax.swing.JButton();
        txtSDT = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtMaGV = new javax.swing.JTextField();
        cmbBoMon = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        btnLuu = new javax.swing.JButton();
        txtHoten = new javax.swing.JTextField();
        btnHuy = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Giới tính: ");

        dtpNgaysinh.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        cmbGioitinh.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbGioitinh.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nữ", "Nam" }));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("Ngày sinh: ");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("Email: ");

        txtEmail.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lblAnhDaiDien.setBackground(new java.awt.Color(204, 204, 204));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setText("Số điện thoại: ");

        btnChonAnh.setBackground(new java.awt.Color(94, 148, 255));
        btnChonAnh.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnChonAnh.setForeground(new java.awt.Color(255, 255, 255));
        btnChonAnh.setText("Chọn ảnh");

        txtSDT.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Mã giảng viên: ");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setText("Bộ môn: ");

        txtMaGV.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        cmbBoMon.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Họ tên: ");

        btnLuu.setBackground(new java.awt.Color(94, 148, 255));
        btnLuu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLuu.setForeground(new java.awt.Color(255, 255, 255));
        btnLuu.setText("Lưu");

        txtHoten.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        btnHuy.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnHuy.setText("Hủy");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(lblAnhDaiDien, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addComponent(btnChonAnh, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(54, 54, 54)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtMaGV)
                    .addComponent(txtHoten)
                    .addComponent(cmbGioitinh, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtEmail)
                    .addComponent(txtSDT)
                    .addComponent(cmbBoMon, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(dtpNgaysinh, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(59, 59, 59))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(109, 109, 109)
                .addComponent(btnLuu, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(87, 87, 87)
                .addComponent(btnHuy, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(75, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtMaGV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblAnhDaiDien, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnChonAnh))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtHoten, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(cmbGioitinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(dtpNgaysinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(33, 33, 33)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txtSDT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(cmbBoMon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 90, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLuu)
                    .addComponent(btnHuy))
                .addGap(34, 34, 34))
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
    
    private void btnLuuActionPerformed(java.awt.event.ActionEvent evt) {                                       
        // --- 1. VALIDATION ---
        if (Validator.isTextEmpty(txtHoten)) {
            JOptionPane.showMessageDialog(this, "Họ tên không được để trống.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (Validator.isDateInvalid(dtpNgaysinh)) {
            JOptionPane.showMessageDialog(this, "Ngày sinh không hợp lệ.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        // Kiểm tra SĐT (nếu có nhập)
        if (!txtSDT.getText().isEmpty() && Validator.isPhoneInvalid(txtSDT)) {
             JOptionPane.showMessageDialog(this, "SĐT phải là 10 số, bắt đầu bằng 0.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        // Kiểm tra Email (nếu có nhập)
        if (!txtEmail.getText().isEmpty() && Validator.isEmailInvalid(txtEmail)) {
             JOptionPane.showMessageDialog(this, "Email không đúng định dạng.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // --- 2. IMAGE HANDLING ---
            if (newImagePath != null) {
                String baseDirectory = System.getProperty("user.dir");
                Path imagesFolder = Paths.get(baseDirectory, "Images");

                if (!Files.exists(imagesFolder)) {
                    Files.createDirectories(imagesFolder);
                }

                String extension = getFileExtension(newImagePath);
                String newFileName = currentTeacher.getMaGV() + extension;
                Path destPath = imagesFolder.resolve(newFileName);
                Path sourcePath = Paths.get(newImagePath);
                
                // Copy và ghi đè
                Files.copy(sourcePath, destPath, StandardCopyOption.REPLACE_EXISTING);
                
                // Lưu đường dẫn tương đối vào model
                currentTeacher.setAnhDaiDien(Paths.get("Images", newFileName).toString());
            }
            
            // --- 3. UPDATE DATA ---
            currentTeacher.setHoTen(txtHoten.getText().trim());
            // Convert java.util.Date -> LocalDate
            if (dtpNgaysinh.getDate() != null) {
                currentTeacher.setNgaySinh(dtpNgaysinh.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
            }
            currentTeacher.setGioiTinh(cmbGioitinh.getSelectedItem().toString());
            currentTeacher.setSoDienThoai(txtSDT.getText().trim());
            currentTeacher.setEmail(txtEmail.getText().trim());
            
            // Lấy mã bộ môn từ ComboBox
            SubjectModel selectedBM = (SubjectModel) cmbBoMon.getSelectedItem();
            if (selectedBM != null) {
                currentTeacher.setMaBoMon(selectedBM.getMaMon());
            }
            
            // --- 4. SERVICE CALL ---
            TeacherService.updateGiangVien(currentTeacher);
            
            JOptionPane.showMessageDialog(this, "Cập nhật thông tin giảng viên thành công!");
            this.updateSuccess = true;
            this.dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi lưu: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
    
    private void btnHuyActionPerformed(java.awt.event.ActionEvent evt) {                                       
        this.updateSuccess = false;
        this.dispose();
    }
    
    private void btnDoiAnhActionPerformed(java.awt.event.ActionEvent evt) {                                          
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "jpeg", "png", "gif", "bmp"));
        fileChooser.setDialogTitle("Chọn ảnh đại diện");

        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                File selectedFile = fileChooser.getSelectedFile();
                newImagePath = selectedFile.getAbsolutePath();
                
                // Hiển thị xem trước
                loadTeacherImage(newImagePath, lblAnhDaiDien);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi khi tải ảnh: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                newImagePath = null;
            }
        }
    }
    
    private void loadTeacherImage(String path, javax.swing.JLabel label) {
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
                
                // Resize ảnh cho vừa khung
                if (img != null) {
                    Image scaledImg = img.getScaledInstance(label.getWidth(), label.getHeight(), Image.SCALE_SMOOTH);
                    label.setIcon(new ImageIcon(scaledImg));
                    label.setText(""); 
                }
            }
        } catch (IOException ex) {
            System.err.println("Lỗi loadTeacherImage: " + ex.getMessage());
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
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                javax.swing.JFrame testParentFrame = new javax.swing.JFrame();
                // Test với mã GV giả định
                dlgEditGV dialog = new dlgEditGV(testParentFrame, true, "TEST_GV"); 
                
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
    private javax.swing.JButton btnChonAnh;
    private javax.swing.JButton btnHuy;
    private javax.swing.JButton btnLuu;
    private javax.swing.JComboBox<model.SubjectModel> cmbBoMon;
    private javax.swing.JComboBox<String> cmbGioitinh;
    private com.toedter.calendar.JDateChooser dtpNgaysinh;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblAnhDaiDien;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtHoten;
    private javax.swing.JTextField txtMaGV;
    private javax.swing.JTextField txtSDT;
    // End of variables declaration//GEN-END:variables
}
