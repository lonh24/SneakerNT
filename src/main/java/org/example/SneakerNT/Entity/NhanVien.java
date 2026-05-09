package org.example.SneakerNT.Entity;

import java.util.Objects;

public class NhanVien {
    private String MaNV;
    private String TenNV;
    private String SDT;
    private String DiaChi;

    public NhanVien() {
    }

    public NhanVien(String maNV, String tenNV, String SDT, String diaChi) {
        MaNV = maNV;
        TenNV = tenNV;
        this.SDT = SDT;
        DiaChi = diaChi;
    }

    public String getMaNV() {
        return MaNV;
    }

    public void setMaNV(String maNV) {
        MaNV = maNV;
    }

    public String getTenNV() {
        return TenNV;
    }

    public void setTenNV(String tenNV) {
        TenNV = tenNV;
    }

    public String getSDT() {
        return SDT;
    }

    public void setSDT(String SDT) {
        this.SDT = SDT;
    }

    public String getDiaChi() {
        return DiaChi;
    }

    public void setDiaChi(String diaChi) {
        DiaChi = diaChi;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        NhanVien nhanVien = (NhanVien) o;
        return Objects.equals(MaNV, nhanVien.MaNV) && Objects.equals(TenNV, nhanVien.TenNV) && Objects.equals(SDT, nhanVien.SDT) && Objects.equals(DiaChi, nhanVien.DiaChi);
    }

    @Override
    public int hashCode() {
        return Objects.hash(MaNV, TenNV, SDT, DiaChi);
    }

    @Override
    public String toString() {
        return "NhanVien{" +
                "MaNV='" + MaNV + '\'' +
                ", TenNV='" + TenNV + '\'' +
                ", SDT='" + SDT + '\'' +
                ", DiaChi='" + DiaChi + '\'' +
                '}';
    }
}
