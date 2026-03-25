package com.example.motorbikerentalapp;

import de.jensd.fx.glyphs.fontawesome.FontAwesomeIconView;
import javafx.animation.ScaleTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ResourceBundle;

public class ManagementSystemController {

    @FXML
    private Label availableVehicleLabel;
    @FXML
    private Label totalCustomerLabel;
    @FXML
    private BarChart<String, Number> barChart;
    @FXML
    private LineChart<String, Number> lineChart;

    private double x;
    private double y;

    @FXML
    public void initialize() {
        loadAvailableVehicleCount();
        loadTotalCustomerCount();
        loadRentalCountChart();
        loadRevenueChart();
    }

    @FXML
    public void handleExit(ActionEvent event){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Bạn có chắc chắn muốn thoát?", ButtonType.YES, ButtonType.NO);
        alert.setTitle("Xác nhận thoát");
        alert.setHeaderText(null);

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                System.exit(0);
            }
        });
    }

    @FXML
    public void logOut(ActionEvent event) {

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Bạn muốn đăng xuất tài khoản?", ButtonType.YES, ButtonType.NO);
        alert.setTitle("Xác nhận đăng xuất");
        alert.setHeaderText(null);

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                try{
                    Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
                    FXMLLoader fxml = new FXMLLoader();
                    fxml.setLocation(getClass().getResource("MotorbikeRentalApp.fxml"));
                    Parent root = fxml.load();
                    Scene scene = new Scene(root);
                    scene.setFill(Color.TRANSPARENT);

                    x = 0; y= 0;
                    //lay khoang cach giua chuot va goc trai man hinh
                    root.setOnMousePressed(e -> {
                        x = e.getScreenX() - stage.getX();
                        y = e.getScreenY() - stage.getY();
                    });

                    //Cap nhat vi tri man hinh
                    root.setOnMouseDragged(e -> {
                        stage.setX(e.getScreenX() - x);
                        stage.setY(e.getScreenY() - y);
                    });

                    //stage.initStyle(StageStyle.TRANSPARENT);
                    stage.setScene(scene);
                }catch(IOException ex){
                    System.out.println(ex.getMessage());
                }
            }
        });
    }

    @FXML
    public void minus(ActionEvent event) {
        // Lay stage va root
        Node source = (Node) event.getSource();
        Stage stage = (Stage) source.getScene().getWindow();
        Parent root = source.getScene().getRoot();

        // Hieu ung scale thu nho man hinh
        ScaleTransition scale = new ScaleTransition(Duration.millis(120), root);
        scale.setToX(0.5);  // co ngang
        scale.setToY(0.5);  // co doc
        scale.setAutoReverse(false); //khong quay tro lai khi scale xong

        // Thu nho man hinh va reset scale lai
        scale.setOnFinished(e -> {
            stage.setIconified(true);
            // Khôi phục lại khi mở lên
            root.setScaleX(1);
            root.setScaleY(1);
        });

        scale.play(); // chay scale
    }

    @FXML
    private void loadAvailableVehicleCount() {
        String sql = "SELECT COUNT(*) FROM vehicles WHERE status = 'AVAILABLE'";
        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            Statement stm = connect.createStatement();
            ResultSet result = stm.executeQuery(sql);
            if (result.next()) {
                int count = result.getInt(1);
                availableVehicleLabel.setText(String.valueOf(count));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    private void loadTotalCustomerCount() {
        String sql = "SELECT COUNT(*) FROM customers";
        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            Statement stm = connect.createStatement();
            ResultSet result = stm.executeQuery(sql);
            if (result.next()) {
                int count = result.getInt(1);
                totalCustomerLabel.setText(String.valueOf(count));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void loadRentalCountChart() {
        String sql = "SELECT vehicle_type, COUNT(*) AS rental_count FROM rental_receipts GROUP BY vehicle_type";

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Lượt thuê");

        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            Statement stm = connect.createStatement();
            ResultSet result = stm.executeQuery(sql);
            while (result.next()) {
                String type = result.getString("vehicle_type");
                int count = result.getInt("rental_count");
                series.getData().add(new XYChart.Data<>(type, count));
            }

            barChart.getData().clear();
            barChart.getData().add(series);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void loadRevenueChart() {
        String sql = """
        SELECT MONTH(invoice_date) AS month, SUM(rental_price) AS revenue
        FROM invoices
        GROUP BY MONTH(invoice_date)
        ORDER BY month
        """;

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Doanh thu");

        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            Statement stm = connect.createStatement();
            ResultSet result = stm.executeQuery(sql);
            while (result.next()) {
                String month = "Tháng " + result.getInt("month");
                int revenue = result.getInt("revenue");
                series.getData().add(new XYChart.Data<>(month, revenue));
            }

            lineChart.getData().clear();
            lineChart.getData().add(series);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }



    @FXML
    public void goHome(ActionEvent e) throws IOException {
        // Lấy Stage hiện tại
        Stage stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ManagementSystem.fxml"));
        Parent root = loader.load();
        // Tạo scene trong suốt
        Scene scene = new Scene(root);
        scene.setFill(Color.TRANSPARENT);
        // Gán lại kéo cửa sổ
        x = 0; y = 0;
        root.setOnMousePressed(ev -> {
            x = ev.getScreenX() - stage.getX();
            y = ev.getScreenY() - stage.getY();
        });
        root.setOnMouseDragged(ev -> {
            stage.setX(ev.getScreenX() - x);
            stage.setY(ev.getScreenY() - y);
        });
        // Gán lại scene và hiển thị
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void goManagementSystemStaff(ActionEvent e) throws IOException {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Yêu cầu nhập tài khoản admin", ButtonType.YES, ButtonType.NO);
        alert.setTitle("Xác nhận");
        alert.setHeaderText(null);

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                try{
                    // Lấy Stage hiện tại
                    Stage stage = (Stage)((Node)e.getSource()).getScene().getWindow();
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("CheckLoginAdmin.fxml"));
                    Parent root = loader.load();
                    // Tạo scene trong suốt
                    Scene scene = new Scene(root);
                    scene.setFill(Color.TRANSPARENT);
                    // Gán lại kéo cửa sổ
                    x = 0; y = 0;
                    root.setOnMousePressed(ev -> {
                        x = ev.getScreenX() - stage.getX();
                        y = ev.getScreenY() - stage.getY();
                    });
                    root.setOnMouseDragged(ev -> {
                        stage.setX(ev.getScreenX() - x);
                        stage.setY(ev.getScreenY() - y);
                    });
                    // Gán lại scene và hiển thị
                    stage.setScene(scene);
                    stage.show();
                }catch(Exception ex){
                    System.out.println(ex.getMessage());
                }
            }
        });
    }

    @FXML
    public void goManagementSystemMotorbike(ActionEvent e) throws IOException {
        try{
            // Lấy Stage hiện tại
            Stage stage = (Stage)((Node)e.getSource()).getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ManagementSystemMotorbike.fxml"));
            Parent root = loader.load();
            // Tạo scene trong suốt
            Scene scene = new Scene(root);
            scene.setFill(Color.TRANSPARENT);
            // Gán lại kéo cửa sổ
            x = 0; y = 0;
            root.setOnMousePressed(ev -> {
                x = ev.getScreenX() - stage.getX();
                y = ev.getScreenY() - stage.getY();
            });
            root.setOnMouseDragged(ev -> {
                stage.setX(ev.getScreenX() - x);
                stage.setY(ev.getScreenY() - y);
            });
            // Gán lại scene và hiển thị
            stage.setScene(scene);
            stage.show();
        }catch(Exception ex){
            System.out.println(ex.getMessage());
        }
    }

    @FXML
    public void goManagementSystemCustomer(ActionEvent e) throws IOException {
        try{
            // Lấy Stage hiện tại
            Stage stage = (Stage)((Node)e.getSource()).getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ManagementSystemCustomer.fxml"));
            Parent root = loader.load();
            // Tạo scene trong suốt
            Scene scene = new Scene(root);
            scene.setFill(Color.TRANSPARENT);
            // Gán lại kéo cửa sổ
            x = 0; y = 0;
            root.setOnMousePressed(ev -> {
                x = ev.getScreenX() - stage.getX();
                y = ev.getScreenY() - stage.getY();
            });
            root.setOnMouseDragged(ev -> {
                stage.setX(ev.getScreenX() - x);
                stage.setY(ev.getScreenY() - y);
            });
            // Gán lại scene và hiển thị
            stage.setScene(scene);
            stage.show();
        }catch(Exception ex){
            System.out.println(ex.getMessage());
        }
    }

    @FXML
    public void goManagementSystemInvoice(ActionEvent e) throws IOException {
        try{
            // Lấy Stage hiện tại
            Stage stage = (Stage)((Node)e.getSource()).getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ManagementSystemInvoice.fxml"));
            Parent root = loader.load();
            // Tạo scene trong suốt
            Scene scene = new Scene(root);
            scene.setFill(Color.TRANSPARENT);
            // Gán lại kéo cửa sổ
            x = 0; y = 0;
            root.setOnMousePressed(ev -> {
                x = ev.getScreenX() - stage.getX();
                y = ev.getScreenY() - stage.getY();
            });
            root.setOnMouseDragged(ev -> {
                stage.setX(ev.getScreenX() - x);
                stage.setY(ev.getScreenY() - y);
            });
            // Gán lại scene và hiển thị
            stage.setScene(scene);
            stage.show();
        }catch(Exception ex){
            System.out.println(ex.getMessage());
        }
    }


}
