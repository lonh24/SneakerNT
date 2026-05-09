package org.example.SneakerNT.DTO;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Objects;

public class TheKhoDTO {
    private String MaThe;
    private String MaBienThe;
    private Timestamp NgayGD;
    private String LoaiGD;
    private String MaPhieu;
    private int SoLuongDau;
    private int SoLuongCuoi;

    public TheKhoDTO(String maThe, String maBienThe, Timestamp ngayGD, String loaiGD, String maPhieu, int soLuongDau, int soLuongCuoi) {
        MaThe = maThe;
        MaBienThe = maBienThe;
        NgayGD = ngayGD;
        LoaiGD = loaiGD;
        MaPhieu = maPhieu;
        SoLuongDau = soLuongDau;
        SoLuongCuoi = soLuongCuoi;
    }

    @Override
    public String toString() {
        return "TheKhoDTO{" +
                "MaThe='" + MaThe + '\'' +
                ", MaBienThe='" + MaBienThe + '\'' +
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
        TheKhoDTO theKhoDTO = (TheKhoDTO) o;
        return SoLuongDau == theKhoDTO.SoLuongDau && SoLuongCuoi == theKhoDTO.SoLuongCuoi && Objects.equals(MaThe, theKhoDTO.MaThe) && Objects.equals(MaBienThe, theKhoDTO.MaBienThe) && Objects.equals(NgayGD, theKhoDTO.NgayGD) && Objects.equals(LoaiGD, theKhoDTO.LoaiGD) && Objects.equals(MaPhieu, theKhoDTO.MaPhieu);
    }

    @Override
    public int hashCode() {
        return Objects.hash(MaThe, MaBienThe, NgayGD, LoaiGD, MaPhieu, SoLuongDau, SoLuongCuoi);
    }

    public String getMaThe() {
        return MaThe;
    }

    public void setMaThe(String maThe) {
        MaThe = maThe;
    }

    public String getMaBienThe() {
        return MaBienThe;
    }

    public void setMaBienThe(String maBienThe) {
        MaBienThe = maBienThe;
    }

    public Timestamp getNgayGD() {
        return NgayGD;
    }

    public void setNgayGD(Timestamp ngayGD) {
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
}
