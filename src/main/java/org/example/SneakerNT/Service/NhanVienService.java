package org.example.SneakerNT.Service;
import org.example.SneakerNT.Dao.NhanVienDao;
import org.example.SneakerNT.Dao.TaiKhoanDao;
import org.example.SneakerNT.DataBase.Connect;
import org.example.SneakerNT.Entity.NhanVien;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NhanVienService {
   private NhanVienDao nvd = NhanVienDao.getInstance();
   private TaiKhoanDao tkd = TaiKhoanDao.getInstance();
    public boolean themNhanVienMoi(NhanVien nv, String userName) {
        Connection con = Connect.getConnection();
        try {
            con.setAutoCommit(false);

            nvd.insertall(nv, con);
            tkd.insert(userName, nv.getMaNV(), con);

            con.commit();
            return true;
        } catch (Exception e) {
            try { con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            return false;
        }
    }
   public boolean capNhatNhanVien(NhanVien nv){
       if(nvd.selectById(nv.getMaNV()) == null){
           return false;
       }
       int result = nvd.UPDATE(nv);
       if(result > 0){
           return true;
       }else {
           return false;
       }
   }
    public boolean xoaNhanVienVaTaiKhoan(String maNV) {
        Connection con = Connect.getConnection();
        try {
            con.setAutoCommit(false);

            tkd.deleteByMaNV(maNV, con);
            nvd.deleteall(maNV, con);

            con.commit();
            return true;
        } catch (Exception e) {
            try { con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            e.printStackTrace();
            return false;
        }
    }
   public ArrayList<NhanVien> timKiemNhanVien(String keyword){
       if (keyword == null || keyword.trim().isEmpty()) {
           return nvd.selectAll();
       }
       return nvd.selectByCondition(keyword);
   }
}
