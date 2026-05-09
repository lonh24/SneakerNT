package org.example.SneakerNT.Entity;

import java.util.Objects;

public class NhaCungCap {
    private String MaNCC;
    private String TenNCC;
    private String SDT;
    private String DiaChi;
    public NhaCungCap(){}
    public NhaCungCap(String maNCC, String tenNCC, String SDT, String diaChi) {
        MaNCC = maNCC;
        TenNCC = tenNCC;
        this.SDT = SDT;
        DiaChi = diaChi;
    }

    public String getMaNCC() {
        return MaNCC;
    }

    public void setMaNCC(String maNCC) {
        MaNCC = maNCC;
    }

    public String getTenNCC() {
        return TenNCC;
    }

    public void setTenNCC(String tenNCC) {
        TenNCC = tenNCC;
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
    public String toString() {
        return "NhaCungCap{" +
                "MaNCC='" + MaNCC + '\'' +
                ", TenNCC='" + TenNCC + '\'' +
                ", SDT='" + SDT + '\'' +
                ", DiaChi='" + DiaChi + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        NhaCungCap that = (NhaCungCap) o;
        return Objects.equals(MaNCC, that.MaNCC) && Objects.equals(TenNCC, that.TenNCC) && Objects.equals(SDT, that.SDT) && Objects.equals(DiaChi, that.DiaChi);
    }

    @Override
    public int hashCode() {
        return Objects.hash(MaNCC, TenNCC, SDT, DiaChi);
    }
}

