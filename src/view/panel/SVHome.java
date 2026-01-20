package view.panel;

import java.awt.Image; 
import java.awt.image.BufferedImage; 
import java.io.File;
import java.io.IOException;
import java.time.format.DateTimeFormatter; 
import java.text.SimpleDateFormat;
import java.util.List;
import javax.imageio.ImageIO; 
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import view.dlgEditStudent;
import model.StudentModel;
import model.SubjectModel;
import services.StudentService;
import services.SubjectService;

public class SVHome extends javax.swing.JPanel {
    private String studentID; 
    private StudentService studentService;
    private SubjectService subjectService;
    private StudentModel loadedStudent; 
    
    public SVHome(String studentID) { 
        initComponents();
        this.studentID = studentID;
        this.studentService = new StudentService();
        this.subjectService = new SubjectService();

        loadThongTinSinhVienVaGPA();
        loadMonHocHienTai();
    }
    private void loadThongTinSinhVienVaGPA() {
        try {
            loadedStudent = studentService.getSinhVienByMaSV(this.studentID); 

            if (loadedStudent != null) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                labIN_MSV.setText(loadedStudent.getMaSV());
                labIN_Hoten.setText(loadedStudent.getHoTen());
                try {
                    if (loadedStudent.getNgaySinh() != null) {
                        // 1. Tạo một formatter kiểu cũ (tương đương "dd/MM/yyyy" của C#)
                        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

                        // 2. Dùng sdf.format() để chuyển java.util.Date thành String
                        labIN_Ngaysinh.setText(sdf.format(loadedStudent.getNgaySinh()));
                    } else {
                        labIN_Ngaysinh.setText("Chưa cập nhật");
                    }
                } catch (Exception e) {
                    labIN_Ngaysinh.setText("Lỗi định dạng"); // Xử lý nếu ngày bị lỗi
                }
                labIN_Gioitinh.setText(loadedStudent.getGioiTinh());
                labIN_Khoahoc.setText(loadedStudent.getKhoa());
                labIN_Lop.setText(loadedStudent.getLopHoc());
                labIN_Nganh.setText(loadedStudent.getChuyenNganh());
                labIN_Bacdaotao.setText(loadedStudent.getBacDaoTao());
                labIN_Email.setText(loadedStudent.getEmail());
                labIN_SDT.setText(loadedStudent.getDienThoai());
                labDiemGPA.setText(String.format("%.1f", loadedStudent.getDiemTB())); 

                loadStudentImage(loadedStudent.getAnhDaiDien());
                
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy thông tin sinh viên.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi tải thông tin sinh viên: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
    private void loadStudentImage(String relativeImagePath) {
        if (relativeImagePath != null && !relativeImagePath.isEmpty()) {
            String baseDirectory = System.getProperty("user.dir"); 
            String imagePath = baseDirectory + File.separator + relativeImagePath;
            
            File imageFile = new File(imagePath);
            if (imageFile.exists()) {
                try {
                    BufferedImage img = ImageIO.read(imageFile);
                    Image scaledImg = img.getScaledInstance(picAnhSV.getWidth(), picAnhSV.getHeight(), Image.SCALE_SMOOTH);
                    picAnhSV.setIcon(new ImageIcon(scaledImg));
                    picAnhSV.setText(""); 
                } catch (IOException e) {
                     System.err.println("Lỗi khi đọc file ảnh: " + imagePath);
                     picAnhSV.setIcon(null);
                     picAnhSV.setText("Lỗi ảnh");
                }
            } else {
                System.err.println("Không tìm thấy file ảnh tại: " + imagePath);
                picAnhSV.setIcon(null);
                picAnhSV.setText("Không có ảnh");
            }
        } else {
            picAnhSV.setIcon(null);
            picAnhSV.setText("Không có ảnh");
        }
    }

    private void loadMonHocHienTai() {
        try {
            List<SubjectModel> monHocList = subjectService.getMonHocByMaSVAndHocKy(this.studentID, "Học kỳ 1 - 2025-2026");

            String[] columnNames = {"Tên học phần", "Số tín"};
            DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                   return false; 
                }
            };

            if (monHocList != null) {
                for (SubjectModel mon : monHocList) {
                    Object[] row = {
                        mon.getTenMon(),
                        mon.getSoTinChi()
                    };
                    tableModel.addRow(row);
                }
            }
            dgvMonHocHienTai.setModel(tableModel);

            dgvMonHocHienTai.getColumnModel().getColumn(0).setPreferredWidth(600); 
            dgvMonHocHienTai.getColumnModel().getColumn(1).setPreferredWidth(100); 
            dgvMonHocHienTai.getColumnModel().getColumn(1).setMaxWidth(100); 
            
//            dgvMonHocHienTai.setRowHeadersVisible(false);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi tải danh sách môn học: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        topPanel = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        picAnhSV = new javax.swing.JLabel();
        labIN_MSV = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        labIN_Hoten = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        labIN_Khoahoc = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        labIN_Gioitinh = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        labIN_SDT = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        labIN_Email = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        labIN_Nganh = new javax.swing.JLabel();
        labIN_Ngaysinh = new javax.swing.JLabel();
        labIN_Lop = new javax.swing.JLabel();
        labIN_Bacdaotao = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        labDiemGPA = new javax.swing.JLabel();
        btnChinhSua = new javax.swing.JButton();
        bottomPanel = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        dgvMonHocHienTai = new javax.swing.JTable();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setMaximumSize(new java.awt.Dimension(800, 550));
        setLayout(new java.awt.BorderLayout());

        topPanel.setBackground(new java.awt.Color(255, 255, 255));
        topPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        topPanel.setPreferredSize(new java.awt.Dimension(794, 240));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(94, 148, 255));
        jLabel3.setText("THÔNG TIN SINH VIÊN");

        picAnhSV.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));

        labIN_MSV.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        labIN_MSV.setText("0000000");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(153, 153, 153));
        jLabel5.setText("MSV");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(153, 153, 153));
        jLabel6.setText("Họ tên");

        labIN_Hoten.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        labIN_Hoten.setText("Nguyễn Văn A");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(153, 153, 153));
        jLabel8.setText("Khoa");

        labIN_Khoahoc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        labIN_Khoahoc.setText("Nguyễn Văn A");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(153, 153, 153));
        jLabel10.setText("Giới tính");

        labIN_Gioitinh.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        labIN_Gioitinh.setText("0000000");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(153, 153, 153));
        jLabel12.setText("Email");

        labIN_SDT.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        labIN_SDT.setText("0000000");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(153, 153, 153));
        jLabel14.setText("Số điện thoại");

        labIN_Email.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        labIN_Email.setText("0000000");

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(153, 153, 153));
        jLabel16.setText("Ngày sinh");

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(153, 153, 153));
        jLabel17.setText("Ngành");

        jLabel18.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(153, 153, 153));
        jLabel18.setText("Lớp");

        jLabel19.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(153, 153, 153));
        jLabel19.setText("Bậc đào tạo");

        labIN_Nganh.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        labIN_Nganh.setText("0000000");

        labIN_Ngaysinh.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        labIN_Ngaysinh.setText("0000000");

        labIN_Lop.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        labIN_Lop.setText("0000000");

        labIN_Bacdaotao.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        labIN_Bacdaotao.setText("0000000");

        jLabel24.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(153, 153, 153));
        jLabel24.setText("Điểm GPA");

        labDiemGPA.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        labDiemGPA.setText("0000000");

        btnChinhSua.setBackground(new java.awt.Color(94, 148, 255));
        btnChinhSua.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnChinhSua.setForeground(new java.awt.Color(255, 255, 255));
        btnChinhSua.setText("Chỉnh sửa");
        btnChinhSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChinhSuaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout topPanelLayout = new javax.swing.GroupLayout(topPanel);
        topPanel.setLayout(topPanelLayout);
        topPanelLayout.setHorizontalGroup(
            topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(topPanelLayout.createSequentialGroup()
                .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(topPanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel3))
                    .addGroup(topPanelLayout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(picAnhSV, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(topPanelLayout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel16)
                            .addComponent(labIN_Hoten, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                            .addComponent(labIN_MSV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(labIN_Ngaysinh, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(topPanelLayout.createSequentialGroup()
                                .addGap(2, 2, 2)
                                .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(labIN_Gioitinh, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel14)
                                    .addComponent(labIN_SDT, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel12))
                                .addGap(4, 4, 4))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, topPanelLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(labIN_Email, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(topPanelLayout.createSequentialGroup()
                                .addGap(4, 4, 4)
                                .addComponent(jLabel17))
                            .addGroup(topPanelLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel8)
                                    .addComponent(labIN_Nganh, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel24)
                                    .addComponent(labDiemGPA, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(topPanelLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(labIN_Khoahoc, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(24, 24, 24)
                        .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel19)
                                .addComponent(labIN_Bacdaotao, javax.swing.GroupLayout.DEFAULT_SIZE, 139, Short.MAX_VALUE)
                                .addComponent(labIN_Lop, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(jLabel18))
                        .addContainerGap(34, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, topPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnChinhSua))))
        );
        topPanelLayout.setVerticalGroup(
            topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(topPanelLayout.createSequentialGroup()
                .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(topPanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(picAnhSV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, topPanelLayout.createSequentialGroup()
                        .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(topPanelLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel18)
                                    .addComponent(jLabel17)))
                            .addGroup(topPanelLayout.createSequentialGroup()
                                .addComponent(btnChinhSua)
                                .addGap(0, 34, Short.MAX_VALUE)))
                        .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(labIN_MSV)
                            .addComponent(labIN_Gioitinh)
                            .addComponent(labIN_Lop)
                            .addComponent(labIN_Nganh))
                        .addGap(18, 18, 18)
                        .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(jLabel19)
                            .addComponent(jLabel14)
                            .addComponent(jLabel8))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(labIN_Hoten)
                            .addComponent(labIN_SDT)
                            .addComponent(labIN_Bacdaotao)
                            .addComponent(labIN_Khoahoc))
                        .addGap(18, 18, 18)
                        .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel16)
                            .addComponent(jLabel12)
                            .addComponent(jLabel24))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labIN_Ngaysinh)
                    .addComponent(labIN_Email)
                    .addComponent(labDiemGPA))
                .addGap(29, 29, 29))
        );

        add(topPanel, java.awt.BorderLayout.PAGE_START);

        bottomPanel.setBackground(new java.awt.Color(255, 255, 255));
        bottomPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(94, 148, 255));
        jLabel4.setText("MÔN HỌC HIỆN TẠI");

        dgvMonHocHienTai.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(dgvMonHocHienTai);

        javax.swing.GroupLayout bottomPanelLayout = new javax.swing.GroupLayout(bottomPanel);
        bottomPanel.setLayout(bottomPanelLayout);
        bottomPanelLayout.setHorizontalGroup(
            bottomPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bottomPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(bottomPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 780, Short.MAX_VALUE)
                    .addGroup(bottomPanelLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        bottomPanelLayout.setVerticalGroup(
            bottomPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bottomPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 266, Short.MAX_VALUE)
                .addContainerGap())
        );

        add(bottomPanel, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnChinhSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChinhSuaActionPerformed
        // TODO add your handling code here:
        if (loadedStudent == null) {
            JOptionPane.showMessageDialog(this, "Chưa tải được thông tin sinh viên.");
            return;
        }
        
        java.awt.Frame parentFrame = (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this);
        
        dlgEditStudent editDialog = new dlgEditStudent(parentFrame, true, loadedStudent);
        editDialog.setVisible(true);

        loadThongTinSinhVienVaGPA();
    }//GEN-LAST:event_btnChinhSuaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bottomPanel;
    private javax.swing.JButton btnChinhSua;
    private javax.swing.JTable dgvMonHocHienTai;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labDiemGPA;
    private javax.swing.JLabel labIN_Bacdaotao;
    private javax.swing.JLabel labIN_Email;
    private javax.swing.JLabel labIN_Gioitinh;
    private javax.swing.JLabel labIN_Hoten;
    private javax.swing.JLabel labIN_Khoahoc;
    private javax.swing.JLabel labIN_Lop;
    private javax.swing.JLabel labIN_MSV;
    private javax.swing.JLabel labIN_Nganh;
    private javax.swing.JLabel labIN_Ngaysinh;
    private javax.swing.JLabel labIN_SDT;
    private javax.swing.JLabel picAnhSV;
    private javax.swing.JPanel topPanel;
    // End of variables declaration//GEN-END:variables
}
