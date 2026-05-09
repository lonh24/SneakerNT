package org.example.SneakerNT.Entity;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Objects;

public class TheKho {
    private String MaThe;
    private Date NgayGD;
    private String LoaiGD;
    private String MaPhieu;
    private int SoLuongDau;
    private int SoLuongCuoi;
    public TheKho(){}
    public TheKho(String maPhieu, int soLuongCuoi, int soLuongDau, String loaiGD, Date ngayGD, String maThe) {
        MaPhieu = maPhieu;
        SoLuongCuoi = soLuongCuoi;
        SoLuongDau = soLuongDau;
        LoaiGD = loaiGD;
        NgayGD = ngayGD;
        MaThe = maThe;
    }

    public String getMaThe() {
        return MaThe;
    }

    public void setMaThe(String maThe) {
        MaThe = maThe;
    }

    public Date getNgayGD() {
        return NgayGD;
    }

    public void setNgayGD(Date ngayGD) {
        NgayGD = ngayGD;
    }

    public String getLoaiGD() {
        return LoaiGD;
    }

    public void setLoaiGD(String loaiGD) {
        LoaiGD = loaiGD;
    }

    public String getMaPhieu() {
        return MaPhieu;
    }

    public void setMaPhieu(String maPhieu) {
        MaPhieu = maPhieu;
    }

    public int getSoLuongDau() {
        return SoLuongDau;
    }

    public void setSoLuongDau(int soLuongDau) {
        SoLuongDau = soLuongDau;
    }

    public int getSoLuongCuoi() {
        return SoLuongCuoi;
    }

    public void setSoLuongCuoi(int soLuongCuoi) {
        SoLuongCuoi = soLuongCuoi;
    }

    @Override
    public String toString() {
        return "TheKho{" +
                "MaThe='" + MaThe + '\'' +
                ", NgayGD=" + NgayGD +
                ", LoaiGD='" + LoaiGD + '\'' +
                ", MaPhieu='" + MaPhieu + '\'' +
                ", SoLuongDau=" + SoLuongDau +
                ", SoLuongCuoi=" + SoLuongCuoi +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TheKho theKho = (TheKho) o;
        return SoLuongDau == theKho.SoLuongDau && SoLuongCuoi == theKho.SoLuongCuoi && Objects.equals(MaThe, theKho.MaThe) && Objects.equals(NgayGD, theKho.NgayGD) && Objects.equals(LoaiGD, theKho.LoaiGD) && Objects.equals(MaPhieu, theKho.MaPhieu);
    }

    @Override
    public int hashCode() {
        return Objects.hash(MaThe, NgayGD, LoaiGD, MaPhieu, SoLuongDau, SoLuongCuoi);
    }
}
