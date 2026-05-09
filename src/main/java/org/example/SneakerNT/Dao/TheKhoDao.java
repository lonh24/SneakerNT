package org.example.SneakerNT.Dao;

import org.example.SneakerNT.DTO.NhapKhoDTO;
import org.example.SneakerNT.DTO.TheKhoDTO;
import org.example.SneakerNT.DTO.XuatKhoDTO;
import org.example.SneakerNT.DataBase.Connect;
import org.example.SneakerNT.Entity.PhieuNhap;
import org.example.SneakerNT.Entity.PhieuXuat;
import org.example.SneakerNT.Entity.TheKho;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TheKhoDao implements InterfaceDao<TheKhoDTO> {
    private static TheKhoDao instance;

    private TheKhoDao() {
    }

    public static TheKhoDao getInstance() {
        if (instance == null) {
            instance = new TheKhoDao();
        }
        return instance;
    }
    public void insertTheKhonhap(PhieuNhap pn, List<NhapKhoDTO> list, Connection conn) throws SQLException {
        String sql = "INSERT INTO TheKho (MaBienThe, NgayGD, LoaiGD, MaPhieu, SoLuongDau, SoLuongCuoi) " +
                     "VALUES (?, ?, N'Nhập hàng', ?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            Timestamp ngaygd = new Timestamp(pn.getNgayNhap().getTime());
            for (NhapKhoDTO item : list) {
                pst.setString(1, item.getMaBT());
                pst.setTimestamp(2, ngaygd);
                pst.setString(3, pn.getMaPN());
                pst.setInt(4, item.getSlTonCu());
                pst.setInt(5, item.getSlTonCu() + item.getSl());
                pst.addBatch();
            }
            pst.executeBatch();
        }
    }
    public void insertTheKhoxuat(PhieuXuat px, List<XuatKhoDTO> list, Connection conn) throws SQLException {
        String sql = "INSERT INTO TheKho (MaBienThe, NgayGD, LoaiGD, MaPhieu, SoLuongDau, SoLuongCuoi) " +
                "VALUES (?, ?, N'Xuất Hàng', ?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            Timestamp ngaygd = new Timestamp(px.getNgayXuat().getTime());
            for (XuatKhoDTO item : list) {
                pst.setString(1, item.getMaBT());
                pst.setTimestamp(2, ngaygd);
                pst.setString(3, px.getMaPX());
                pst.setInt(4, item.getSlTonCu());
                pst.setInt(5, item.getSlTonCu()  - item.getSl());
                pst.addBatch();
            }
            pst.executeBatch();
        }
    }


    @Override
    public int INSERT(TheKhoDTO theKhoDTO) {
        return 0;
    }

    @Override
    public int UPDATE(TheKhoDTO theKhoDTO) {
        return 0;
    }

    @Override
    public int DELETE(String id) {
        return 0;
    }

    @Override
    public ArrayList<TheKhoDTO> selectAll() {
        ArrayList<TheKhoDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM TheKho";
        try(Connection conn = Connect.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql);) {
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    TheKhoDTO tkdto = new TheKhoDTO(rs.getString("MaThe"),
                            rs.getString("MaBienThe"),
                            rs.getTimestamp("NgayGD"),
                            rs.getString("LoaiGD"),
                            rs.getString("MaPhieu"),
                            rs.getInt("SoLuongDau"),
                            rs.getInt("SoLuongCuoi"));
                    list.add(tkdto);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    @Override
    public TheKhoDTO selectById(String id) {
        return null;
    }

    @Override
    public ArrayList<TheKhoDTO> selectByCondition(String condition) {
        ArrayList<TheKhoDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM TheKho WHERE MaBienThe Like ?";
        try(Connection conn = Connect.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);) {
            pst.setString(1, "%"+condition+"%");
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    TheKhoDTO tkdto = new TheKhoDTO(rs.getString("MaThe"),
                            rs.getString("MaBienThe"),
                            rs.getTimestamp("NgayGD"),
                            rs.getString("LoaiGD"),
                            rs.getString("MaPhieu"),
                            rs.getInt("SoLuongDau"),
                            rs.getInt("SoLuongCuoi"));
                    list.add(tkdto);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }
}
