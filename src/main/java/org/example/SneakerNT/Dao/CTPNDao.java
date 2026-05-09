package org.example.SneakerNT.Dao;

import org.example.SneakerNT.DTO.NhapKhoDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class CTPNDao {
    private static CTPNDao instance;

    private CTPNDao() {
    }

    public static CTPNDao getInstance() {
        if (instance == null) {
            instance = new CTPNDao();
        }
        return instance;
    }
    public void INSERTCTPN(String maPn, List<NhapKhoDTO> list, Connection conn ) {
        String sql = "INSERT INTO ChiTietPhieuNhap (MaBienThe, MaPN, SoLuong, GiaNhap) VALUES (?, ?, ?, ?)";
        try(PreparedStatement pst = conn.prepareStatement(sql)) {
            for(NhapKhoDTO item : list) {
                pst.setString(1, item.getMaBT());
                pst.setString(2, maPn);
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
