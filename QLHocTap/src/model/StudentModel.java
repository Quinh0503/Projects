package model;

import java.util.Date;

public class StudentModel {
    private String maSV;
    private String hoTen;
    private Date ngaySinh; 
    private String gioiTinh;
    private String khoa;
    private String lopHoc;
    private String maLop;
    private String chuyenNganh;
    private String bacDaoTao;
    private String email;
    private String dienThoai;
    private double diemTB; 
    private String anhDaiDien;
    
    private float diemTX;
    private float diemCK;
    private float diemTK;

    public StudentModel() {
    }

    public StudentModel(String maSV, String hoTen, Date ngaySinh, String gioiTinh, String khoa, String lopHoc, String maLop, String chuyenNganh, String bacDaoTao, String email, String dienThoai, double diemTB, String anhDaiDien) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.khoa = khoa;
        this.lopHoc = lopHoc;
        this.maLop = maLop;
        this.chuyenNganh = chuyenNganh;
        this.bacDaoTao = bacDaoTao;
        this.email = email;
        this.dienThoai = dienThoai;
        this.diemTB = diemTB;
        this.anhDaiDien = anhDaiDien;
    }

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public Date getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(Date ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getKhoa() {
        return khoa;
    }

    public void setKhoa(String khoa) {
        this.khoa = khoa;
    }

    public String getLopHoc() {
        return lopHoc;
    }

    public void setLopHoc(String lopHoc) {
        this.lopHoc = lopHoc;
    }

    public String getMaLop() {
        return maLop;
    }

    public void setMaLop(String maLop) {
        this.maLop = maLop;
    }

    public String getChuyenNganh() {
        return chuyenNganh;
    }

    public void setChuyenNganh(String chuyenNganh) {
        this.chuyenNganh = chuyenNganh;
    }

    public String getBacDaoTao() {
        return bacDaoTao;
    }

    public void setBacDaoTao(String bacDaoTao) {
        this.bacDaoTao = bacDaoTao;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDienThoai() {
        return dienThoai;
    }

    public void setDienThoai(String dienThoai) {
        this.dienThoai = dienThoai;
    }

    public double getDiemTB() {
        return diemTB;
    }

    public void setDiemTB(double diemTB) {
        this.diemTB = diemTB;
    }

    public String getAnhDaiDien() {
        return anhDaiDien;
    }

    public void setAnhDaiDien(String anhDaiDien) {
        this.anhDaiDien = anhDaiDien;
    }
    
    public float getDiemTX() { return diemTX; }
    public void setDiemTX(float diemTX) { this.diemTX = diemTX; }
    
    public float getDiemCK() { return diemCK; }
    public void setDiemCK(float diemCK) { this.diemCK = diemCK; }

    public float getDiemTK() { return diemTK; }
    public void setDiemTK(float diemTK) { this.diemTK = diemTK; }
}
