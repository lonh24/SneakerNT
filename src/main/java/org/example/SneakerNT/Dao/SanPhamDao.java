package org.example.SneakerNT.Dao;

import org.example.SneakerNT.DataBase.Connect;
import org.example.SneakerNT.Entity.SanPham;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SanPhamDao implements InterfaceDao<SanPham> {
    private static SanPhamDao instance;
    private SanPhamDao() {}
    public static SanPhamDao getInstance() {
        if (instance == null){
            instance = new SanPhamDao();
        }
        return instance;
    }

    @Override
    public int INSERT(SanPham sanPham) {
        int result = 0;
        try {
            Connection conn = Connect.getConnection();

            String sql = "INSERT INTO SanPham (MaSP, TenSP, ThuongHieu, ChatLieu, TonKho) VALUES (?,?,?,?,?) ";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, sanPham.getMaSP());
            pst.setString(2, sanPham.getTenSP());
            pst.setString(3, sanPham.getThuongHieu());
            pst.setString(4, sanPham.getChatLieu());
            pst.setInt(5, sanPham.getTonKho());

            result = pst.executeUpdate();

            Connect.closeConnection(conn);
            if (result > 0){
                System.out.println("Done");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public int UPDATE(SanPham sanPham) {
        int result = 0;
        try {
            Connection conn = Connect.getConnection();

            String sql = "UPDATE SanPham SET TenSP = ?, ThuongHieu = ?, ChatLieu = ? WHERE MaSP = ?";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, sanPham.getTenSP());
            pst.setString(2, sanPham.getThuongHieu());
            pst.setString(3, sanPham.getChatLieu());
            pst.setString(4, sanPham.getMaSP());

            result = pst.executeUpdate();

            if (result > 0){
                System.out.println("Done");
            }

            Connect.closeConnection(conn);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }

    @Override
    public int DELETE(String MaSP) {
        int result = 0;
        try {
            Connection conn = Connect.getConnection();

            String sql = "DELETE FROM SanPham WHERE MaSP = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, MaSP);
            result = pst.executeUpdate();
            Connect.closeConnection(conn);
            if (result > 0){
                System.out.println("Done");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }

    @Override
    public ArrayList<SanPham> selectAll() {
        ArrayList<SanPham> sanPhams = new ArrayList<>();

        try {
            Connection conn = Connect.getConnection();

            String sql = "SELECT * FROM SanPham";

            PreparedStatement pst = conn.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next()){
                String msp = rs.getString("MaSP");
                String tsp = rs.getString("TenSP");
                String th = rs.getString("ThuongHieu");
                String cl = rs.getString("ChatLieu");
                int tonKho = rs.getInt("TonKho");
                sanPhams.add(new SanPham(msp, tsp, th, cl, tonKho));
            }

            Connect.closeConnection(conn);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return sanPhams;
    }


    @Override
    public SanPham selectById(String MaSP) {
        SanPham result = null;
        if (MaSP == null) return null;

        try {
            Connection conn = Connect.getConnection();
            String sql = "SELECT * FROM SanPham WHERE MaSP LIKE ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1,"%"+MaSP+"%");

            ResultSet rs = pst.executeQuery();
            if (rs.next()){
                String msp = rs.getString("MaSP").trim();
                String tsp = rs.getString("TenSP");
                String th = rs.getString("ThuongHieu");
                String cl = rs.getString("ChatLieu");
                int tonKho = rs.getInt("TonKho");
                result = new SanPham(msp, tsp, th, cl, tonKho);
            }
            Connect.closeConnection(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }
    @Override
    public ArrayList<SanPham> selectByCondition(String condition) {

        ArrayList<SanPham> sanPhams = new ArrayList<>();

        try {
            Connection conn = Connect.getConnection();

            String sql = "SELECT * FROM SanPham WHERE MaSP LIKE ? OR TenSP LIKE ? OR ThuongHieu LIKE ? OR ChatLieu LIKE ?";

            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, "%"+condition+"%");
            pst.setString(2, "%"+condition+"%");
            pst.setString(3, "%"+condition+"%");
            pst.setString(4, "%"+condition+"%");

            ResultSet rs = pst.executeQuery();

            while (rs.next()){
                    String msp = rs.getString("MaSP");
                    String tsp = rs.getString("TenSP");
                    String th = rs.getString("ThuongHieu");
                    String cl = rs.getString("ChatLieu");
                    Integer tonKho = rs.getInt("TonKho");
                    sanPhams.add(new SanPham(msp, tsp, th, cl, tonKho));
            }

            Connect.closeConnection(conn);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sanPhams;
    }
}
