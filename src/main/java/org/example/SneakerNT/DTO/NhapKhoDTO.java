package org.example.SneakerNT.DTO;

import java.util.Objects;

public class NhapKhoDTO {
    private String maThe;
    private String maBT;
    private int slTonCu;
    private double gia;
    private int sl;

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

    public int getSl() {
        return sl;
    }

    public void setSl(int sl) {
        this.sl = sl;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public int getSlTonCu() {
        return slTonCu;
    }

    public void setSlTonCu(int slTonCu) {
        this.slTonCu = slTonCu;
    }

    @Override
    public String toString() {
        return "NhapKhoDTO{" +
                "maThe='" + maThe + '\'' +
                ", maBT='" + maBT + '\'' +
                ", sl=" + sl +
                ", gia=" + gia +
                ", slTonCu=" + slTonCu +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        NhapKhoDTO that = (NhapKhoDTO) o;
        return sl == that.sl && Double.compare(gia, that.gia) == 0 && slTonCu == that.slTonCu && Objects.equals(maThe, that.maThe) && Objects.equals(maBT, that.maBT);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maThe ,maBT, sl, gia, slTonCu);
    }

    public NhapKhoDTO(String maThe ,String maBT, int slTonCu, double gia, int sl) {
        this.maThe = maThe;
        this.maBT = maBT;
        this.slTonCu = slTonCu;
        this.gia = gia;
        this.sl = sl;
    }
}
