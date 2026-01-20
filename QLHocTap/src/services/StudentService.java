package services;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types; 

import utilities.DatabaseConnector; 
import model.StudentModel;

public class StudentService {
    private DatabaseConnector db = new DatabaseConnector();

    public StudentModel getSinhVienByMaSV(String maSV) {
        StudentModel sv = null;
        String procedureCall = "{call sp_GetSinhVienByMaSV(?)}";

        try (Connection conn = db.getConnection(); 
             CallableStatement cstmt = conn.prepareCall(procedureCall)) {

            cstmt.setString(1, maSV); 

            try (ResultSet reader = cstmt.executeQuery()) { 
                
                if (reader.next()) { 
                    sv = new StudentModel();

                    sv.setMaSV(reader.getString("masv"));
                    sv.setHoTen(reader.getString("hoten"));
                    sv.setNgaySinh(reader.getDate("ngaysinh")); 
                    sv.setGioiTinh(reader.getString("gioitinh"));
                    sv.setKhoa(reader.getString("tenkhoa"));
                    sv.setLopHoc(reader.getString("tenlop"));
                    sv.setMaLop(reader.getString("malop"));
                    sv.setChuyenNganh(reader.getString("tenchuyennganh"));
                    sv.setBacDaoTao(reader.getString("bacdaotao"));
                    sv.setEmail(reader.getString("email"));
                    sv.setDienThoai(reader.getString("dienthoai"));
                    sv.setDiemTB(reader.getDouble("DiemTB"));
                    sv.setAnhDaiDien(reader.getString("anhdaidien"));
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi khi lấy thông tin sinh viên: " + ex.getMessage());
            throw new RuntimeException("Lỗi CSDL: " + ex.getMessage(), ex);
        }
        return sv;
    }

    public boolean updateStudent(StudentModel sv) {
        String procedureCall = "{call dbo.sp_UpdateSinhVien(?, ?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection conn = db.getConnection(); CallableStatement cstmt = conn.prepareCall(procedureCall)) {
            
            cstmt.setString(1, sv.getMaSV());
            cstmt.setString(2, sv.getHoTen());

            cstmt.setDate(3, new java.sql.Date(sv.getNgaySinh().getTime()));
            
            cstmt.setString(4, sv.getGioiTinh());
            cstmt.setString(5, sv.getDienThoai());
            cstmt.setString(6, sv.getEmail());
            cstmt.setString(7, sv.getBacDaoTao());
            cstmt.setString(8, sv.getMaLop());

            if (sv.getAnhDaiDien() == null || sv.getAnhDaiDien().isEmpty()) {
                cstmt.setNull(9, Types.NVARCHAR);
            } else {
                cstmt.setString(9, sv.getAnhDaiDien());
            }

            int rowsAffected = cstmt.executeUpdate(); 

            return rowsAffected > 0;
            
        } catch (SQLException ex) {
            System.err.println("Lỗi khi cập nhật sinh viên: " + ex.getMessage());
            throw new RuntimeException("Lỗi CSDL khi cập nhật: " + ex.getMessage(), ex);
        }
    }
}
