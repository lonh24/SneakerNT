package org.example.SneakerNT.Entity;

import java.util.Objects;

public class SanPham {
    private String MaSP;
    private String TenSP;
    private String ThuongHieu;
    private String ChatLieu;
    private int TonKho;

    public SanPham(){}
    public SanPham(String maSP, String tenSP, String thuongHieu, String chatLieu, int tonKho) {
        MaSP = maSP;
        TenSP = tenSP;
        ThuongHieu = thuongHieu;
        ChatLieu = chatLieu;
        TonKho = tonKho;
    }

    public SanPham(String maSP, String tenSP, String thuongHieu, String chatLieu){
        MaSP = maSP;
        TenSP = tenSP;
        ThuongHieu = thuongHieu;
        ChatLieu = chatLieu;
    }

    public String getMaSP() {
        return MaSP;
    }
    public void setMaSP(String maSP) {
        MaSP = maSP;
    }

    public String getChatLieu() {
        return ChatLieu;
    }

    public void setChatLieu(String chatLieu) {
        ChatLieu = chatLieu;
    }

    public String getTenSP() {
        return TenSP;
    }

    public void setTenSP(String tenSP) {
        TenSP = tenSP;
    }

    public String getThuongHieu() {
        return ThuongHieu;
    }

    public void setThuongHieu(String thuongHieu) {
        ThuongHieu = thuongHieu;
    }

    public int getTonKho() {
        return TonKho;
    }
    public void setTonKho(int tonKho) {
        TonKho = tonKho;
    }

    @Override
    public String toString() {
        return "SanPham{" +
                "MaSP='" + MaSP + '\'' +
                ", TenSP='" + TenSP + '\'' +
                ", ThuongHieu='" + ThuongHieu + '\'' +
                ", ChatLieu='" + ChatLieu + '\'' +
                ", TonKho='" + TonKho + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SanPham sanPham = (SanPham) o;
        return Objects.equals(MaSP, sanPham.MaSP) && Objects.equals(TenSP, sanPham.TenSP) && Objects.equals(TonKho, sanPham.TonKho) && Objects.equals(ThuongHieu, sanPham.ThuongHieu) && Objects.equals(ChatLieu, sanPham.ChatLieu);
    }

    @Override
    public int hashCode() {
        return Objects.hash(MaSP, TenSP, ThuongHieu, ChatLieu, TonKho);
    }
}
