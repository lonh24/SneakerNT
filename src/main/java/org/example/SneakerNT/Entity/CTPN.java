package org.example.SneakerNT.Entity;

import java.util.Objects;

public class CTPN {
    private int SoLuong;
    private double GiaNhap;

    public CTPN(double giaNhap, int soLuong) {
        GiaNhap = giaNhap;
        SoLuong = soLuong;
    }
    public CTPN(){}

    public int getSoLuong() {
        return SoLuong;
    }

    public void setSoLuong(int soLuong) {
        SoLuong = soLuong;
    }

    public double getGiaNhap() {
        return GiaNhap;
    }

    public void setGiaNhap(double giaNhap) {
        GiaNhap = giaNhap;
    }

    @Override
    public String toString() {
        return "CTPN{" +
                "SoLuong=" + SoLuong +
                ", GiaNhap=" + GiaNhap +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CTPN ctpn = (CTPN) o;
        return SoLuong == ctpn.SoLuong && Double.compare(GiaNhap, ctpn.GiaNhap) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(SoLuong, GiaNhap);
    }
}
