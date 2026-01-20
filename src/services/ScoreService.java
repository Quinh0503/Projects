package services;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import javax.swing.table.DefaultTableModel;

import utilities.DatabaseConnector;

public class ScoreService {
    private DatabaseConnector db = new DatabaseConnector();

    public List<String> getHocKyDaHoc(String maSV) {
        List<String> hocKyList = new ArrayList<>();
        String procedureCall = "{call sp_GetHocKyDaHoc(?)}";

        try (Connection conn = db.getConnection();
             CallableStatement cstmt = conn.prepareCall(procedureCall)) {

            cstmt.setString(1, maSV);

            try (ResultSet rs = cstmt.executeQuery()) {
                while (rs.next()) {
                    // Lấy giá trị từ cột "hocky_nienhoc" (như C#)
                    hocKyList.add(rs.getString("hocky_nienhoc"));
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi khi lấy học kỳ: " + ex.getMessage());
            throw new RuntimeException("Lỗi CSDL: " + ex.getMessage(), ex);
        }
        return hocKyList;
    }

    public DefaultTableModel getBangDiemByHocKy(String maSV, String hocKy) {
        DefaultTableModel model = new DefaultTableModel();
        String procedureCall = "{call sp_GetBangDiemByHocKy(?, ?)}";

        try (Connection conn = db.getConnection();
             CallableStatement cstmt = conn.prepareCall(procedureCall)) {

            cstmt.setString(1, maSV);
            cstmt.setString(2, hocKy);

            try (ResultSet rs = cstmt.executeQuery()) {
                // Tương đương SqlDataAdapter.Fill(dt)
                
                // 1. Thêm cột (Headers)
                ResultSetMetaData metaData = rs.getMetaData();
                int columnCount = metaData.getColumnCount();
                for (int i = 1; i <= columnCount; i++) {
                    model.addColumn(metaData.getColumnName(i));
                }

                // 2. Thêm dòng (Rows)
                while (rs.next()) {
                    Object[] row = new Object[columnCount];
                    for (int i = 1; i <= columnCount; i++) {
                        row[i - 1] = rs.getObject(i);
                    }
                    model.addRow(row);
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi khi lấy bảng điểm: " + ex.getMessage());
            throw new RuntimeException("Lỗi CSDL: " + ex.getMessage(), ex);
        }
        return model;
    }
    // #region Quỳnh (Tiếp theo)

    public List<Map<String, Object>> getKetQua(String maLopHP) {
        String sql = "{call sp_GV_GetKetQua(?)}";
        List<Map<String, Object>> resultList = new ArrayList<>();

        try (Connection conn = db.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maLopHP);

            try (ResultSet rs = cstmt.executeQuery()) {
                // Sử dụng lại hàm helper convertResultSetToList đã viết ở phần trước
                resultList = convertResultSetToList(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultList;
    }

    public List<Map<String, Object>> getBangDiemEditable(String maLopHP) {
        String sql = "{call sp_GV_GetBangDiem_Editable(?)}";
        List<Map<String, Object>> resultList = new ArrayList<>();

        try (Connection conn = db.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, maLopHP);

            try (ResultSet rs = cstmt.executeQuery()) {
                resultList = convertResultSetToList(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultList;
    }

    public void updateDiem(String maLopHP, String maSV, float diemTX, float diemCK) {
        String sql = "{call sp_GV_UpdateDiem(?, ?, ?, ?)}";

        try (Connection conn = db.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            // Gán các tham số theo thứ tự
            cstmt.setString(1, maLopHP);
            cstmt.setString(2, maSV);
            cstmt.setFloat(3, diemTX); // setFloat cho kiểu float/double
            cstmt.setFloat(4, diemCK);

            // Thực thi câu lệnh Update (tương đương ExecuteNonQuery)
            cstmt.executeUpdate();
            
            System.out.println("Cập nhật điểm thành công cho SV: " + maSV);

        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Lỗi khi cập nhật điểm: " + e.getMessage());
        }
    }
    private List<Map<String, Object>> convertResultSetToList(ResultSet rs) throws SQLException {
        List<Map<String, Object>> list = new ArrayList<>();
        if (rs == null) return list;

        ResultSetMetaData md = rs.getMetaData();
        int columns = md.getColumnCount();

        while (rs.next()) {
            Map<String, Object> row = new HashMap<>(columns);
            for (int i = 1; i <= columns; ++i) {
                row.put(md.getColumnLabel(i), rs.getObject(i));
            }
            list.add(row);
        }
        return list;
    }
    // #endregion
}
