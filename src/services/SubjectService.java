package services;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

import utilities.DatabaseConnector; 
import model.SubjectModel;

public class SubjectService {
    private DatabaseConnector db = new DatabaseConnector();

    public List<SubjectModel> getMonHocByMaSVAndHocKy(String maSV, String hocKy) {
        List<SubjectModel> monHocList = new ArrayList<>(); 
        String procedureCall = "{call sp_GetMonHocByMaSVAndHocKy(?, ?)}";

        try (Connection conn = db.getConnection(); CallableStatement cstmt = conn.prepareCall(procedureCall)) {

            cstmt.setString(1, maSV);
            cstmt.setString(2, hocKy);

            try (ResultSet rs = cstmt.executeQuery()) {

                while (rs.next()) {
                    SubjectModel mon = new SubjectModel();
                    mon.setTenMon(rs.getString("tenmon"));
                    mon.setSoTinChi(rs.getInt("sotinchi"));
                    monHocList.add(mon); 
                }
            }

        } catch (SQLException ex) {
            System.err.println("Lỗi khi lấy môn học: " + ex.getMessage());
            throw new RuntimeException("Lỗi CSDL: " + ex.getMessage(), ex);
        }
        return monHocList; // 5. Trả về List
    }

    public List<SubjectModel> getChuongTrinhKhungBySV(String maSV) {
        List<SubjectModel> monHocList = new ArrayList<>();
        String procedureCall = "{call sp_GetChuongTrinhKhungBySV(?)}";

        try (Connection conn = db.getConnection();
             CallableStatement cstmt = conn.prepareCall(procedureCall)) {

            cstmt.setString(1, maSV);

            try (ResultSet reader = cstmt.executeQuery()) {

                while (reader.next()) {
                    SubjectModel monHoc = new SubjectModel();
                    monHoc.setMaMon(reader.getString("mamon"));
                    monHoc.setTenMon(reader.getString("tenmon"));
                    monHoc.setSoTinChi(reader.getInt("sotinchi"));
                    monHoc.setSoTietLT(reader.getInt("sotiet_lt"));
                    monHoc.setSoTietTH(reader.getInt("sotiet_th"));
                    
                    monHocList.add(monHoc);
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi khi lấy chương trình khung: " + ex.getMessage());
            throw new RuntimeException("Lỗi CSDL: " + ex.getMessage(), ex);
        }
        return monHocList;
    }

    public int getTongTinChiChuongTrinhKhungBySV(String maSV) {
        String procedureCall = "{call sp_GetTongTinChiChuongTrinhKhungBySV(?)}";
        
        try (Connection conn = db.getConnection();
             CallableStatement cstmt = conn.prepareCall(procedureCall)) {

            cstmt.setString(1, maSV);

            try (ResultSet rs = cstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1); 
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi khi lấy tổng tín chỉ: " + ex.getMessage());
            throw new RuntimeException("Lỗi CSDL: " + ex.getMessage(), ex);
        }
        return 0;
    }

    public int getSoTinChiDaDat(String maSV) {
        String procedureCall = "{call sp_GetSoTinChiDaDat(?)}";
        
        try (Connection conn = db.getConnection();
             CallableStatement cstmt = conn.prepareCall(procedureCall)) {

            cstmt.setString(1, maSV);

            try (ResultSet rs = cstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1); 
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi khi lấy tín chỉ đã đạt: " + ex.getMessage());
            throw new RuntimeException("Lỗi CSDL: " + ex.getMessage(), ex);
        }
        return 0;
    }
}
