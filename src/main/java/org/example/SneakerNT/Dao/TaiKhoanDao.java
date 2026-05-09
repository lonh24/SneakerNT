package org.example.SneakerNT.Dao;

import org.example.SneakerNT.DataBase.Connect;
import org.example.SneakerNT.Entity.TaiKhoan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TaiKhoanDao {
    private static TaiKhoanDao instance;
    private TaiKhoanDao() {}
    public static TaiKhoanDao getInstance() {
        if (instance == null){
            instance = new TaiKhoanDao();
        }
        return instance;
    }
    public void deleteByMaNV(String maNV, Connection con) throws SQLException {
        String sql = "DELETE FROM TaiKhoan WHERE MaNV = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, maNV);
        ps.executeUpdate();
    }

    public void insert(String user, String maNV, Connection con) throws SQLException {
        String sql = "INSERT INTO TaiKhoan (UserName, PassWord, Role, MaNV) VALUES (?, '123', 'USER', ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, user);
        ps.setString(2, maNV);
        ps.executeUpdate();
    }
    public TaiKhoan checkLogin(String user, String pass) {
        String sql = "SELECT UserName, Role FROM TaiKhoan WHERE UserName = ? AND PassWord = ?";
        try (Connection con = Connect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, user);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new TaiKhoan(rs.getString("UserName"), rs.getString("Role"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }
    public String getRoleByUsername(String username) {
        String sql = "SELECT Role FROM TaiKhoan WHERE UserName = ?";
        try (Connection con = Connect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getString("Role");
        } catch (Exception e) { e.printStackTrace(); }
        return "";
    }
}
