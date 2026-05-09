package org.example.SneakerNT.Dao;

import org.example.SneakerNT.DTO.NhapKhoDTO;
import org.example.SneakerNT.DTO.XuatKhoDTO;
import org.example.SneakerNT.DataBase.Connect;
import org.example.SneakerNT.Entity.BienThe;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BienTheDao implements InterfaceDao<BienThe>{
    private static BienTheDao instance;
    private BienTheDao(){
    }
    public static BienTheDao getInstance(){
        if(instance == null){
            instance = new BienTheDao();
        }
        return instance;
    }

    @Override
    public int INSERT(BienThe bienThe) {
        int result = 0;
        String sql = "INSERT INTO BienThe VALUES(?,?,?,?,?,?,?)";
        try(Connection conn = Connect.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, bienThe.getMaSP());
            pst.setString(2, bienThe.getMaBienThe());
            pst.setInt(3, bienThe.getSize());
            pst.setString(4, bienThe.getMauSac());
            pst.setInt(5, bienThe.getSoLuong());
            pst.setDouble(6, bienThe.getGiaBan());
            pst.setInt(7, bienThe.getDinhMucTon());
            result = pst.executeUpdate();

            if(result > 0){
                System.out.println("Done");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }

    @Override
    public int UPDATE(BienThe bienThe) {
        int result = 0;
        String sql = "UPDATE BienThe SET Size = ?, MauSac = ?, SoLuong = ?, GiaBan = ?, DinhMucTon = ? WHERE MaBienThe = ?";
        try(Connection conn = Connect.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, bienThe.getSize());
            pst.setString(2, bienThe.getMauSac());
            pst.setInt(3, bienThe.getSoLuong());
            pst.setDouble(4, bienThe.getGiaBan());
            pst.setInt(5, bienThe.getDinhMucTon());
            pst.setString(6, bienThe.getMaBienThe());
            result = pst.executeUpdate();
            if(result > 0){
                System.out.println("Done");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public int DELETE(String MaBienThe) {
        int result = 0;
        String sql = "DELETE FROM BienThe WHERE MaBienThe = ?";
        try(Connection conn = Connect.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, MaBienThe);
            result = pst.executeUpdate();
            if(result > 0){
                System.out.println("Done");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public ArrayList<BienThe> selectAll() {
        ArrayList<BienThe> list = new ArrayList<>();
        String sql = "SELECT * FROM BienThe";
        try(Connection conn = Connect.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery()) {

            while(rs.next()){
                String maSP = rs.getString("MaSP");
                String maBienThe = rs.getString("MaBienThe");
                Integer Size = rs.getInt("Size");
                String MauSac = rs.getString("MauSac");
                Integer SoLuong = rs.getInt("SoLuong");
                Double GiaBan = rs.getDouble("GiaBan");
                Integer DinhMucTon = rs.getInt("DinhMucTon");

                BienThe bienThe = new BienThe(maSP, maBienThe, Size, MauSac, SoLuong, GiaBan, DinhMucTon);
                list.add(bienThe);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public BienThe selectById(String MaBienThe) {
        BienThe result = null;
        String sql = "SELECT * FROM BienThe WHERE MaBienThe = ?";
        try (Connection conn = Connect.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, MaBienThe.trim());

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    String maSP = rs.getString("MaSP");
                    String maBT = rs.getString("MaBienThe");
                    int size = rs.getInt("Size");
                    String mau = rs.getString("MauSac");
                    int sl = rs.getInt("SoLuong");
                    double gia = rs.getDouble("GiaBan");
                    int dm = rs.getInt("DinhMucTon");

                    result = new BienThe(maSP, maBT, size, mau, sl, gia, dm);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public ArrayList<BienThe> selectByCondition(String condition) {
        ArrayList<BienThe> list = new ArrayList<>();
        String sql = "SELECT * FROM BienThe WHERE MaBienThe LIKE ? OR MaSP LIKE ? OR Size LIKE ? OR MauSac LIKE ? OR SoLuong LIKE ? OR GiaBan LIKE ?";

        try (Connection conn = Connect.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, "%"+condition+"%" );
            pst.setString(2, "%"+condition+"%");
            pst.setString(3, "%"+condition+"%");
            pst.setString(4, "%"+condition+"%");
            pst.setString(5, "%"+condition+"%");
            pst.setString(6, "%"+condition+"%");

            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    String maSP = rs.getString("MaSP");
                    String maBT = rs.getString("MaBienThe");
                    int size = rs.getInt("Size");
                    String mau = rs.getString("MauSac");
                    int sl = rs.getInt("SoLuong");
                    double gia = rs.getDouble("GiaBan");
                    int dm = rs.getInt("DinhMucTon");

                    list.add(new BienThe( maSP, maBT, size, mau, sl, gia, dm));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public void UPDATESOLUONGN(List<NhapKhoDTO> list, Connection conn) throws SQLException {
        String sql = "UPDATE BienThe SET SoLuong = SoLuong + ? WHERE MaBienThe = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            for (NhapKhoDTO item : list) {
                pst.setInt(1, item.getSl());
                pst.setString(2, item.getMaBT());
                pst.addBatch();
            }
            pst.executeBatch();
        }
    }
    public void UPDATESOLUONGX(List<XuatKhoDTO> list, Connection conn) throws SQLException {
        String sql = "UPDATE BienThe SET SoLuong = SoLuong - ? WHERE MaBienThe = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            for (XuatKhoDTO item : list) {
                pst.setInt(1, item.getSl());
                pst.setString(2, item.getMaBT());
                pst.addBatch();
            }
            pst.executeBatch();
        }
    }
    // Trong BienTheDao.java
    public double getGiaByMaBT(String maBT) {
        String sql = "SELECT GiaBan FROM BienThe WHERE MaBienThe = ?";
        try (Connection con = Connect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maBT);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
    public int getSLuong(String maBT) {
        String sql = "SELECT SoLuong FROM BienThe WHERE MaBienThe = ?";
        try (Connection con = Connect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maBT);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
