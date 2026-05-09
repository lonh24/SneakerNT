package org.example.SneakerNT.Service;

import org.example.SneakerNT.Dao.NhaCungCapDao;
import org.example.SneakerNT.Entity.NhaCungCap;
import java.util.ArrayList;

public class NhaCungCapService {
    private NhaCungCapDao nccDao = NhaCungCapDao.getInstance();


    public ArrayList<NhaCungCap> getAll() {
        return nccDao.selectAll();
    }


    public String addNCC(NhaCungCap ncc) {
        if (ncc.getMaNCC() == null || ncc.getMaNCC().trim().isEmpty()) {
            return "Mã Nhà cung cấp không được để trống!";
        }
        if (ncc.getTenNCC() == null || ncc.getTenNCC().trim().isEmpty()) {
            return "Tên Nhà cung cấp không được để trống!";
        }
        int result = nccDao.INSERT(ncc);
        if (result > 0) {
            return "Thêm nhà cung cấp thành công!";
        } else {
            return "Thêm thất bại! Có thể mã NCC đã tồn tại.";
        }
    }
    public String updateNCC(NhaCungCap ncc) {
        int result = nccDao.UPDATE(ncc);
        if (result > 0) {
            return "Cập nhật thông tin thành công!";
        } else {
            return "Cập nhật thất bại!";
        }
    }

    public String deleteNCC(String maNCC) {
        if (maNCC == null || maNCC.isEmpty()) {
            return "Chưa chọn nhà cung cấp để xóa!";
        }

        int result = nccDao.DELETE(maNCC);
        if (result > 0) {
            return "Xóa nhà cung cấp thành công!";
        } else {
            return "Không thể xóa! Nhà cung cấp này đã có dữ liệu giao dịch.";
        }
    }


    public ArrayList<NhaCungCap> searchNCC(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return nccDao.selectAll();
        }
        return nccDao.selectByCondition(keyword.trim());
    }
}