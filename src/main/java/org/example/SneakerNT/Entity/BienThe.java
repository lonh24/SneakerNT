package org.example.SneakerNT.Entity;

import java.util.Objects;

public class BienThe {
        private String maSP;
        private String maBienThe;
        private int size;
        private String mauSac;
        private int soLuong;
        private double giaBan;
        private int dinhMucTon;

        public BienThe() {}

        public BienThe( String maSP, String maBienThe, int size, String mauSac, int soLuong, double giaBan, int dinhMucTon) {
            this.maSP = maSP;
            this.maBienThe = maBienThe;
            this.size = size;
            this.mauSac = mauSac;
            this.soLuong = soLuong;
            this.giaBan = giaBan;
            this.dinhMucTon = dinhMucTon;
        }

    public BienThe(String maBienThe, int size, String mauSac, int soLuong, double giaBan, int dinhMucTon) {
        this.maBienThe = maBienThe;
        this.size = size;
        this.mauSac = mauSac;
        this.soLuong = soLuong;
        this.giaBan = giaBan;
        this.dinhMucTon = dinhMucTon;
    }

    public BienThe(String maBienThe, int size, String mauSac, int soLuong, double giaBan) {
        this.maBienThe = maBienThe;
        this.size = size;
        this.mauSac = mauSac;
        this.soLuong = soLuong;
        this.giaBan = giaBan;
        }

    public String getMaBienThe() {
        return maBienThe;
    }

    public void setMaBienThe(String maBienThe) {
        this.maBienThe = maBienThe;
    }

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public String getMauSac() {
        return mauSac;
    }

    public void setMauSac(String mauSac) {
        this.mauSac = mauSac;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(double giaBan) {
        this.giaBan = giaBan;
    }

    public int getDinhMucTon() {
        return dinhMucTon;
    }

    public void setDinhMucTon(int dinhMucTon) {
        this.dinhMucTon = dinhMucTon;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BienThe bienThe = (BienThe) o;
        return size == bienThe.size && soLuong == bienThe.soLuong && Double.compare(giaBan, bienThe.giaBan) == 0 && dinhMucTon == bienThe.dinhMucTon && Objects.equals(maBienThe, bienThe.maBienThe) && Objects.equals(maSP, bienThe.maSP) && Objects.equals(mauSac, bienThe.mauSac);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maBienThe, maSP, size, mauSac, soLuong, giaBan, dinhMucTon);
    }
}

