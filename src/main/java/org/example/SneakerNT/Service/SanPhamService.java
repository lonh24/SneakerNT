package org.example.SneakerNT.Service;

import org.example.SneakerNT.Dao.SanPhamDao;
import org.example.SneakerNT.Entity.NhanVien;
import org.example.SneakerNT.Entity.SanPham;

import java.util.ArrayList;

public class SanPhamService {
    private SanPhamDao spd = SanPhamDao.getInstance();

    public boolean themSanPham(SanPham sp) {
        if (sp.getMaSP() == null || sp.getMaSP().isBlank()) return false;
        if (sp.getTenSP() == null || sp.getTenSP().isBlank()) return false;

        if (spd.selectById(sp.getMaSP()) != null) {
            return false;
        }
        return spd.INSERT(sp) > 0;
    }

    public boolean capNhatSanPham(SanPham sp) {
        if (sp.getMaSP() == null || sp.getMaSP().isBlank()) return false;

        if (spd.selectById(sp.getMaSP()) == null) {
            return false;
        }
        return spd.UPDATE(sp) > 0;
    }

    public boolean xoaSanPham(String masp) {
        if (masp == null || masp.isBlank()) return false;

        return spd.DELETE(masp) > 0;
    }

    public ArrayList<SanPham> timKiemSanPham(String keyword) {
        String cleanKeyword = (keyword == null) ? "" : keyword.trim();

        if (cleanKeyword.isEmpty()) {
            return spd.selectAll();
        }
        return spd.selectByCondition(cleanKeyword);
    }
}

