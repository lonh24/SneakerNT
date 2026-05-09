package org.example.SneakerNT.Dao;

import org.example.SneakerNT.DTO.NhapKhoDTO;
import org.example.SneakerNT.DataBase.Connect;
import org.example.SneakerNT.Entity.PhieuNhap;

import java.sql.*;
import java.util.List;

public class PhieuNhapDao {

    private static PhieuNhapDao instance;

    private PhieuNhapDao() {
    }

    public static PhieuNhapDao getInstance() {
        if (instance == null) {
            instance = new PhieuNhapDao();
        }
        return instance;
    }
    public String getNewMapn(){
        String Mamoi = null;
        String sql = "SELECT TOP 1 MaPN FROM PhieuNhap ORDER BY MaPN DESC ";
        try(Connection conn = Connect.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql);) {
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                Mamoi = rs.getString("MaPN");
            }
            return Mamoi;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void INSERTPN(PhieuNhap pn, String maNcc, String maNv, Connection conn) {
        String sql = "INSERT INTO PhieuNhap (MaPN, MaNV, MaNCC, NgayNhap, TongTien)  VALUES (?,?,?,?,?)";
        try(PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, pn.getMaPN());
            pst.setString(2, maNv);
            pst.setString(3, maNcc);
            pst.setTimestamp(4, new Timestamp(pn.getNgayNhap().getTime()));
            pst.setDouble(5, pn.getTongTien());
            pst.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}