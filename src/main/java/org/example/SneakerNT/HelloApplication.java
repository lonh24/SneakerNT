package org.example.SneakerNT;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        // Trỏ đúng đường dẫn đến file FXML của nhân viên
        Parent root = FXMLLoader.load(HelloApplication.class.getResource("/org/example/SneakerNT/Login.fxml"));

        primaryStage.setTitle("Quản Lý Nhân Viên - Sneaker Realm");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}