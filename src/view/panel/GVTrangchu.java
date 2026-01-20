package view.panel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.io.File;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.labels.StandardPieSectionLabelGenerator;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;

import model.TeacherModel;
import services.TeacherService;
import view.dlgEditGV;

public class GVTrangchu extends javax.swing.JPanel {
    
    private String maGV;
    private TeacherService giangVienService;
    private TeacherModel loadedTeacher;
    
    public GVTrangchu(String maGV) {
        initComponents();
        this.maGV = maGV;
        this.giangVienService = new TeacherService();

        loadThongTinGiangVien();
        loadThongKe();
        
    }

    private void loadThongTinGiangVien() {
        try {
            loadedTeacher = giangVienService.getGiangVienInfo(this.maGV);

            if (loadedTeacher != null) {
                // Gán thông tin text
                lblN_MGV.setText(loadedTeacher.getMaGV());
                lblN_TenGV.setText(loadedTeacher.getHoTen());
                lblN_GioiTinh.setText(loadedTeacher.getGioiTinh());
//                lblN_NgaySinh.setText(loadedTeacher.getNgaySinh());
//                labIN_Bomon.setText(loadedTeacher.getTenBoMon());
                lblN_Lop.setText(loadedTeacher.getTenBoMon());
                lblN_Email.setText(loadedTeacher.getEmail());
//                labIN_SDT.setText(loadedTeacher.getSoDienThoai());
                // --- SỬA ĐOẠN NÀY ---
                if (loadedTeacher.getNgaySinh() != null) {
                    // Định dạng ngày tháng năm (dd/MM/yyyy)
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    // Chuyển LocalDate thành String
                    lblN_NgaySinh.setText(loadedTeacher.getNgaySinh().format(formatter));
                } else {
                    lblN_NgaySinh.setText("Chưa cập nhật");
                }
                // Xử lý ảnh đại diện (Logic giống SVHome)
                loadTeacherImage(loadedTeacher.getAnhDaiDien());

            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy thông tin giảng viên.");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải thông tin: " + ex.getMessage());
        }
    }
    
    private void loadTeacherImage(String imagePath) {
        if (imagePath != null && !imagePath.isEmpty()) {
            File f = new File(imagePath);
            // Kiểm tra đường dẫn tuyệt đối hoặc tương đối
            if (!f.exists()) {
                f = new File(System.getProperty("user.dir") + File.separator + imagePath);
            }

            if (f.exists()) {
                ImageIcon icon = new ImageIcon(f.getAbsolutePath());
                Image image = icon.getImage();
                // Resize ảnh
                Image newImg = image.getScaledInstance(lblAvata.getWidth(), lblAvata.getHeight(), Image.SCALE_SMOOTH);
                lblAvata.setIcon(new ImageIcon(newImg));
                lblAvata.setText("");
            } else {
                lblAvata.setIcon(null);
                lblAvata.setText("No Image");
            }
        } else {
            lblAvata.setIcon(null);
            lblAvata.setText("No Image");
        }
    }
    
