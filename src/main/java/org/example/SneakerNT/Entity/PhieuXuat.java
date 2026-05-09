package org.example.SneakerNT.Entity;

import java.util.Date;
import java.util.Objects;

public class PhieuXuat {
    private String MaPX;
    private Date NgayXuat;
    private String LyDo;
    private double TongTien;

    public PhieuXuat(String maPX, Date ngayXuat, String lyDo, double tongTien) {
        MaPX = maPX;
        NgayXuat = ngayXuat;
        LyDo = lyDo;
        TongTien = tongTien;
    }

    public PhieuXuat() {
    }

    public String getMaPX() {
        return MaPX;
    }

    public void setMaPX(String maPX) {
        MaPX = maPX;
    }

    public Date getNgayXuat() {
        return NgayXuat;
    }

    public void setNgayXuat(Date ngayXuat) {
        NgayXuat = ngayXuat;
    }

    public String getLyDo() {
        return LyDo;
    }

    public void setLyDo(String lyDo) {
        LyDo = lyDo;
    }

    public double getTongTien() {
        return TongTien;
    }

    public void setTongTien(double tongTien) {
        TongTien = tongTien;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PhieuXuat phieuXuat = (PhieuXuat) o;
        return Double.compare(TongTien, phieuXuat.TongTien) == 0 && Objects.equals(MaPX, phieuXuat.MaPX) && Objects.equals(NgayXuat, phieuXuat.NgayXuat) && Objects.equals(LyDo, phieuXuat.LyDo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(MaPX, NgayXuat, LyDo, TongTien);
    }

    @Override
    public String toString() {
        return "PhieuXuat{" +
                "MaPX='" + MaPX + '\'' +
                ", NgayXuat='" + NgayXuat + '\'' +
                ", LyDo='" + LyDo + '\'' +
                ", TongTien=" + TongTien +
                '}';
    }
}
