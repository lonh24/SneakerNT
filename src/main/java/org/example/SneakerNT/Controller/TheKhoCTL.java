package org.example.SneakerNT.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.SneakerNT.DTO.TheKhoDTO;
import org.example.SneakerNT.Service.TheKhoService;

import java.sql.Timestamp;
import java.util.ArrayList;

public class TheKhoCTL {
    @FXML
    private TextField txtMaGiaySearch;

    @FXML
    private TableView<TheKhoDTO> tvTheKho;

    @FXML
    private TableColumn<TheKhoDTO, String> colmathe;

    @FXML
    private TableColumn<TheKhoDTO, String> colmaphieu;

    @FXML
    private TableColumn<TheKhoDTO, String> colmabt;

    @FXML
    private TableColumn<TheKhoDTO, Timestamp> colngaygd;
    @FXML
    private TableColumn<TheKhoDTO, String> colloaigd;

    @FXML
    private TableColumn<TheKhoDTO, Integer> colsldau;

    @FXML
    private TableColumn<TheKhoDTO, Integer> colslcu;

    TheKhoService service = new TheKhoService();

    private ObservableList<TheKhoDTO> listTheKhoDTO = FXCollections.observableArrayList();
    @FXML
    public void initialize() {
        colmathe.setCellValueFactory(new PropertyValueFactory<>("MaThe"));
        colmaphieu.setCellValueFactory(new PropertyValueFactory<>("MaPhieu"));
        colmabt.setCellValueFactory(new PropertyValueFactory<>("MaBienThe"));
        colngaygd.setCellValueFactory(new PropertyValueFactory<>("NgayGD"));
        colloaigd.setCellValueFactory(new PropertyValueFactory<>("LoaiGD"));
        colsldau.setCellValueFactory(new PropertyValueFactory<>("SoLuongDau"));
        colslcu.setCellValueFactory(new PropertyValueFactory<>("SoLuongCuoi"));
    }
    private void loadData(String mbt) {
        ArrayList<TheKhoDTO> list = service.Truyxuatbienthe(mbt);
        listTheKhoDTO.setAll(list);
        tvTheKho.setItems(listTheKhoDTO);
    }
    @FXML
    public void search() {
        String key = txtMaGiaySearch.getText();
        loadData(key);
    }
    @FXML
    void handleClose() {
        TrangChuCTL.chuyenTrang("/org/example/SneakerNT/BaoCao.fxml");
    }
}
