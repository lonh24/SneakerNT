package org.example.SneakerNT.Dao;

import org.example.SneakerNT.DataBase.Connect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

public class BaoCaoDao {
    private static BaoCaoDao instance;
    private BaoCaoDao(){
    }
    public static BaoCaoDao getInstance(){
        if(instance == null){
            instance = new BaoCaoDao();
        }
        return instance;
    }
    public int getTongTSoLuong(){
        String sql = "SELECT SUM(TonKho) FROM SanPham";
        try(Connection conn = Connect.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);) {
            try (ResultSet rs = pst.executeQuery()) {

                if(rs.next()){
                    return rs.getInt(1);
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }
    public double getTongDoanhThu() {
        String sql = "SELECT SUM(TongTien) FROM PhieuXuat";
        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }
    public int getTongDonHang() {
        String sql = "SELECT COUNT(MaPX) FROM PhieuXuat";
        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    public Map<String, Integer> getThongKeTonKhoTheoSize() {
        Map<String, Integer> data = new LinkedHashMap<>();
        String sql = "SELECT Size, SUM(SoLuong) as TongTon " +
                "FROM BienThe " +
                "GROUP BY Size " +
                "ORDER BY Size ASC";

        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                data.put(rs.getString("Size"), rs.getInt("TongTon"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }

}

