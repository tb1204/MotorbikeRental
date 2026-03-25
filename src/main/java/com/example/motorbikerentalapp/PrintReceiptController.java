package com.example.motorbikerentalapp;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.print.PrinterJob;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PrintReceiptController {
    @FXML
    private ChoiceBox<String> receiptIdChoiceBox;
    @FXML
    private TextFlow receiptTextFlow;
    @FXML
    Button inBtn;

    @FXML
    public void initialize(){
        //ChoiceBox cho ma hoa don
        try (Connection connect = ConectDatabase.connectDB()) {
            PreparedStatement stm = connect.prepareStatement("SELECT DISTINCT receipt_id FROM rental_receipts");
            ResultSet rs = stm.executeQuery();
            List<String> types = new ArrayList<>();
            while (rs.next()) {
                types.add(rs.getString("receipt_id"));
            }
            receiptIdChoiceBox.setItems(FXCollections.observableArrayList(types));

            // 👉 Chọn dòng đầu tiên nếu có
            if (!types.isEmpty()) {
                receiptIdChoiceBox.getSelectionModel().selectFirst();
                displayReceiptInfo(types.get(0));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 👉 Khi chọn 1 hóa đơn, hiển thị nội dung luôn
        receiptIdChoiceBox.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        displayReceiptInfo(newValue);
                    }
                }
        );

        // 👉 Khi bấm nút In
        inBtn.setOnAction(event -> {
            String selectedInvoiceId = receiptIdChoiceBox.getValue();
            if (selectedInvoiceId == null) {
                System.out.println("Chưa chọn mã hóa đơn!");
                return;
            }
            printInvoice();
        });
    }

    //xu ly in phieu thue

    //Hien thi thong tin phieu thue ra textflow

    @FXML
    private void displayReceiptInfo(String receiptId) {
        String sql = """
        SELECT r.*, c.fullname AS customer_name, v.vehicle_type, v.name AS vehicle_name
        FROM rental_receipts r
        JOIN customers c ON r.customer_id = c.customer_id
        JOIN vehicles v ON r.vehicle_id = v.vehicle_id
        WHERE r.receipt_id = ?
    """;

        try (Connection connect = ConectDatabase.connectDB();
             PreparedStatement stmt = connect.prepareStatement(sql)) {

            stmt.setString(1, receiptId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String content = """
                \tPHIẾU THUÊ XE
                -------------------------------
                Mã phiếu thuê: %s
                Ngày thuê: %s
                Khách hàng: %s
                Loại xe: %s
                Tên xe: %s
                Phương thức thanh toán: %s
                Tiền cọc: %.0f đ
                Giá thuê: %.0f đ
                Tình trạng xe: %s
                Ngày nhận xe: %s
                Ngày trả xe: %s
                -------------------------------
                Cảm ơn quý khách đã sử dụng dịch vụ!
                """.formatted(
                        rs.getString("receipt_id"),
                        rs.getDate("rental_date"),
                        rs.getString("customer_name"),
                        rs.getString("vehicle_type"),
                        rs.getString("vehicle_name"),
                        rs.getString("payment_method"),
                        rs.getDouble("prepayment"),
                        rs.getDouble("rental_price"),
                        rs.getString("condition_note") == null ? "Không ghi chú" : rs.getString("condition_note"),
                        rs.getDate("receive_date") == null ? "Chưa nhận" : rs.getDate("receive_date").toString(),
                        rs.getDate("return_date") == null ? "Chưa trả" : rs.getDate("return_date").toString()
                );

                receiptTextFlow.getChildren().clear();
                Text invoiceText = new Text(content);
                invoiceText.setFont(Font.font("Consolas", 14));
                receiptTextFlow.getChildren().add(invoiceText);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    //Ket noi may in de in hoa don
    @FXML
    private void printInvoice() {
        PrinterJob job = PrinterJob.createPrinterJob();
        if (job != null && job.showPrintDialog(receiptTextFlow.getScene().getWindow())) {
            boolean success = job.printPage(receiptTextFlow);
            if (success) {
                job.endJob();
            }
        }
    }

    private double x;
    private double y;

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
