package org.example.SneakerNT.Service;

import org.example.SneakerNT.DTO.NhapKhoDTO;
import org.example.SneakerNT.Dao.BienTheDao;
import org.example.SneakerNT.Dao.CTPNDao;
import org.example.SneakerNT.Dao.PhieuNhapDao;
import org.example.SneakerNT.Dao.TheKhoDao;
import org.example.SneakerNT.DataBase.Connect;
import org.example.SneakerNT.Entity.PhieuNhap;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class NhapKhoService {
    private PhieuNhapDao pnd = PhieuNhapDao.getInstance();
    private CTPNDao ctpnd = CTPNDao.getInstance();
    private TheKhoDao tkd = TheKhoDao.getInstance();
    private BienTheDao btd = BienTheDao.getInstance();
    public boolean lapphieunhap(PhieuNhap pn, String manv, String mancc, List<NhapKhoDTO> list) {
        Connection conn = null;
        try {
            conn = Connect.getConnection();
            conn.setAutoCommit(false);

            pnd.INSERTPN(pn, mancc, manv, conn);
            ctpnd.INSERTCTPN(pn.getMaPN(), list, conn);
            btd.UPDATESOLUONGN(list, conn);
            tkd.insertTheKhonhap(pn, list, conn);

            conn.commit();
            return true;
        } catch (Exception e) {
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
            e.printStackTrace();
            return false;
        } finally {
            if (conn != null) {
                try { conn.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }
}
