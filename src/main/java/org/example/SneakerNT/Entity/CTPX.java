package org.example.SneakerNT.Entity;

import java.util.Objects;

public class CTPX {
    private int SoLuong;
    private double GiaXuat;

    public CTPX(int soLuong, double giaXuat) {
        SoLuong = soLuong;
        GiaXuat = giaXuat;
    }

    public CTPX() {
    }

    public int getSoLuong() {
        return SoLuong;
    }

    public void setSoLuong(int soLuong) {
        SoLuong = soLuong;
    }

    public double getGiaXuat() {
        return GiaXuat;
    }

    public void setGiaXuat(double giaXuat) {
        GiaXuat = giaXuat;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CTPX ctpx = (CTPX) o;
        return SoLuong == ctpx.SoLuong && Double.compare(GiaXuat, ctpx.GiaXuat) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(SoLuong, GiaXuat);
    }

    @Override
    public String toString() {
        return "CTPX{" +
                "SoLuong=" + SoLuong +
                ", GiaXuat=" + GiaXuat +
                '}';
    }
}

