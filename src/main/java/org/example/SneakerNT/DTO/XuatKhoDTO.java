package org.example.SneakerNT.DTO;

import java.util.Objects;

public class XuatKhoDTO {
    private String maThe;

    @Override
    public String toString() {
        return "XuatKhoDTO{" +
                "maThe='" + maThe + '\'' +
                ", maBT='" + maBT + '\'' +
                ", slTonCu=" + slTonCu +
                ", gia=" + gia +
                ", sl=" + sl +
                ", gia=" + lydo +
                '}';
    }

    public XuatKhoDTO(String maThe, String maBT, int slTonCu, double gia, int sl, String lydo) {
        this.maThe = maThe;
        this.maBT = maBT;
        this.slTonCu = slTonCu;
        this.gia = gia;
        this.sl = sl;
        this.lydo = lydo;
    }

    private String maBT;
    private int slTonCu;
    private double gia;
    private String lydo;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        XuatKhoDTO that = (XuatKhoDTO) o;
        return slTonCu == that.slTonCu && Double.compare(gia, that.gia) == 0 && sl == that.sl && Objects.equals(maThe, that.maThe) && Objects.equals(maBT, that.maBT) && Objects.equals(lydo, that.lydo);
    }

    public XuatKhoDTO() {
    }

    @Override
    public int hashCode() {
        return Objects.hash(maThe, maBT, slTonCu, gia, sl, lydo);
    }

    public String getMaThe() {
        return maThe;
    }

    public void setMaThe(String maThe) {
        this.maThe = maThe;
    }

    public String getMaBT() {
        return maBT;
    }

    public void setMaBT(String maBT) {
        this.maBT = maBT;
    }

    public int getSlTonCu() {
        return slTonCu;
    }

    public void setSlTonCu(int slTonCu) {
        this.slTonCu = slTonCu;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public int getSl() {
        return sl;
    }

    public void setSl(int sl) {
        this.sl = sl;
    }

    private int sl;

    public String getLydo() {
        return lydo;
    }

    public void setLydo(String lydo) {
        this.lydo = lydo;
    }
}
