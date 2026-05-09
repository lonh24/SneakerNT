package org.example.SneakerNT.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.SneakerNT.Entity.NhanVien;
import org.example.SneakerNT.Entity.SanPham;
import org.example.SneakerNT.Service.SanPhamService;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class SanPhamCTL implements Initializable {
    @FXML private TextField txtMaSP;
    @FXML private TextField txtTenSP;
    @FXML private TextField txtThuongHieu;
    @FXML private TextField txtChatLieu;
    @FXML
    private AnchorPane paneMainSP;

    @FXML
    private TextField textTimKiem;
    @FXML
    private Button btnTimKiem, btnThem, btnSua, btnXoa;

    @FXML
    private TableView<SanPham> tvDanhSach;
    @FXML
    private TableColumn<SanPham, String> colMaSP;
    @FXML
    private TableColumn<SanPham, String> colTenSP;
    @FXML
    private TableColumn<SanPham, String> colThuongHieu;
    @FXML
    private TableColumn<SanPham, String> colChatLieu;
    @FXML
    private TableColumn<SanPham, Integer> colTonKho;

    private SanPhamService sps = new SanPhamService();

    private ObservableList<SanPham> listSanPham = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTableView();
        loadData();
        tvDanhSach.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                SanPham spDuocChon = tvDanhSach.getSelectionModel().getSelectedItem();
                if (spDuocChon != null) {
                    chuyenSangBienThe(spDuocChon);
                }
            }
        });
    }
    public void setupTableView() {
        colMaSP.setCellValueFactory(new PropertyValueFactory<>("MaSP"));
        colTenSP.setCellValueFactory(new PropertyValueFactory<>("TenSP"));
        colThuongHieu.setCellValueFactory(new PropertyValueFactory<>("ThuongHieu"));
        colChatLieu.setCellValueFactory(new PropertyValueFactory<>("ChatLieu"));

        colTonKho.setCellValueFactory(new PropertyValueFactory<>("TonKho"));

        tvDanhSach.setItems(listSanPham);
    }
    public void loadData() {
        listSanPham.clear();
        ArrayList<SanPham> data = sps.timKiemSanPham("");
        listSanPham.addAll(data);
    }
    @FXML
    public void handletextTimKiem(ActionEvent event) {
        String keyWord = textTimKiem.getText();

        listSanPham.clear();
        listSanPham.addAll(sps.timKiemSanPham(keyWord));

        if (listSanPham.isEmpty()) {
            showAlert("không thấy gì");
        }
    }
    @FXML
    public void handlebtnTimKiem(ActionEvent event) {
        String keyWord = textTimKiem.getText().trim();

        ArrayList<SanPham> ketQua = sps.timKiemSanPham(keyWord);

        listSanPham.clear();
        listSanPham.addAll(ketQua);
    }
    @FXML
    public void handleThem(ActionEvent event) {
        String maSP = txtMaSP.getText();
        String tenSP = txtTenSP.getText();
        String thuongHieu = txtThuongHieu.getText();
        String chatLieu = txtChatLieu.getText();

        SanPham sp = new SanPham(maSP, tenSP, thuongHieu, chatLieu);

        boolean kq = sps.themSanPham(sp);
        if (kq) {
            loadData();
            clearFields();
        }
        else {
            showAlert("Thêm thất bại");
        }
    }
    @FXML
    public void handleSua(ActionEvent actionEvent) {
        String maSP = txtMaSP.getText() == null ? "" : txtMaSP.getText().trim();
        String tenSP = txtTenSP.getText();
        String thuongHieu = txtThuongHieu.getText();
        String chatLieu = txtChatLieu.getText();

        if (maSP.isEmpty()) {
            showAlert("Vui lòng chọn sản phẩm");
            return;
        }


        SanPham sp = new SanPham(maSP, tenSP, thuongHieu, chatLieu);

        boolean kq = sps.capNhatSanPham(sp);

        if (kq) {
            loadData();
            clearFields();
            showAlert("Cập nhật thành công");
        } else {

            showAlert("Vui lòng thao tác lại");
        }
    }
    @FXML
    public void handleXoa(ActionEvent actionEvent) {
        String maSP = txtMaSP.getText().trim();

        if(maSP.isEmpty()) {
            showAlert("Vui lòng chọn sản phẩm");
            return;
        }

        boolean kq = sps.xoaSanPham(maSP);
        if (kq) {
            loadData();
            clearFields();

        } else {
            showAlert("Xóa thất bại! Mã không tồn tại.");
        }
    }
    @FXML
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Thông báo");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    @FXML
    public void handleTableClick(){
        SanPham selected = tvDanhSach.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtMaSP.setText(selected.getMaSP());
            txtTenSP.setText(selected.getTenSP());
            txtThuongHieu.setText(selected.getThuongHieu());
            txtChatLieu.setText(selected.getChatLieu());

            txtMaSP.setEditable(false);
        }
    }
    private void clearFields() {
        txtMaSP.clear();
        txtTenSP.clear();
        txtThuongHieu.clear();
        txtChatLieu.clear();

        txtMaSP.setEditable(true);

        txtMaSP.setStyle("");

        tvDanhSach.getSelectionModel().clearSelection();
    }
    public void chuyenSangBienThe(SanPham sp) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/SneakerNT/BienThe.fxml"));
            Node node = loader.load();

            BienTheCTL controller = loader.getController();
            controller.setMaSanPham(sp.getMaSP());

            TrangChuCTL.chuyenTrangNode(node);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
