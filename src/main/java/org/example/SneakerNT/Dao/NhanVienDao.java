package org.example.SneakerNT.Dao;

import org.example.SneakerNT.DataBase.Connect;
import org.example.SneakerNT.Entity.NhanVien;

import java.sql.*;
import java.util.ArrayList;

public class NhanVienDao implements InterfaceDao<NhanVien>{
    private static NhanVienDao instance;

    private NhanVienDao(){}

    public static NhanVienDao getInstance(){
        if(instance==null){
            instance=new NhanVienDao();
        }
        return instance;
    }


    @Override
    public int INSERT(NhanVien t) {
        int result=0;
        try {
            Connection conn = Connect.getConnection();
            //
            String sql ="INSERT INTO NhanVien "+
                    "VALUES (?,?,?,?)";

            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, t.getMaNV());
            pst.setString(2, t.getTenNV());
            pst.setString(3, t.getDiaChi());
            pst.setString(4,t.getSDT());

            //
            result = pst.executeUpdate();
            //
            System.out.println("mày đã làm:" + sql);
            if(result>0){
                System.out.println("đã thực thi: "+sql);
                System.out.println("có"+result+"dong thay đổi");
            }
            //
            Connect.closeConnection(conn);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public int UPDATE(NhanVien t) {
        int result=0;
        try {
            Connection conn = Connect.getConnection();
            //
            String sql = "UPDATE NhanVien " +
                    "SET " +
                    "TenNV = ?, " +
                    "SDT = ?, " +
                    "DiaChi = ? " +
                    "WHERE MaNV = ?";
            //
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, t.getTenNV());
            pst.setString(2, t.getSDT());
            pst.setString(3, t.getDiaChi());
            pst.setString(4, t.getMaNV());
            result = pst.executeUpdate();
            //
            System.out.println("mày đã làm:" + sql);
            if(result>0){
                System.out.println("đã thực thi: "+sql);
                System.out.println("có"+result+"dong thay đổi");
            }
            //
            Connect.closeConnection(conn);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public int DELETE(String maNV) {
        int result=0;
        try {
            Connection conn = Connect.getConnection();
            //
            String sql = "DELETE FROM NhanVien WHERE MaNV = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, maNV);
            //
            result = pst.executeUpdate();
            //
            System.out.println("mày đã làm:" + sql);
            if(result>0){
                System.out.println("đã thực thi: "+sql);
                System.out.println("có"+result+"dong thay đổi");
            }
            //
            Connect.closeConnection(conn);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public ArrayList<NhanVien> selectAll() {
        ArrayList<NhanVien> list = new ArrayList<NhanVien>();
        try {
            Connection conn = Connect.getConnection();
            //
            String sql ="SELECT * FROM NhanVien";
            PreparedStatement pst = conn.prepareStatement(sql);
            //
            ResultSet rs = pst.executeQuery();
            //
            System.out.println("mày đã làm:" + sql);
            while(rs.next()){
                String maNV = rs.getString("MaNV");
                String TenNV = rs.getString("TenNV");
                String SDT = rs.getString("SDT");
                String DiaChi = rs.getString("DiaChi");

                NhanVien nv = new NhanVien(maNV,TenNV,SDT,DiaChi);
                list.add(nv);
            };
            //
            Connect.closeConnection(conn);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public NhanVien selectById(String id) {
        NhanVien result=null;
        try {
            Connection conn = Connect.getConnection();
            String sql ="SELECT * FROM NhanVien WHERE MaNV = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, id);

            //

            ResultSet rs = pst.executeQuery();
            //
            System.out.println("mày đã làm:" + sql);
            while(rs.next()){
                String maNV = rs.getString("MaNV");
                String TenNV = rs.getString("TenNV");
                String SDT = rs.getString("SDT");
                String DiaChi = rs.getString("DiaChi");

               result = new NhanVien(maNV,TenNV,SDT,DiaChi);

            };
            //
            Connect.closeConnection(conn);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public ArrayList<NhanVien> selectByCondition(String condition) {
        ArrayList<NhanVien> result = new ArrayList<NhanVien>();
        try {
            Connection conn = Connect.getConnection();
            //

            String sql ="SELECT * FROM NhanVien WHERE MaNV LIKE ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, "%" + condition + "%");
            //
            ResultSet rs = pst.executeQuery();
            //
            System.out.println("mày đã làm:" + sql);
            while(rs.next()){
                String maNV = rs.getString("MaNV");
                String TenNV = rs.getString("TenNV");
                String SDT = rs.getString("SDT");
                String DiaChi = rs.getString("DiaChi");

                NhanVien nv = new NhanVien(maNV,TenNV,SDT,DiaChi);
                result.add(nv);
            };
            //
            Connect.closeConnection(conn);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }
    public void deleteall(String maNV, Connection conn) throws SQLException {
        String sql = "DELETE FROM NhanVien WHERE MaNV = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maNV);
        ps.executeUpdate();
    }

    public void insertall(NhanVien nv, Connection conn) throws SQLException {
        String sql = "INSERT INTO NhanVien (MaNV, TenNV, DiaChi, SDT) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, nv.getMaNV());
        ps.setString(2, nv.getTenNV());
        ps.setString(3, nv.getDiaChi());
        ps.setString(4, nv.getSDT());
        ps.executeUpdate();
    }
}
