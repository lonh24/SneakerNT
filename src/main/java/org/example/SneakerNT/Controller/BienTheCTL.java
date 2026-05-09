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
import javafx.stage.Stage;
import org.example.SneakerNT.Entity.BienThe;
import org.example.SneakerNT.Entity.SanPham;
import org.example.SneakerNT.Service.BienTheService;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class BienTheCTL implements Initializable {
    @FXML
    private Button btnQuayLai;
    @FXML
    private Button btnThemBT;
    @FXML
    private Button btnSuaBT;
    @FXML
    private Button btnXoaBT;
    @FXML
    private Button btnTimKiem;


    @FXML
    private Label lblTenSanPhamChon;

    @FXML
    private TextField txtMaSP;
    @FXML
    private TextField txtMaBienThe;
    @FXML
    private TextField txtSize;
    @FXML
    private TextField txtMauSac;
    @FXML
    private TextField txtSoLuong;
    @FXML
    private TextField txtGiaBan;
    @FXML
    private TextField textTimKiem;
    @FXML
    private TableView<BienThe> tvBienThe;
    @FXML
    private TableColumn<BienThe, String> colMaSP;
    @FXML
    private TableColumn<BienThe, String> colMaBT;
    @FXML
    private TableColumn<BienThe, Integer> colSize;
    @FXML
    private TableColumn<BienThe, String> colMauSac;
    @FXML
    private TableColumn<BienThe, Integer> colSoLuong;
    @FXML
    private TableColumn<BienThe, Double> colGiaBan;

    private BienTheService bts = new BienTheService();
    private ObservableList<BienThe> listBienThe = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
            setupTableView();
            loadData();
    }
    public void setupTableView(){
        colMaSP.setCellValueFactory(new PropertyValueFactory<>("maSP"));
        colMaBT.setCellValueFactory(new PropertyValueFactory<>("maBienThe"));
        colSize.setCellValueFactory(new PropertyValueFactory<>("size"));
        colMauSac.setCellValueFactory(new PropertyValueFactory<>("mauSac"));
        colSoLuong.setCellValueFactory(new PropertyValueFactory<>("soLuong"));
        colGiaBan.setCellValueFactory(new PropertyValueFactory<>("giaBan"));

        tvBienThe.setItems(listBienThe);
    }
    public void loadData(){
        String MaSP = txtMaSP.getText();
        listBienThe.clear();
        ArrayList<BienThe> data = bts.timKiemBienThe(MaSP);
        listBienThe.addAll(data);
    }
    public void clearField(){
        txtMaBienThe.clear();
        txtSize.clear();
        txtMauSac.clear();
        txtSoLuong.clear();
        txtGiaBan.clear();

    }
    @FXML
    public void handleTableClick(){
        BienThe selected = tvBienThe.getSelectionModel().getSelectedItem();
        if (selected != null) {
        txtMaBienThe.setText(selected.getMaBienThe());
        txtSize.setText(String.valueOf(selected.getSize()));
        txtMauSac.setText(selected.getMauSac());
        txtSoLuong.setText(String.valueOf(selected.getSoLuong()));
        txtGiaBan.setText(String.valueOf(selected.getGiaBan()));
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
    public void handlebtnThem(ActionEvent actionEvent){
        String maSP = txtMaSP.getText();

        String maBienThe = txtMaBienThe.getText();
        int size = Integer.parseInt(txtSize.getText());
        String mauSac = txtMauSac.getText();
        int soLuong = Integer.parseInt(txtSoLuong.getText());
        double giaBan = Double.parseDouble(txtGiaBan.getText());

        BienThe bt = new BienThe(maBienThe, size, mauSac, soLuong, giaBan);
        bt.setMaSP(maSP);

        boolean kq = bts.themBienThe(bt);

        if (kq == true){
            loadData();
            clearField();
        } else {
            showAlert("Thêm thất bại");
        }
    }
    @FXML
    public void handlebtnSua(ActionEvent actionEvent){
        String maBienThe = txtMaBienThe.getText();
        int size = Integer.parseInt(txtSize.getText());
        String mauSac = txtMauSac.getText();
        int soLuong = Integer.parseInt(txtSoLuong.getText());
        double giaBan = Double.parseDouble(txtGiaBan.getText());

        BienThe bt = new BienThe(maBienThe, size, mauSac, soLuong, giaBan);

        boolean kq = bts.capNhatBienThe(bt);
        if (kq == true){
            loadData();
            clearField();
        }
        else  {
            showAlert("Vui lòng thao tác lại");
        }
    }
    @FXML
    public void handlebtnXoa(ActionEvent actionEvent){
        String maBienThe = txtMaBienThe.getText();

        if (maBienThe.isEmpty()){
            showAlert("Vui lòng chọn 1 loại");
            return;
        }
        boolean kq = bts.xoaBienThe(maBienThe);
        if (kq == true){
            loadData();
            clearField();
        }else {
            showAlert("xóa thất bại");
        }

    }

    @FXML
    void handleTimKiem(ActionEvent event) {
        String key = textTimKiem.getText();

        ArrayList<BienThe> data = bts.timKiemBienThe(key);

        listBienThe.clear();
        listBienThe.addAll(data);
        if (listBienThe.isEmpty()) {
            showAlert("Nhập vào ô tìm kiếm");
        }
    }
    public void setMaSanPham(String maSP) {
        txtMaSP.setText(maSP);
        loadData();
    }
    @FXML
    void handleExit(ActionEvent event) {
        TrangChuCTL.chuyenTrang("/org/example/SneakerNT/SanPham.fxml");
    }
}

