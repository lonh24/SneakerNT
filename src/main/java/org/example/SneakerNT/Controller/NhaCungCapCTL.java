package org.example.SneakerNT.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.SneakerNT.Entity.NhaCungCap;
import org.example.SneakerNT.Service.NhaCungCapService;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class NhaCungCapCTL implements Initializable {
    @FXML private TextField txtMaNCC, txtTenNCC, txtSDT, txtDiaChi, textTimKiem;
    @FXML private Button btnThem, btnSua, btnXoa, btnTimKiem;
    @FXML private TableView<NhaCungCap> tvNhaCungCap;
    @FXML private TableColumn<NhaCungCap, String> colMaNCC, colTenNCC, colSDT, colDiaChi;

    private NhaCungCapService nccs = new NhaCungCapService();
    private ObservableList<NhaCungCap> listNCC = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTableView();
        loadData();
    }

    private void setupTableView() {
        // Map các cột với thuộc tính trong Entity NhaCungCap
        colMaNCC.setCellValueFactory(new PropertyValueFactory<>("MaNCC"));
        colTenNCC.setCellValueFactory(new PropertyValueFactory<>("TenNCC"));
        colSDT.setCellValueFactory(new PropertyValueFactory<>("SDT"));
        colDiaChi.setCellValueFactory(new PropertyValueFactory<>("DiaChi"));

        tvNhaCungCap.setItems(listNCC);
    }

    private void loadData() {
        listNCC.clear();
        ArrayList<NhaCungCap> data = nccs.searchNCC("");
        listNCC.addAll(data);
    }

    @FXML
    public void handleThem(ActionEvent actionEvent) {
        String ma = txtMaNCC.getText();
        String ten = txtTenNCC.getText();
        String sdt = txtSDT.getText();
        String diaChi = txtDiaChi.getText();

        NhaCungCap ncc = new NhaCungCap(ma, ten, sdt, diaChi);
        String msg = nccs.addNCC(ncc);

        if (msg.contains("thành công")) {
            loadData();
            clearFields();
        } else {
            showAlert(msg);
        }
    }

    @FXML
    public void handleSua(ActionEvent actionEvent) {
        String ma = txtMaNCC.getText();
        String ten = txtTenNCC.getText();
        String sdt = txtSDT.getText();
        String diaChi = txtDiaChi.getText();

        NhaCungCap ncc = new NhaCungCap(ma, ten, sdt, diaChi);
        String msg = nccs.updateNCC(ncc);

        if (msg.contains("thành công")) {
            loadData();
            clearFields();
            txtMaNCC.setEditable(true);
        } else {
            showAlert(msg);
        }
    }

    @FXML
    public void handleXoa(ActionEvent actionEvent) {
        String ma = txtMaNCC.getText();
        if (ma.isEmpty()) {
            showAlert("Chọn 1 để xóa");
            return;
        }

        String msg = nccs.deleteNCC(ma);
        if (msg.contains("thành công")) {
            loadData();
            clearFields();
            txtMaNCC.setEditable(true);
        } else {
            showAlert(msg);
        }
    }

    @FXML
    public void handlebtnTimKiem(ActionEvent actionEvent) {
        String keyword = textTimKiem.getText();
        listNCC.clear();
        listNCC.addAll(nccs.searchNCC(keyword));

        if (listNCC.isEmpty()) {
            System.out.println("Không tìm thấy ông NCC nào với từ khóa: " + keyword);
        }
    }

    @FXML
    public void handletextTimKiem(ActionEvent actionEvent) {
        handlebtnTimKiem(actionEvent);
    }

    @FXML
    public void handleTableClick() {
        NhaCungCap selected = tvNhaCungCap.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtMaNCC.setText(selected.getMaNCC());
            txtTenNCC.setText(selected.getTenNCC());
            txtSDT.setText(selected.getSDT());
            txtDiaChi.setText(selected.getDiaChi());

            txtMaNCC.setEditable(false);
        }
    }

    private void clearFields() {
        txtMaNCC.clear();
        txtTenNCC.clear();
        txtSDT.clear();
        txtDiaChi.clear();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Thông báo");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}