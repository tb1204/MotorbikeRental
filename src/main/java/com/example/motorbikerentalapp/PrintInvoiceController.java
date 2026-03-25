package com.example.motorbikerentalapp;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.print.PrinterJob;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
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

public class PrintInvoiceController {

    @FXML
    private ChoiceBox<String> invoiceIdChoiceBox;
    @FXML
    private TextFlow invoiceTextFlow;
    @FXML
    Button inBtn;

    @FXML
    public void initialize(){
        //ChoiceBox cho ma hoa don
        try (Connection connect = ConectDatabase.connectDB()) {
            PreparedStatement stm = connect.prepareStatement("SELECT DISTINCT invoice_id FROM invoices");
            ResultSet rs = stm.executeQuery();
            List<String> types = new ArrayList<>();
            while (rs.next()) {
                types.add(rs.getString("invoice_id"));
            }
            invoiceIdChoiceBox.setItems(FXCollections.observableArrayList(types));

            // 👉 Chọn dòng đầu tiên nếu có
            if (!types.isEmpty()) {
                invoiceIdChoiceBox.getSelectionModel().selectFirst();
                displayInvoiceInfo(types.get(0));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 👉 Khi chọn 1 hóa đơn, hiển thị nội dung luôn
        invoiceIdChoiceBox.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        displayInvoiceInfo(newValue);
                    }
                }
        );

        // 👉 Khi bấm nút In
        inBtn.setOnAction(event -> {
            String selectedInvoiceId = invoiceIdChoiceBox.getValue();
            if (selectedInvoiceId == null) {
                System.out.println("Chưa chọn mã hóa đơn!");
                return;
            }
            printInvoice();  // chỉ cần in vì nội dung đã hiển thị rồi
        });
    }

    //xu ly in hoa don


    //Hien thi thong tin hoa don ra textflow
    @FXML
    private void displayInvoiceInfo(String invoiceId) {
        String sql = """
        SELECT i.*, c.fullname AS customer_name, s.fullname AS staff_name 
        FROM invoices i 
        JOIN customers c ON i.customer_id = c.customer_id 
        JOIN staffs s ON i.staff_id = s.staff_id 
        WHERE i.invoice_id = ?
    """;

        try (Connection connect = ConectDatabase.connectDB();
             PreparedStatement stmt = connect.prepareStatement(sql)) {

            stmt.setString(1, invoiceId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String content = """
                \tHÓA ĐƠN THANH TOÁN
                -------------------------------
                Mã hóa đơn: %s
                Ngày tạo: %s
                Khách hàng: %s
                Nhân viên: %s
                Mã phiếu thuê: %s
                Phương thức thanh toán: %s
                Tiền cọc: %.0f đ
                Phí phụ thu: %.0f đ
                Lý do phụ thu: %s
                Tổng tiền: %.0f đ
                -------------------------------
                Cảm ơn quý khách đã sử dụng dịch vụ!
                """.formatted(
                        rs.getString("invoice_id"),
                        rs.getDate("invoice_date"),
                        rs.getString("customer_name"),
                        rs.getString("staff_name"),
                        rs.getString("rental_id"),
                        rs.getString("payment_method"),
                        rs.getDouble("prepayment"),
                        rs.getDouble("additional_fee"),
                        rs.getString("reason"),
                        rs.getDouble("rental_price")
                );

                invoiceTextFlow.getChildren().clear();
                Text invoiceText = new Text(content);
                invoiceText.setFont(Font.font("Consolas", 14));
                invoiceTextFlow.getChildren().add(invoiceText);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //Ket noi may in de in hoa don
    @FXML
    private void printInvoice() {
        PrinterJob job = PrinterJob.createPrinterJob();
        if (job != null && job.showPrintDialog(invoiceTextFlow.getScene().getWindow())) {
            boolean success = job.printPage(invoiceTextFlow);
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
