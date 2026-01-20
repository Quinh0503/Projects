package services;

import utilities.DatabaseConnector;
import model.TeacherModel;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.swing.table.DefaultTableModel;

public class TeacherService {
    private DatabaseConnector dbConnection = new DatabaseConnector();

    // #region Quỳnh

    public TeacherModel getGiangVienInfo(String maGV) {
        TeacherModel gv = null;
        String sql = "{call sp_GetGiangVienInfo(?)}";

        try (Connection conn = dbConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV);

            try (ResultSet rs = cstmt.executeQuery()) {
                if (rs.next()) {
                    gv = new TeacherModel();
                    // Mapping dữ liệu từ ResultSet vào Model
                    gv.setMaGV(rs.getString("magv"));
                    gv.setHoTen(rs.getString("hotengv"));
                    
                    // Chuyển đổi sql.Date sang LocalDate
                    Date sqlDate = rs.getDate("ngaysinh");
                    if (sqlDate != null) {
                        gv.setNgaySinh(sqlDate.toLocalDate());
                    }
                    
                    gv.setGioiTinh(rs.getString("gioitinh"));
                    gv.setEmail(rs.getString("email"));
                    gv.setSoDienThoai(rs.getString("sdt"));
                    gv.setAnhDaiDien(rs.getString("anhdaidien"));
                    gv.setTenBoMon(rs.getString("tenbomon"));
                    
                    // Nếu Model của bạn có thuộc tính Lop (để hiển thị Lớp chủ nhiệm/phụ trách)
                    // gv.setLop(rs.getString("malop")); 
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return gv;
    }

    // --- ĐÃ SỬA HÀM NÀY ĐỂ KHỚP VỚI BIỂU ĐỒ ---
    public List<Map<String, Object>> getThongKeXepLoai(String maGV) {
        List<Map<String, Object>> list = new ArrayList<>();
        String sql = "{call sp_GetThongKeXepLoai(?)}";

        try (Connection conn = dbConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV);

            try (ResultSet rs = cstmt.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> map = new HashMap<>();
                    // Lưu ý: Tên cột trong dấu "" phải khớp với tên cột trả về từ SQL
                    // Thường là "XepLoai" và "SoLuong"
                    map.put("XepLoai", rs.getString("XepLoai"));
                    map.put("SoLuong", rs.getInt("SoLuong"));
                    list.add(map);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    // ------------------------------------------

    public DefaultTableModel getAllBoMon() {
        DefaultTableModel model = new DefaultTableModel();
        String sql = "{call sp_GetAllBoMon}";

        try (Connection conn = dbConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            try (ResultSet rs = cstmt.executeQuery()) {
                ResultSetMetaData metaData = rs.getMetaData();
                int columnCount = metaData.getColumnCount();

                for (int i = 1; i <= columnCount; i++) {
                    model.addColumn(metaData.getColumnName(i));
                }

                while (rs.next()) {
                    Vector<Object> row = new Vector<>();
                    for (int i = 1; i <= columnCount; i++) {
                        row.add(rs.getObject(i));
                    }
                    model.addRow(row);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return model;
    }

    public TeacherModel getGiangVienDetails(String maGV) {
        TeacherModel gv = null;
        String sql = "{call sp_GetGiangVienDetails(?)}";

        try (Connection conn = dbConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV);

            try (ResultSet rs = cstmt.executeQuery()) {
                if (rs.next()) {
                    gv = new TeacherModel();
                    gv.setMaGV(rs.getString("magv"));
                    gv.setHoTen(rs.getString("hotengv"));
                    gv.setGioiTinh(rs.getString("gioitinh"));

                    Date sqlDate = rs.getDate("ngaysinh");
                    if (sqlDate != null) {
                        gv.setNgaySinh(sqlDate.toLocalDate());
                    }

                    gv.setEmail(rs.getString("email"));
                    gv.setSoDienThoai(rs.getString("sdt"));
                    gv.setAnhDaiDien(rs.getString("anhdaidien"));
                    gv.setMaBoMon(rs.getString("mabomon"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return gv;
    }

    public void updateGiangVien(TeacherModel gv) {
        String sql = "{call sp_UpdateGiangVien(?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection conn = dbConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, gv.getMaGV());
            cstmt.setString(2, gv.getHoTen());
            cstmt.setString(3, gv.getGioiTinh());
            
            if (gv.getNgaySinh() != null) {
                cstmt.setDate(4, Date.valueOf(gv.getNgaySinh()));
            } else {
                cstmt.setDate(4, null);
            }

            cstmt.setString(5, gv.getEmail());
            cstmt.setString(6, gv.getSoDienThoai());
            cstmt.setString(7, gv.getAnhDaiDien());
            cstmt.setString(8, gv.getMaBoMon());

            cstmt.executeUpdate();
            System.out.println("Cập nhật thông tin giảng viên thành công: " + gv.getMaGV());

        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Lỗi update giảng viên: " + e.getMessage());
        }
    }

    // #endregion
}