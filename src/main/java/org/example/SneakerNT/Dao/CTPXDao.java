package org.example.SneakerNT.Dao;

import org.example.SneakerNT.DTO.XuatKhoDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Collection;
import java.util.List;

public class CTPXDao {
    private static CTPXDao instance;

    private CTPXDao() {
    }
    public static CTPXDao getInstance() {
        if (instance == null) {
            instance = new CTPXDao();
        }
        return instance;
    }
    public void INSERTCTPX(String maPX, List<XuatKhoDTO> list, Connection conn){
        String sql = "INSERT INTO ChiTietPhieuXuat (MaBienThe, MaPX, SoLuong, GiaXuat) VALUES (?, ?, ?, ?)";
        try(PreparedStatement pst = conn.prepareStatement(sql)) {
            for (XuatKhoDTO item : list) {
                pst.setString(1, item.getMaBT() );
                pst.setString(2, maPX);
                pst.setInt(3, item.getSl());
                pst.setDouble(4, item.getGia());
                pst.addBatch();
            }
            pst.executeBatch();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
