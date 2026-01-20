package model;

import java.time.LocalDate;

public class TeacherModel {
    private String maGV;
    private String hoTen;
    private LocalDate ngaySinh; // Sử dụng LocalDate cho ngày tháng năm (hiện đại hơn Date)
    private String gioiTinh;
    private String email;
    private String soDienThoai;
    private String anhDaiDien;
    private String maBoMon;
    private String tenBoMon;

    // Constructor rỗng (No-args constructor)
    public TeacherModel() {
    }

    // Constructor đầy đủ tham số (All-args constructor)
    public TeacherModel(String maGV, String hoTen, LocalDate ngaySinh, String gioiTinh, 
                        String email, String soDienThoai, String anhDaiDien, 
                        String maBoMon, String tenBoMon) {
        this.maGV = maGV;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.email = email;
        this.soDienThoai = soDienThoai;
        this.anhDaiDien = anhDaiDien;
        this.maBoMon = maBoMon;
        this.tenBoMon = tenBoMon;
    }

    // --- Getters và Setters ---

    public String getMaGV() {
        return maGV;
    }

    public void setMaGV(String maGV) {
        this.maGV = maGV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public LocalDate getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(LocalDate ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public String getAnhDaiDien() {
        return anhDaiDien;
    }

    public void setAnhDaiDien(String anhDaiDien) {
        this.anhDaiDien = anhDaiDien;
    }

    public String getMaBoMon() {
        return maBoMon;
    }

    public void setMaBoMon(String maBoMon) {
        this.maBoMon = maBoMon;
    }

    public String getTenBoMon() {
        return tenBoMon;
    }

    public void setTenBoMon(String tenBoMon) {
        this.tenBoMon = tenBoMon;
    }
}
