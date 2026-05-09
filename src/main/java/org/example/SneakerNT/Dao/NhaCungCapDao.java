package org.example.SneakerNT.Dao;

import org.example.SneakerNT.DataBase.Connect;
import org.example.SneakerNT.Entity.NhaCungCap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class NhaCungCapDao implements InterfaceDao<NhaCungCap> {
    private static NhaCungCapDao instance;
    private NhaCungCapDao() {}
    public static NhaCungCapDao getInstance() {
        if (instance == null) {
            instance = new NhaCungCapDao();
        }
        return instance;
    }

    public ArrayList<NhaCungCap> selectAll() {
        ArrayList<NhaCungCap> list = new ArrayList<>();
        String sql = "SELECT * FROM NhaCungCap";
        try (Connection c = Connect.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                NhaCungCap ncc = new NhaCungCap(
                        rs.getString("MaNCC"),
                        rs.getString("TenNCC"),
                        rs.getString("SDT"),
                        rs.getString("DiaChi")
                );
                list.add(ncc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public NhaCungCap selectById(String id) {
        return null;
    }

    public int INSERT(NhaCungCap ncc) {
        int ketQua = 0;
        String sql = "INSERT INTO NhaCungCap (MaNCC, TenNCC, SDT, DiaChi) VALUES (?, ?, ?, ?)";
        try (Connection c = Connect.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, ncc.getMaNCC());
            ps.setString(2, ncc.getTenNCC());
            ps.setString(3, ncc.getSDT());
            ps.setString(4, ncc.getDiaChi());
            ketQua = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    public int UPDATE(NhaCungCap ncc) {
        int ketQua = 0;
        String sql = "UPDATE NhaCungCap SET TenNCC = ?, SDT = ?, DiaChi = ? WHERE MaNCC = ?";
        try (Connection c = Connect.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, ncc.getTenNCC());
            ps.setString(2, ncc.getSDT());
            ps.setString(3, ncc.getDiaChi());
            ps.setString(4, ncc.getMaNCC());
            ketQua = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    public int DELETE(String maNCC) {
        int ketQua = 0;
        String sql = "DELETE FROM NhaCungCap WHERE MaNCC = ?";
        try (Connection c = Connect.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, maNCC);
            ketQua = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    public ArrayList<NhaCungCap> selectByCondition(String keyword) {
        ArrayList<NhaCungCap> list = new ArrayList<>();
        String sql = "SELECT * FROM NhaCungCap WHERE MaNCC LIKE ? OR TenNCC LIKE ? OR SDT LIKE ?";
        try (Connection c = Connect.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            String val = "%" + keyword + "%";
            ps.setString(1, val);
            ps.setString(2, val);
            ps.setString(3, val);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new NhaCungCap(
                        rs.getString("MaNCC"),
                        rs.getString("TenNCC"),
                        rs.getString("SDT"),
                        rs.getString("DiaChi")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}