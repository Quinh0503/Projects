package services;

import utilities.DatabaseConnector;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
        
public class ClassService {
    private DatabaseConnector dbConnection = new DatabaseConnector();

    // --- Helper Method: Chuyển ResultSet thành List (Thay thế DataTable) ---
    private List<Map<String, Object>> convertResultSetToList(ResultSet rs) throws SQLException {
        ResultSetMetaData md = rs.getMetaData();
        int columns = md.getColumnCount();
        List<Map<String, Object>> list = new ArrayList<>();

        while (rs.next()) {
            Map<String, Object> row = new HashMap<>(columns);
            for (int i = 1; i <= columns; ++i) {
                // Key là tên cột, Value là dữ liệu
                row.put(md.getColumnLabel(i), rs.getObject(i));
            }
            list.add(row);
        }
        return list;
    }

    // #region Quỳnh (Java không có region, dùng comment để phân cách)

    public List<Map<String, Object>> getHocKy(String maGV) {
        String sql = "{call sp_GV_GetHocKy(?)}"; // Cú pháp gọi Stored Procedure
        List<Map<String, Object>> resultList = new ArrayList<>();

        // try-with-resources để tự động đóng kết nối (giống using trong C#)
        try (Connection conn = dbConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV); // Tham số thứ 1

            try (ResultSet rs = cstmt.executeQuery()) {
                resultList = convertResultSetToList(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace(); // Xử lý lỗi
        }
        return resultList;
    }

    public List<Map<String, Object>> getMonHoc(String maGV, String hocKy) {
        String sql = "{call sp_GV_GetMonHoc(?, ?)}";
        List<Map<String, Object>> resultList = new ArrayList<>();

        try (Connection conn = dbConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV);
            cstmt.setString(2, hocKy);

            try (ResultSet rs = cstmt.executeQuery()) {
                resultList = convertResultSetToList(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultList;
    }

    public List<Map<String, Object>> getLopHocPhan(String maGV, String hocKy, String maMonHoc) {
        String sql = "{call sp_GV_GetLopHocPhan(?, ?, ?)}";
        List<Map<String, Object>> resultList = new ArrayList<>();

        try (Connection conn = dbConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV);
            cstmt.setString(2, hocKy);
            cstmt.setString(3, maMonHoc);

            try (ResultSet rs = cstmt.executeQuery()) {
                resultList = convertResultSetToList(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultList;
    }

    public List<Map<String, Object>> getMonHocDaDay(String maGV, String hocKy) {
        String sql = "{call sp_GV_GetMonHocDaDay(?, ?)}";
        List<Map<String, Object>> resultList = new ArrayList<>();

        try (Connection conn = dbConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV);
            cstmt.setString(2, hocKy);

            try (ResultSet rs = cstmt.executeQuery()) {
                resultList = convertResultSetToList(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultList;
    }

    public List<Map<String, Object>> getLopHocPhanByHocKy(String maGV, String hocKy) {
        String sql = "{call sp_GV_GetLopHocPhanByHocKy(?, ?)}";
        List<Map<String, Object>> resultList = new ArrayList<>();

        try (Connection conn = dbConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maGV);
            cstmt.setString(2, hocKy);

            try (ResultSet rs = cstmt.executeQuery()) {
                resultList = convertResultSetToList(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultList;
    }
}
