package org.example.SneakerNT.Service;

import org.example.SneakerNT.DTO.XuatKhoDTO;
import org.example.SneakerNT.Dao.BienTheDao;
import org.example.SneakerNT.Dao.CTPXDao;
import org.example.SneakerNT.Dao.PhieuXuatDao;
import org.example.SneakerNT.Dao.TheKhoDao;
import org.example.SneakerNT.DataBase.Connect;
import org.example.SneakerNT.Entity.PhieuXuat;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class XuatKhoService {
    private PhieuXuatDao pxd = PhieuXuatDao.getInstance();
    private CTPXDao ctpxd = CTPXDao.getInstance();
    private TheKhoDao tkd = TheKhoDao.getInstance();
    private BienTheDao btd = BienTheDao.getInstance();
    public boolean lapphieuxuat(PhieuXuat px, String manv, List<XuatKhoDTO> list) {
        Connection conn = null;
        try {
            conn = Connect.getConnection();
            conn.setAutoCommit(false);
            pxd.INSERTPX(px, manv, conn);
            ctpxd.INSERTCTPX(px.getMaPX(), list, conn);
            btd.UPDATESOLUONGX(list,  conn);
            tkd.insertTheKhoxuat(px, list, conn);

            conn.commit();
            return true;
        } catch (SQLException e) {
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
            e.printStackTrace();
            return false;
        }
        finally {
            if (conn != null) {
                try { conn.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }
}
