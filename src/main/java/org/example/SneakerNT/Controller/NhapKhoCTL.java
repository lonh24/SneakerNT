package org.example.SneakerNT.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.StringConverter;
import org.example.SneakerNT.DTO.NhapKhoDTO;
import org.example.SneakerNT.Dao.BienTheDao;
import org.example.SneakerNT.Dao.NhaCungCapDao;
import org.example.SneakerNT.Dao.NhanVienDao;
import org.example.SneakerNT.Dao.PhieuNhapDao;
import org.example.SneakerNT.Entity.NhaCungCap;
import org.example.SneakerNT.Entity.NhanVien;
import org.example.SneakerNT.Entity.PhieuNhap;
import org.example.SneakerNT.Service.NhapKhoService;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class NhapKhoCTL {

    @FXML private ComboBox<NhaCungCap> cbNhaCungCap;
    @FXML private ComboBox<NhanVien> cbNhanVien;
    @FXML private Label lblMaPhieu, lblTongTien;
    @FXML private TextField txtMaBienThe, txtSoLuongNhap, txtGiaNhap;

    @FXML private TableView<NhapKhoDTO> tableNhapKho;
    @FXML private TableColumn<NhapKhoDTO, String> colMaBienThe;
    @FXML private TableColumn<NhapKhoDTO, Integer> colSL;
    @FXML private TableColumn<NhapKhoDTO, Double> colDonGia, colThanhTien;

    @FXML private Button btnThemVaoPhieu, btnXacNhanNhap;

    private ObservableList<NhapKhoDTO> dsNhapHang = FXCollections.observableArrayList();
    private NhapKhoService service = new NhapKhoService();

    @FXML
    public void initialize() {
        colMaBienThe.setCellValueFactory(new PropertyValueFactory<>("maBT"));
        colSL.setCellValueFactory(new PropertyValueFactory<>("sl"));
        colDonGia.setCellValueFactory(new PropertyValueFactory<>("gia"));

        colThanhTien.setCellValueFactory(data -> {
            double tt = data.getValue().getSl() * data.getValue().getGia();
            return new javafx.beans.property.SimpleDoubleProperty(tt).asObject();
        });

        tableNhapKho.setItems(dsNhapHang);
        txtMaBienThe.setOnAction(e -> {
            String maBT = txtMaBienThe.getText().trim();
            if (!maBT.isEmpty()) {
                double gia = BienTheDao.getInstance().getGiaByMaBT(maBT);

                if (gia > 0) {
                    txtGiaNhap.setText(String.valueOf(gia));
                    txtSoLuongNhap.requestFocus();
                } else {
                    txtGiaNhap.clear();
                }
            }
        });

        ContextMenu contextMenu = new ContextMenu();
        MenuItem deleteItem = new MenuItem("Xóa");

        deleteItem.setOnAction(e -> handleXoaDong());

        contextMenu.getItems().add(deleteItem);

        tableNhapKho.setContextMenu(contextMenu);

        setupComboBox();

        sinhMaPhieuMoi();

        btnThemVaoPhieu.setOnAction(e -> handleThemDong());
        btnXacNhanNhap.setOnAction(e -> handleXacNhan());

    }

    private void setupComboBox() {
        cbNhaCungCap.setConverter(new StringConverter<NhaCungCap>() {
            @Override public String toString(NhaCungCap n) { return n == null ? "" : n.getTenNCC(); }
            @Override public NhaCungCap fromString(String s) { return null; }
        });

        cbNhanVien.setConverter(new StringConverter<NhanVien>() {
            @Override public String toString(NhanVien nv) { return nv == null ? "" : nv.getTenNV(); }
            @Override public NhanVien fromString(String s) { return null; }
        });

        cbNhaCungCap.setItems(FXCollections.observableArrayList(NhaCungCapDao.getInstance().selectAll()));
        cbNhanVien.setItems(FXCollections.observableArrayList(NhanVienDao.getInstance().selectAll()));
    }

    private void sinhMaPhieuMoi() {
        String maCu = PhieuNhapDao.getInstance().getNewMapn();
        if (maCu == null) {
            lblMaPhieu.setText("PN001");
        } else {

            int soMoi = Integer.parseInt(maCu.substring(2)) + 1;
            lblMaPhieu.setText(String.format("PN%03d", soMoi));
        }
    }

    private void handleThemDong() {
        try {
            String maBT = txtMaBienThe.getText();
            int sl = Integer.parseInt(txtSoLuongNhap.getText());
            double gia = Double.parseDouble(txtGiaNhap.getText());

            int tonHienTai = BienTheDao.getInstance().getSLuong(maBT);

            NhapKhoDTO item = new NhapKhoDTO("", maBT, tonHienTai, gia, sl);

            dsNhapHang.add(item);
            tinhTongTien();


            txtMaBienThe.clear();
            txtSoLuongNhap.clear();
            txtGiaNhap.clear();
        } catch (Exception e) {
            thongBao("Lỗi", "Nhập lại số lượng");
        }
    }

    private void tinhTongTien() {
        double tong = 0;
        for (NhapKhoDTO item : dsNhapHang) {
            tong += item.getSl() * item.getGia();
        }
        lblTongTien.setText(String.format("%,.0f VNĐ", tong));
    }

    private void handleXacNhan() {
        NhaCungCap ncc = cbNhaCungCap.getValue();
        NhanVien nv = cbNhanVien.getValue();

        PhieuNhap pn = new PhieuNhap();
        pn.setMaPN(lblMaPhieu.getText());
        pn.setNgayNhap(new Date());
        pn.setTongTien(Double.parseDouble(lblTongTien.getText().replaceAll("[^\\d]", "")));

        List<NhapKhoDTO> list = new ArrayList<>(dsNhapHang);
        if (service.lapphieunhap(pn, nv.getMaNV(), ncc.getMaNCC(), list)) {
            thongBao("Thành công", "Đã lưu phiếu " + pn.getMaPN());
            dsNhapHang.clear();
            lblTongTien.setText("0 VNĐ");
            sinhMaPhieuMoi();
        } else {
            thongBao("Thất bại", "Check SQL");
        }
    }
    private void thongBao(String title, String content) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(content);
        a.show();
    }
    private void handleXoaDong() {
        NhapKhoDTO selected = tableNhapKho.getSelectionModel().getSelectedItem();

        if (selected != null) {
            dsNhapHang.remove(selected);
            tinhTongTien();
        } else {
            thongBao("Cảnh báo", "Chọn một dòng để xoá");
        }
    }
}