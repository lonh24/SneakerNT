package org.example.SneakerNT.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import org.example.SneakerNT.Entity.NhanVien;
import org.example.SneakerNT.Service.NhanVienService;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class NhanVienCTL implements Initializable {
    @FXML private AnchorPane paneMainNhanSu;
    @FXML private TextField txtMaNV, txtSDT, txtHoTen,txtUserName, txtTimKiem, txtDiaChi;
    @FXML private Button btnThem, btnSua, btnXoa;
    @FXML private TableView<NhanVien> tblNhanSu;
    @FXML private TableColumn<NhanVien, String> colMaNV, colHoTen, colSDT, colDiaChi;

    private NhanVienService nvs = new NhanVienService();

    private ObservableList<NhanVien> listNhanSu = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTableView();
        loadData();
    }
    private void setupTableView(){
        colMaNV.setCellValueFactory(new PropertyValueFactory<>("MaNV"));
        colHoTen.setCellValueFactory(new PropertyValueFactory<>("TenNV"));
        colSDT.setCellValueFactory(new PropertyValueFactory<>("SDT"));
        colDiaChi.setCellValueFactory(new PropertyValueFactory<>("DiaChi"));

        tblNhanSu.setItems(listNhanSu);
    }
    private void loadData(){
        listNhanSu.clear();
        ArrayList<NhanVien> data = nvs.timKiemNhanVien("");

        listNhanSu.addAll(data);
    }
    @FXML
    public void handleMenu() {
        System.out.println("Mày vừa bấm vào Menu kìa!");
    }
    @FXML
    public void handleThem(ActionEvent actionEvent) {
        String maNV = txtMaNV.getText();
        String hoTen = txtHoTen.getText();
        String sdt = txtSDT.getText();
        String diaChi = txtDiaChi.getText();
        String userName = txtUserName.getText();

        if (maNV.isEmpty() || hoTen.isEmpty() || userName.isEmpty()) {
            showAlert("Nhập thông tin!");
            return;
        }

        NhanVien nv = new NhanVien(maNV, hoTen, sdt, diaChi);

        boolean kq = nvs.themNhanVienMoi(nv, userName);

        if (kq) {
            loadData();
            clearFields();
            showAlert("Thành công! Đã thêm nhân viên và cấp tài khoản.");
        } else {
            showAlert("Kiểm tra lại");
        }
    }
    @FXML
    public void handleSua(ActionEvent actionEvent) {
        String maNV = txtMaNV.getText();
        String hoTen = txtHoTen.getText();
        String sdt = txtSDT.getText();
        String diaChi = txtDiaChi.getText();

        NhanVien nv = new NhanVien(maNV, hoTen,  sdt, diaChi);

        boolean kq = nvs.capNhatNhanVien(nv);
        if (kq == true){
            loadData();
            txtMaNV.clear();
            txtHoTen.clear();
            txtSDT.clear();
            txtDiaChi.clear();
        }
        else {
            showAlert("Thêm thất bại! Kiểm tra lại mã nhân viên có bị trùng không.");
        }
    }
    @FXML
    public void handleXoa(ActionEvent actionEvent) {
        NhanVien selected = tblNhanSu.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Vui lòng chọn nhân viên!");
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setContentText("Xóa: " + selected.getTenNV() + "Chắc không");

        if (confirm.showAndWait().get() == ButtonType.OK) {
            if (nvs.xoaNhanVienVaTaiKhoan(selected.getMaNV())) {
                loadData();
                clearFields();
            } else {
                System.out.println("Lỗi xóa từ DB");
            }
        }
    }
    @FXML
    public void handleTimKiem(ActionEvent actionEvent) {
        String keyword = txtTimKiem.getText();

        listNhanSu.clear();
        listNhanSu.addAll(nvs.timKiemNhanVien(keyword));

        if (listNhanSu.isEmpty()) {
            System.out.println("Không tìm thấy nhân viên nào với từ khóa: " + keyword);
        }
    }
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Thông báo");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    @FXML
    public void handleTableClick() {
        NhanVien selected = tblNhanSu.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtMaNV.setText(selected.getMaNV());
            txtHoTen.setText(selected.getTenNV());
            txtSDT.setText(selected.getSDT());
            txtDiaChi.setText(selected.getDiaChi());

            txtMaNV.setEditable(false);
            txtUserName.setDisable(true);
            txtUserName.setText("********");
        }
    }
    private void clearFields() {
        txtMaNV.clear();
        txtHoTen.clear();
        txtSDT.clear();
        txtDiaChi.clear();
        txtUserName.clear();
        txtMaNV.setEditable(true);
        txtUserName.setDisable(false);
    }
}
