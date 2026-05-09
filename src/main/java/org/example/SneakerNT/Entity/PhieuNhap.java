package org.example.SneakerNT.Entity;

import java.util.Date;
import java.util.Objects;

public class PhieuNhap {
    private String MaPN;
    private Date NgayNhap;
    private double TongTien;

    public PhieuNhap(String maPN, Date ngayNhap, double tongTien) {
        MaPN = maPN;
        NgayNhap = ngayNhap;
        TongTien = tongTien;
    }

    public PhieuNhap() {
    }

    public String getMaPN() {
        return MaPN;
    }

    public void setMaPN(String maPN) {
        MaPN = maPN;
    }

    public Date getNgayNhap() {
        return NgayNhap;
    }

    public void setNgayNhap(Date ngayNhap) {
        NgayNhap = ngayNhap;
    }

    public double getTongTien() {
        return TongTien;
    }

    public void setTongTien(double tongTien) {
        TongTien = tongTien;
    }

    @Override
    public String toString() {
        return "PhieuNhap{" +
                "MaPN='" + MaPN + '\'' +
                ", NgayNhap=" + NgayNhap +
                ", TongTien=" + TongTien +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PhieuNhap phieuNhap = (PhieuNhap) o;
        return Double.compare(TongTien, phieuNhap.TongTien) == 0 && Objects.equals(MaPN, phieuNhap.MaPN) && Objects.equals(NgayNhap, phieuNhap.NgayNhap);
    }

    @Override
    public int hashCode() {
        return Objects.hash(MaPN, NgayNhap, TongTien);
    }
}
