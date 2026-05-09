package org.example.SneakerNT.Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.SneakerNT.Dao.TaiKhoanDao;
import org.example.SneakerNT.Entity.TaiKhoan;
import org.example.SneakerNT.Entity.UserSession;

import java.io.IOException;

public class LoginCTL {
    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private Label lblMessage;
    @FXML private Button btnLogin;

    @FXML
    public void initialize(){
        btnLogin.setOnAction(e -> handleLogin());
    }
    private void handleLogin(){
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        TaiKhoanDao taikd = TaiKhoanDao.getInstance();
        TaiKhoan tk = taikd.checkLogin(username, password);

        if(tk != null){
            UserSession.loggedInUser = tk.getUserName();
            switchToTrangChu();
        }else {
            showAlert("Nhập lại!");
        }
    }
    private void switchToTrangChu(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/SneakerNT/TrangChu.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) btnLogin.getScene().getWindow();

            Scene scene = new Scene(root);

            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();

        }
    }
    public static void showAlert(String message){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Thông báo");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
