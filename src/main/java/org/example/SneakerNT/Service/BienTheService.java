package org.example.SneakerNT.Service;

import org.example.SneakerNT.Dao.BienTheDao;
import org.example.SneakerNT.Dao.InterfaceDao;
import org.example.SneakerNT.Entity.BienThe;
import org.example.SneakerNT.Entity.SanPham;

import java.util.ArrayList;

public class BienTheService  {
    private  BienTheDao btd = BienTheDao.getInstance();
    public boolean themBienThe(BienThe bt) {
        if (bt.getMaBienThe() == null || bt.getMaBienThe().isBlank()) return false;

        if (btd.selectById(bt.getMaBienThe()) != null) {
            return false;
        }
        return btd.INSERT(bt) > 0;
    }

    public boolean capNhatBienThe(BienThe bt) {
        if (bt.getMaBienThe() == null || bt.getMaBienThe().isBlank()) return false;

        if (btd.selectById(bt.getMaBienThe()) == null) {
            return false;
        }
        return btd.UPDATE(bt) > 0;
    }

    public boolean xoaBienThe(String mabt) {
        if (mabt == null || mabt.isBlank()) return false;

        return btd.DELETE(mabt) > 0;
    }

    public ArrayList<BienThe> timKiemBienThe(String keyword) {
        String cleanKeyword = (keyword == null) ? "" : keyword.trim();

        if (cleanKeyword.isEmpty()) {
            return btd.selectAll();
        }
        return btd.selectByCondition(cleanKeyword);
    }
}
