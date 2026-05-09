package org.example.SneakerNT.Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import org.example.SneakerNT.Dao.TaiKhoanDao;
import org.example.SneakerNT.Entity.TaiKhoan;
import org.example.SneakerNT.Entity.UserSession;

import java.io.IOException;

import static org.example.SneakerNT.Controller.LoginCTL.showAlert;

public class TrangChuCTL {
    @FXML private AnchorPane paneMainTT;
    @FXML private Button btnTrangChu, btnSanPham, btnNhapKho, btnXuatKho, btnNhanSu, btnNhaCC, btnBaoCao, btnDangXuat;
    private static TrangChuCTL instance;
    @FXML
    public void initialize()
    {
        instance = this;

        btnTrangChu.setOnAction(e->showTrangChu());
        btnSanPham.setOnAction(e -> loadPage("/org/example/SneakerNT/SanPham.fxml"));
        btnNhapKho.setOnAction(e -> loadPage("/org/example/SneakerNT/NhapKho.fxml"));
        btnXuatKho.setOnAction(e -> loadPage("/org/example/SneakerNT/XuatKho.fxml"));
        btnNhanSu.setOnAction(e -> checkAndLoadPage("/org/example/SneakerNT/NhanSu.fxml"));
        btnNhaCC.setOnAction(e -> loadPage("/org/example/SneakerNT/NhaCC.fxml"));
        btnBaoCao.setOnAction(e -> checkAndLoadPage("/org/example/SneakerNT/BaoCao.fxml"));

        btnDangXuat.setOnAction(e -> handleDangXuat());
    }
    private void showTrangChu()
    {
        loadPage("/org/example/SneakerNT/TrangChuCen.fxml");
    }
    private void loadPage(String fxmlPath){
        try {
            java.net.URL location = getClass().getResource(fxmlPath);
            if (location == null) {
                System.err.println("ko thấy file: " + fxmlPath);
                return;
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Node node = loader.load();

            AnchorPane.setTopAnchor(node, 0.0);
            AnchorPane.setBottomAnchor(node, 0.0);
            AnchorPane.setLeftAnchor(node, 0.0);
            AnchorPane.setRightAnchor(node, 0.0);

            paneMainTT.getChildren().clear();
            paneMainTT.getChildren().add(node);
        } catch (IOException e) {
           e.printStackTrace();
        }
    }
    private void checkAndLoadPage(String fxmlPath) {
        TaiKhoanDao taikd = TaiKhoanDao.getInstance();
        String currentRole = taikd.getRoleByUsername(UserSession.loggedInUser);

        if ("ADMIN".equalsIgnoreCase(currentRole)) {
            loadPage(fxmlPath);
        } else {
            showAlert("Bạn không có quyền ADMIN, Quyền hiện tại: " + currentRole);
        }
    }
    private void handleDangXuat() {
        Parent root = null;
        try {
            root = FXMLLoader.load(getClass().getResource("/org/example/SneakerNT/Login.fxml"));
            Stage stage = (Stage) btnXuatKho.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static void chuyenTrang(String fxmlPath) {
        if (instance != null) {
            instance.loadPage(fxmlPath);
        }
    }
    public static void chuyenTrangNode(Node node) {
        if (instance != null && node != null) {
            AnchorPane.setTopAnchor(node, 0.0);
            AnchorPane.setBottomAnchor(node, 0.0);
            AnchorPane.setLeftAnchor(node, 0.0);
            AnchorPane.setRightAnchor(node, 0.0);

            instance.paneMainTT.getChildren().setAll(node);
        }
    }
}