    private void loadThongKe() {
        // Xóa nội dung cũ của panel chứa biểu đồ
        pnlTienIchTheoDoi.removeAll();
        
        try {
            List<Map<String, Object>> data = giangVienService.getThongKeXepLoai(this.maGV);

            if (data == null || data.isEmpty()) {
                // Nếu không có data thì thôi, không báo lỗi popup để tránh phiền
                return;
            }

            // 1. Tạo Dataset
            DefaultPieDataset dataset = new DefaultPieDataset();
            for (Map<String, Object> row : data) {
                String xepLoai = row.get("XepLoai").toString();
                Number soLuong = (Number) row.get("SoLuong");
                dataset.setValue(xepLoai, soLuong);
            }

            // 2. Tạo Biểu đồ
            JFreeChart chart = ChartFactory.createPieChart(
                    "", // Không cần tiêu đề trong chart vì đã có label ở ngoài panel
                    dataset,
                    true, // Legend
                    true,
                    false
            );

            // 3. Style biểu đồ
            PiePlot plot = (PiePlot) chart.getPlot();
            plot.setLabelGenerator(new StandardPieSectionLabelGenerator("{0} ({2})")); // Hiện %
            plot.setBackgroundPaint(Color.white);
            plot.setOutlineVisible(false); // Bỏ viền chart

            // 4. Đưa vào Panel
            ChartPanel chartPanel = new ChartPanel(chart);
            chartPanel.setPreferredSize(new Dimension(pnlTienIchTheoDoi.getWidth(), pnlTienIchTheoDoi.getHeight()));
            
            pnlTienIchTheoDoi.setLayout(new BorderLayout());
            pnlTienIchTheoDoi.add(chartPanel, BorderLayout.CENTER);
            pnlTienIchTheoDoi.validate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMain = new javax.swing.JPanel();
        pnlThongTinGV = new javax.swing.JPanel();
        lblAvata = new javax.swing.JLabel();
        lblHoTen = new javax.swing.JLabel();
        lblN_TenGV = new javax.swing.JLabel();
        lblNgaySinh = new javax.swing.JLabel();
        lblN_NgaySinh = new javax.swing.JLabel();
        lblLop = new javax.swing.JLabel();
        lblN_Lop = new javax.swing.JLabel();
        lblMGV = new javax.swing.JLabel();
        lblN_MGV = new javax.swing.JLabel();
        lblGioiTinh = new javax.swing.JLabel();
        lblN_GioiTinh = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        lblN_Email = new javax.swing.JLabel();
        btnChinhsua = new javax.swing.JButton();
        pnlTienIchTheoDoi = new javax.swing.JPanel();

        panelMain.setBackground(new java.awt.Color(255, 255, 255));

        pnlThongTinGV.setBackground(new java.awt.Color(255, 255, 255));
        pnlThongTinGV.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông tin giảng viên", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 20))); // NOI18N
        pnlThongTinGV.setName("pnlThongTinGV"); // NOI18N

        lblAvata.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        lblAvata.setName("ptbAvata"); // NOI18N

        lblHoTen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblHoTen.setText("Họ Tên");
        lblHoTen.setName("labHoTen"); // NOI18N

        lblN_TenGV.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblN_TenGV.setText("Trần Minh Anh");

        lblNgaySinh.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNgaySinh.setText("Ngày sinh");

        lblN_NgaySinh.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblN_NgaySinh.setText("06/05/1999");

        lblLop.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblLop.setText("Lớp phụ trách");

        lblN_Lop.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblN_Lop.setText("D18CNPM2");

        lblMGV.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblMGV.setText("MGV");

        lblN_MGV.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblN_MGV.setText("2145612420");

        lblGioiTinh.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblGioiTinh.setText("Giới tính");

        lblN_GioiTinh.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblN_GioiTinh.setText("Nữ");

        lblEmail.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblEmail.setText("Email");

        lblN_Email.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblN_Email.setText("minhanh@gmail.com");

        btnChinhsua.setBackground(new java.awt.Color(51, 153, 255));
        btnChinhsua.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnChinhsua.setForeground(new java.awt.Color(255, 255, 255));
        btnChinhsua.setText("Chỉnh sửa");
        btnChinhsua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChinhsuaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlThongTinGVLayout = new javax.swing.GroupLayout(pnlThongTinGV);
        pnlThongTinGV.setLayout(pnlThongTinGVLayout);
        pnlThongTinGVLayout.setHorizontalGroup(
            pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinGVLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblAvata, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(78, 78, 78)
                .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblN_Lop)
                    .addComponent(lblHoTen)
                    .addComponent(lblNgaySinh)
                    .addComponent(lblN_NgaySinh)
                    .addComponent(lblLop)
                    .addComponent(lblN_TenGV))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 113, Short.MAX_VALUE)
                .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblN_MGV)
                    .addComponent(lblGioiTinh)
                    .addComponent(lblN_GioiTinh)
                    .addComponent(lblEmail)
                    .addComponent(lblN_Email)
                    .addComponent(lblMGV))
                .addGap(49, 49, 49))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlThongTinGVLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnChinhsua)
                .addContainerGap())
        );
        pnlThongTinGVLayout.setVerticalGroup(
            pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlThongTinGVLayout.createSequentialGroup()
                .addComponent(btnChinhsua)
                .addGap(1, 1, 1)
                .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlThongTinGVLayout.createSequentialGroup()
                        .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlThongTinGVLayout.createSequentialGroup()
                                .addComponent(lblMGV)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblN_MGV))
                            .addGroup(pnlThongTinGVLayout.createSequentialGroup()
                                .addComponent(lblHoTen)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblN_TenGV)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNgaySinh)
                            .addComponent(lblGioiTinh))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblN_NgaySinh)
                            .addComponent(lblN_GioiTinh, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblLop)
                            .addComponent(lblEmail)))
                    .addComponent(lblAvata, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlThongTinGVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblN_Lop)
                    .addComponent(lblN_Email))
                .addGap(77, 77, 77))
        );

        pnlTienIchTheoDoi.setBackground(new java.awt.Color(255, 255, 255));
        pnlTienIchTheoDoi.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Tiện ích theo dõi và thống kê", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 20))); // NOI18N

        javax.swing.GroupLayout pnlTienIchTheoDoiLayout = new javax.swing.GroupLayout(pnlTienIchTheoDoi);
        pnlTienIchTheoDoi.setLayout(pnlTienIchTheoDoiLayout);
        pnlTienIchTheoDoiLayout.setHorizontalGroup(
            pnlTienIchTheoDoiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        pnlTienIchTheoDoiLayout.setVerticalGroup(
            pnlTienIchTheoDoiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 188, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout panelMainLayout = new javax.swing.GroupLayout(panelMain);
        panelMain.setLayout(panelMainLayout);
        panelMainLayout.setHorizontalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlThongTinGV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlTienIchTheoDoi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        panelMainLayout.setVerticalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addComponent(pnlThongTinGV, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlTienIchTheoDoi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
            .addGap(0, 450, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(panelMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnChinhsuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChinhsuaActionPerformed
        if (loadedTeacher == null) {
            JOptionPane.showMessageDialog(this, "Chưa tải được thông tin giảng viên.");
            return;
        }

        java.awt.Frame parentFrame = (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this);
        // Giả sử FrmEditTeachers kế thừa JDialog và có constructor tương ứng
//        FrmEditTeachers editDialog = new FrmEditTeachers(parentFrame, true, this.maGV);
//        editDialog.setVisible(true);

        // Load lại sau khi đóng form sửa
        loadThongTinGiangVien();
    }//GEN-LAST:event_btnChinhsuaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnChinhsua;
    private javax.swing.JLabel lblAvata;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblGioiTinh;
    private javax.swing.JLabel lblHoTen;
    private javax.swing.JLabel lblLop;
    private javax.swing.JLabel lblMGV;
    private javax.swing.JLabel lblN_Email;
    private javax.swing.JLabel lblN_GioiTinh;
    private javax.swing.JLabel lblN_Lop;
    private javax.swing.JLabel lblN_MGV;
    private javax.swing.JLabel lblN_NgaySinh;
    private javax.swing.JLabel lblN_TenGV;
    private javax.swing.JLabel lblNgaySinh;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel pnlThongTinGV;
    private javax.swing.JPanel pnlTienIchTheoDoi;
    // End of variables declaration//GEN-END:variables
}
