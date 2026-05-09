package org.example.SneakerNT.Dao;

import org.example.SneakerNT.DataBase.Connect;
import org.example.SneakerNT.Entity.PhieuXuat;

import java.sql.*;

public class PhieuXuatDao {
    private static PhieuXuatDao instance;

    private PhieuXuatDao() {
    }

    public static PhieuXuatDao getInstance() {
        if (instance == null) {
            instance = new PhieuXuatDao();
        }
        return instance;
    }
    public String getNewMaPX() {
        String mamoi = null;
        String sql = "SELECT TOP 1 MaPX FROM PhieuXuat ORDER BY MaPX DESC ";
        try(Connection conn = Connect.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);) {
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                mamoi = rs.getString("MaPX");
            }
            return mamoi;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void INSERTPX(PhieuXuat px, String maNV, Connection conn) {
        String sql = "INSERT INTO PhieuXuat(MaPX, MaNV, NgayXuat, LyDo, TongTien) VALUES(?,?,?,?,?)";
        try(PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, px.getMaPX());
            pst.setString(2, maNV);
            pst.setTimestamp(3, new Timestamp(px.getNgayXuat().getTime()));
            pst.setString(4, px.getLyDo());
            pst.setDouble(5, px.getTongTien());
            pst.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
