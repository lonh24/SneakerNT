package org.example.SneakerNT.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;
import org.example.SneakerNT.DTO.NhapKhoDTO;
import org.example.SneakerNT.DTO.XuatKhoDTO;
import org.example.SneakerNT.Dao.BienTheDao;
import org.example.SneakerNT.Dao.NhanVienDao;
import org.example.SneakerNT.Dao.PhieuNhapDao;
import org.example.SneakerNT.Dao.PhieuXuatDao;
import org.example.SneakerNT.Entity.NhanVien;
import org.example.SneakerNT.Entity.PhieuXuat;
import org.example.SneakerNT.Service.NhapKhoService;
import org.example.SneakerNT.Service.XuatKhoService;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class XuatKhoCTL {
    @FXML
    private ComboBox<NhanVien> cbNhanVien;

    @FXML
    private Label lblMaPhieuXuat;


    @FXML
    private TextField txtMaBienThe;

    @FXML
    private TextField txtSoLuongXuat;

    @FXML
    private TextField txtGiaXuat;

    @FXML
    private TextArea txtLyDo;

    @FXML
    private Button btnThemVaoPhieu;


    @FXML
    private TableView<XuatKhoDTO> tableXuatKho;

    @FXML
    private TableColumn<XuatKhoDTO, String> colMaBT;

    @FXML
    private TableColumn<XuatKhoDTO, Integer> colSL;

    @FXML
    private TableColumn<XuatKhoDTO, Double> colDonGia;

    @FXML
    private TableColumn<XuatKhoDTO, Double> colThanhTien;

    @FXML
    private TableColumn<XuatKhoDTO, String> colLyDo;

    @FXML
    private Label lblTongTien;

    @FXML
    private Button btnXacNhanXuat;

    @FXML
    private HBox hbXuatKho;

    @FXML
    private VBox vbXuatKho2;

    @FXML
    private VBox vbXuatKho3;

    private ObservableList<XuatKhoDTO> dsXuatKho =  FXCollections.observableArrayList();
    private XuatKhoService xks = new XuatKhoService();

    @FXML
    public void initialize() {
        colMaBT.setCellValueFactory(new PropertyValueFactory<>("maBT"));
        colSL.setCellValueFactory(new PropertyValueFactory<>("sl"));
        colDonGia.setCellValueFactory(new PropertyValueFactory<>("gia"));
        colThanhTien.setCellValueFactory(data -> {
            double tt = data.getValue().getSl() * data.getValue().getGia();
            return new javafx.beans.property.SimpleDoubleProperty(tt).asObject();
        });
        colLyDo.setCellValueFactory(new PropertyValueFactory<>("lydo"));
        tableXuatKho.setItems(dsXuatKho);
        txtMaBienThe.setOnAction(e -> {
            String maBienThe = txtMaBienThe.getText();
            if (!maBienThe.isEmpty()) {
                double gia = BienTheDao.getInstance().getGiaByMaBT(maBienThe);
                if (gia > 0) {
                    txtGiaXuat.setText(String.valueOf(gia));
                    txtSoLuongXuat.requestFocus();
                }else {
                    txtGiaXuat.clear();
                }
            }
        });

        ContextMenu contextMenu = new ContextMenu();
        MenuItem deleteItem = new MenuItem("Xóa");

        deleteItem.setOnAction(e -> handleXoaDong());

        contextMenu.getItems().add(deleteItem);

        tableXuatKho.setContextMenu(contextMenu);

        setupComboBox();

        sinhMaPhieuMoi();

        btnThemVaoPhieu.setOnAction(e -> handleThemDong());
        btnXacNhanXuat.setOnAction(e -> handleXacNhanXuat());
    }
    private void setupComboBox() {
        cbNhanVien.setConverter(new StringConverter<NhanVien>() {
            @Override public String toString(NhanVien nv) { return nv == null ? "" : nv.getMaNV(); }
            @Override public NhanVien fromString(String s) { return null; }
        });
        cbNhanVien.setItems(FXCollections.observableArrayList(NhanVienDao.getInstance().selectAll()));
    }
    private void sinhMaPhieuMoi() {
        String maCu = PhieuXuatDao.getInstance().getNewMaPX();
        if (maCu == null) {
            lblMaPhieuXuat.setText("PX001");
        } else {

            int soMoi = Integer.parseInt(maCu.substring(2)) + 1;
            lblMaPhieuXuat.setText(String.format("PX%03d", soMoi));
        }
    }
    private void handleThemDong(){
        try {
            String maBT = txtMaBienThe.getText();
            int sl = Integer.parseInt(txtSoLuongXuat.getText());
            double gia = Double.parseDouble(txtGiaXuat.getText());
            String lyDo = txtLyDo.getText();

            int toncu = BienTheDao.getInstance().getSLuong(maBT);

            if (sl > toncu) {
                thongBao("Lỗi", "Không đủ hàng! Tồn hiện tại: " + toncu);
                return;
            }

            XuatKhoDTO item = new XuatKhoDTO("", maBT, toncu, gia, sl, lyDo);

            dsXuatKho.add(item);
            tinhTongTien();

            txtMaBienThe.clear();
            txtSoLuongXuat.clear();
            txtGiaXuat.clear();
        }catch (Exception e){
            thongBao("Lỗi", "Nhập lại số lượng");
        }
    }
    private void tinhTongTien() {
        double tong = 0;
        for (XuatKhoDTO item : dsXuatKho) {
            tong += item.getSl() * item.getGia();
        }
        lblTongTien.setText(String.format("%,.0f VNĐ", tong));
    }
    private void handleXacNhanXuat() {
        NhanVien nv = cbNhanVien.getValue();
        PhieuXuat px = new PhieuXuat();
        px.setMaPX(lblMaPhieuXuat.getText());
        px.setNgayXuat(new Date());
        px.setLyDo(txtLyDo.getText());
        px.setTongTien(Double.parseDouble(lblTongTien.getText().replaceAll("[^\\d]", "")));

        List<XuatKhoDTO> list = new ArrayList<>(dsXuatKho);
        if(xks.lapphieuxuat(px, nv.getMaNV(), list)){
            thongBao("Thành công", "Đã lưu phiếu" + px.getMaPX());
            dsXuatKho.clear();
            lblTongTien.setText("0 VNĐ");
            sinhMaPhieuMoi();
        }else {
            thongBao("Thất bại", "Check SQL");
        }
    }
    private void handleXoaDong() {
        XuatKhoDTO selected = tableXuatKho.getSelectionModel().getSelectedItem();

        if (selected != null) {
            dsXuatKho.remove(selected);
            tinhTongTien();
        } else {
            thongBao("Cảnh báo", "Chọn một dòng để xoá");
        }
    }

    private void thongBao(String title, String content) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(content);
        a.show();
    }
}
