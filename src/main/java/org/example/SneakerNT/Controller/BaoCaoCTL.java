package org.example.SneakerNT.Controller;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.example.SneakerNT.Dao.BaoCaoDao;
import org.example.SneakerNT.Entity.TheKho;

import java.io.IOException;
import java.util.Map;
public class BaoCaoCTL {
    @FXML private Label lblTongTonKho;
    @FXML private Label lblDoanhThu;
    @FXML private Label lblSoDonHang;
    @FXML private BarChart<String, Number> bcSize;
    @FXML private Button btnMoTheKho;
    BaoCaoDao bcd = BaoCaoDao.getInstance();
    @FXML
    public void initialize() {
        refreshDashboard();
    }

    private void refreshDashboard() {
        try {
            loadThongSoTongQuan();
            loadBieuDoSize();
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Lỗi khi load dữ liệu báo cáo!");
        }
    }

    private void loadThongSoTongQuan() {
        int tongTon = bcd.getTongTSoLuong();
        double doanhThu = bcd.getTongDoanhThu();
        int soDonHang = bcd.getTongDonHang();

        lblTongTonKho.setText(String.format("%,d", tongTon));
        lblDoanhThu.setText(String.format("%,.0f", doanhThu));
        lblSoDonHang.setText(String.format("%,d", soDonHang));
    }

    private void loadBieuDoSize() {
        bcSize.getData().clear();

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Số lượng tồn kho theo Size");

        Map<String, Integer> dataSize = bcd.getThongKeTonKhoTheoSize();

        if (dataSize != null && !dataSize.isEmpty()) {
            dataSize.forEach((size, quantity) -> {
                series.getData().add(new XYChart.Data<>(size, quantity));
            });
        } else {
            series.getData().add(new XYChart.Data<>("N/A", 0));
        }
        bcSize.getData().add(series);
    }

    @FXML
    private void handleOpenTheKho(){
        TrangChuCTL.chuyenTrang("/org/example/SneakerNT/TheKho.fxml");
    }
}
