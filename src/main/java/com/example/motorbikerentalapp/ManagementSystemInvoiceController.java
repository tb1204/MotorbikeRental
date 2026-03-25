package com.example.motorbikerentalapp;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.print.PrinterJob;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

import javafx.stage.Stage;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONObject;

public class ManagementSystemInvoiceController {

//Phieu thue
    @FXML
    private TextField id_ptField;
    @FXML
    private DatePicker datePicker1;
    @FXML
    private ChoiceBox<String> id_khChoice;
    @FXML
    private ChoiceBox<String> id_xeChoice;

    @FXML
    private TextField price_xeField;
    @FXML
    private TextField type_xeField;
    @FXML
    private TextField noteField;
    @FXML
    private TextField prepayField;

    @FXML
    private ChoiceBox<String> methodChoice;
    @FXML
    private DatePicker datePicker2;
    @FXML
    private DatePicker datePicker3;


    @FXML
    private TableView<receipts> table1;
    @FXML
    private TableColumn<receipts, String> id_ptColumn1;
    @FXML
    private TableColumn<receipts, String> date1Column1;
    @FXML
    private TableColumn<receipts, String> id_khColumn1;
    @FXML
    private TableColumn<receipts, String> id_xeColumn1;
    @FXML
    private TableColumn<receipts, String> priceColumn1;
    @FXML
    private TableColumn<receipts, String> typeColumn1;
    @FXML
    private TableColumn<receipts, String> noteColumn1;
    @FXML
    private TableColumn<receipts, String> prepayColumn1;
    @FXML
    private TableColumn<receipts, String> methodColumn1;
    @FXML
    private TableColumn<receipts, String> date2Column1;
    @FXML
    private TableColumn<receipts, String> date3Column1;

    @FXML
    private ObservableList<receipts> receiptList = FXCollections.observableArrayList();


//Hoa don
    @FXML
    private TextField id_hdField2;
    @FXML
    private DatePicker datePickerInvoice2;
    @FXML
    private ChoiceBox<String> id_ptChoiceBox2;
    @FXML
    private TextField id_khField2;

    @FXML
    private ChoiceBox<String> id_nvChoiceBox2;
    @FXML
    private ChoiceBox<String> methodChoiceBox2;
    @FXML
    private TextField prepayField2;
    @FXML
    private TextField add_feeField2;

    @FXML
    private TextField reasonFileld2;
    @FXML
    private TextField total_priceFIeld2;

    @FXML
    private TableView<invoices> table2;
    @FXML
    private TableColumn<invoices, String> id_hdColumn2;
    @FXML
    private TableColumn<invoices, String> dateColumn2;
    @FXML
    private TableColumn<invoices, String> id_ptColumn2;
    @FXML
    private TableColumn<invoices, String> id_khColumn2;
    @FXML
    private TableColumn<invoices, String> id_nvColumn2;
    @FXML
    private TableColumn<invoices, String> methodColumn2;
    @FXML
    private TableColumn<invoices, String> prepayColumn2;
    @FXML
    private TableColumn<invoices, String> addfeeColumn2;
    @FXML
    private TableColumn<invoices, String> reasonColumn2;
    @FXML
    private TableColumn<invoices, String> totalpriceColumn2;

    @FXML
    private ObservableList<invoices> invoiceList = FXCollections.observableArrayList();

    @FXML
    private AnchorPane receiptPane;
    @FXML
    private AnchorPane invoicePane;

    @FXML
    private void btnManageReceipt(ActionEvent event) {
        receiptPane.setVisible(true);
        invoicePane.setVisible(false);
    }

    @FXML
    private void btnManageInvoice(ActionEvent event) {
        receiptPane.setVisible(false);
        invoicePane.setVisible(true);
    }

//
    @FXML
    private double x,y;

    @FXML
    public void handleExit(ActionEvent event){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ManagementSystem.fxml"));
            Parent root = loader.load();

            ManagementSystemController controller = loader.getController();
            controller.handleExit(event); // Gọi được hàm từ controller kia
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void minus(ActionEvent event){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ManagementSystem.fxml"));
            Parent root = loader.load();

            ManagementSystemController controller = loader.getController();
            controller.minus(event); // Gọi được hàm từ controller kia
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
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
    public void initialize() {

    //Phieu thue

        //ChoiceBox cho ma Khach hang
        try (Connection connect = ConectDatabase.connectDB()) {
            PreparedStatement stm = connect.prepareStatement("SELECT DISTINCT customer_id  FROM customers");
            ResultSet rs = stm.executeQuery();
            List<String> types = new ArrayList<>();
            while (rs.next()) {
                types.add(rs.getString("customer_id"));
            }
            id_khChoice.setItems(FXCollections.observableArrayList(types));
        } catch (Exception e) {
            e.printStackTrace();
        }

        //ChoiceBox cho ma Xe
        try (Connection connect = ConectDatabase.connectDB()) {
            PreparedStatement stm = connect.prepareStatement("SELECT DISTINCT vehicle_id  FROM vehicles");
            ResultSet rs = stm.executeQuery();
            List<String> types = new ArrayList<>();
            while (rs.next()) {
                types.add(rs.getString("vehicle_id"));
            }
            id_xeChoice.setItems(FXCollections.observableArrayList(types));
        } catch (Exception e) {
            e.printStackTrace();
        }

        //Tu dong them gia, loai xe khi co Id xe
        id_xeChoice.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            if (newValue != null) {
                try (Connection connect = ConectDatabase.connectDB()) {
                    String sql = "SELECT rental_price, vehicle_type FROM vehicles WHERE vehicle_id = ?";
                    PreparedStatement stmt = connect.prepareStatement(sql);
                    stmt.setString(1, newValue);
                    ResultSet rs = stmt.executeQuery();

                    if (rs.next()) {
                        price_xeField.setText(rs.getString("rental_price"));
                        type_xeField.setText(rs.getString("vehicle_type"));
                    } else {
                        price_xeField.setText("");
                        type_xeField.setText("");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        //ChoiceBox cho phuong thuc thanh toan
        methodChoice.getItems().addAll("CASH", "BANKING");

        id_ptColumn1.setCellValueFactory(new PropertyValueFactory<receipts, String>("receiptId_pt"));
        date1Column1.setCellValueFactory(new PropertyValueFactory<receipts, String>("receiptDate1"));
        id_khColumn1.setCellValueFactory(new PropertyValueFactory<receipts, String>("receiptId_kh"));
        id_xeColumn1.setCellValueFactory(new PropertyValueFactory<receipts, String>("receiptId_xe"));
        priceColumn1.setCellValueFactory(new PropertyValueFactory<receipts, String>("receiptPrice_xe"));
        typeColumn1.setCellValueFactory(new PropertyValueFactory<receipts, String>("receiptType_xe"));
        noteColumn1.setCellValueFactory(new PropertyValueFactory<receipts, String>("receiptNote"));
        prepayColumn1.setCellValueFactory(new PropertyValueFactory<receipts, String>("receiptPrepay"));
        methodColumn1.setCellValueFactory(new PropertyValueFactory<receipts, String>("receiptMethod"));
        date2Column1.setCellValueFactory(new PropertyValueFactory<receipts, String>("receiptDate2"));
        date3Column1.setCellValueFactory(new PropertyValueFactory<receipts, String>("receiptDate3"));

        table1.setItems(receiptList);

        table1.setOnMouseClicked(e -> {
            receipts acc = table1.getSelectionModel().getSelectedItem();
            if (acc != null) {
                id_ptField.setText(acc.getReceiptId_pt());
                datePicker1.setValue(acc.getReceiptDate1());
                id_khChoice.setValue(acc.getReceiptId_kh());
                id_xeChoice.setValue(acc.getReceiptId_xe());
                price_xeField.setText(acc.getReceiptPrice_xe());
                type_xeField.setText(acc.getReceiptType_xe());
                noteField.setText(acc.getReceiptNote());
                prepayField.setText(acc.getReceiptPrepay());
                methodChoice.setValue(acc.getReceiptMethod());
                datePicker2.setValue(acc.getReceiptDate2());
                datePicker3.setValue(acc.getReceiptDate3());
            }
        });
        loadData1();

    //Hoa don

        // ChoiceBox cho ma phieu thue
        try (Connection connect = ConectDatabase.connectDB()) {
            PreparedStatement stm = connect.prepareStatement("SELECT DISTINCT receipt_id FROM rental_receipts");
            ResultSet rs = stm.executeQuery();
            List<String> types = new ArrayList<>();
            while (rs.next()) {
                types.add(rs.getString("receipt_id"));
            }
            id_ptChoiceBox2.setItems(FXCollections.observableArrayList(types));
        } catch (Exception e) {
            e.printStackTrace();
        }

        //ChoiceBox cho ma nhan vien
        try (Connection connect = ConectDatabase.connectDB()) {
            PreparedStatement stm = connect.prepareStatement("SELECT DISTINCT staff_id FROM staffs");
            ResultSet rs = stm.executeQuery();
            List<String> types = new ArrayList<>();
            while (rs.next()) {
                types.add(rs.getString("staff_id"));
            }
            id_nvChoiceBox2.setItems(FXCollections.observableArrayList(types));
        } catch (Exception e) {
            e.printStackTrace();
        }

        //ChoiceBox cho phuong thuc thanh toan
        methodChoiceBox2.getItems().addAll("CASH", "BANKING");

        //Tu dong them id khach hang, tien dat coc khi da co id phieu thu
        id_ptChoiceBox2.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            if (newValue != null) {
                try (Connection connect = ConectDatabase.connectDB()) {
                    String sql = "SELECT customer_id, prepayment FROM rental_receipts WHERE receipt_id=? ";
                    PreparedStatement stmt = connect.prepareStatement(sql);
                    stmt.setString(1, newValue);
                    ResultSet rs = stmt.executeQuery();

                    if (rs.next()) {
                        id_khField2.setText(rs.getString("customer_id"));
                        prepayField2.setText(rs.getString("prepayment"));
                    } else {
                        id_khField2.setText("");
                        prepayField2.setText("");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    //Tinh tong tien total price khi da chon ma phieu thue

        id_ptChoiceBox2.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                calculateTotal(newVal);  // Goi han tinh tong tien
            }
        });

        //Neu co thay doi phu thu thi tinh lai tong tien
        add_feeField2.textProperty().addListener((observable, oldValue, newValue) -> {
            String selectedReceipt = id_ptChoiceBox2.getSelectionModel().getSelectedItem();
            if (selectedReceipt != null && !selectedReceipt.isEmpty()) {
                calculateTotal(selectedReceipt);  // hoi lai ham tinh tong tien
            }
        });

        //
        id_hdColumn2.setCellValueFactory(new PropertyValueFactory<invoices, String>("invoiceId_Hd"));
        dateColumn2.setCellValueFactory(new PropertyValueFactory<invoices, String>("invoiceDate"));
        id_ptColumn2.setCellValueFactory(new PropertyValueFactory<invoices, String>("invoiceId_Pt"));
        id_khColumn2.setCellValueFactory(new PropertyValueFactory<invoices, String>("invoiceId_Kh"));
        id_nvColumn2.setCellValueFactory(new PropertyValueFactory<invoices, String>("invoiceId_Nv"));
        methodColumn2.setCellValueFactory(new PropertyValueFactory<invoices, String>("invoiceMethod"));
        prepayColumn2.setCellValueFactory(new PropertyValueFactory<invoices, String>("invoicePrepay"));
        addfeeColumn2.setCellValueFactory(new PropertyValueFactory<invoices, String>("invoiceAdd_Fee"));
        reasonColumn2.setCellValueFactory(new PropertyValueFactory<invoices, String>("invoiceReason"));
        totalpriceColumn2.setCellValueFactory(new PropertyValueFactory<invoices, String>("invoiceTotal_Price"));


        table2.setItems(invoiceList);

        table2.setOnMouseClicked(e -> {
            invoices acc = table2.getSelectionModel().getSelectedItem();
            if (acc != null) {
                id_hdField2.setText(acc.getInvoiceId_Hd());
                datePickerInvoice2.setValue(acc.getInvoiceDate());
                id_ptChoiceBox2.setValue(acc.getInvoiceId_Pt());
                id_khField2.setText(acc.getInvoiceId_Kh());
                id_nvChoiceBox2.setValue(acc.getInvoiceId_Nv());
                methodChoiceBox2.setValue(acc.getInvoiceMethod());
                prepayField2.setText(acc.getInvoicePrepay());
                add_feeField2.setText(acc.getInvoiceAdd_Fee());
                reasonFileld2.setText(acc.getInvoiceReason());
                total_priceFIeld2.setText(acc.getInvoiceTotal_Price());
            }
        });

        loadData2();

    }

//Xu ly giao dien receipt
    @FXML
    public void addReceipt(ActionEvent event){
        String receiptIdPt = id_ptField.getText();
        LocalDate receiptDate1 = datePicker1.getValue();
        String receiptIdKh = (String)id_khChoice.getValue();
        String receiptIdXe = (String)id_xeChoice.getValue();
        String receiptPriceXe = price_xeField.getText();
        String receiptTypeXe = type_xeField.getText();
        String receiptNote = noteField.getText();
        String receiptPrepay = prepayField.getText();
        String receiptMethod = methodChoice.getValue();
        LocalDate receiptDate2 = datePicker2.getValue();
        LocalDate receiptDate3 = datePicker3.getValue();

        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("INSERT INTO rental_receipts(receipt_id, rental_date, customer_id, vehicle_id, rental_price, vehicle_type, condition_note, prepayment, payment_method, receive_date, return_date) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
            stm.setString(1, receiptIdPt);
            stm.setDate(2, Date.valueOf(receiptDate1));
            stm.setString(3, receiptIdKh);
            stm.setString(4, receiptIdXe);
            stm.setString(5, receiptPriceXe);
            stm.setString(6, receiptTypeXe);
            stm.setString(7, receiptNote);
            stm.setString(8, receiptPrepay);
            stm.setString(9, receiptMethod);
            stm.setDate(10, Date.valueOf(receiptDate2));
            stm.setDate(11, Date.valueOf(receiptDate3));

            stm.executeUpdate();

            //Gui thong tin phieu thue cho emailConsumer
            String email = layEmailKhachHang(receiptIdKh);
            String fullname = layTenKhachHang(receiptIdKh);

            JSONObject json = new JSONObject();
            json.put("email", email);
            json.put("fullname", fullname);

            json.put("receipt_id", receiptIdPt);
            json.put("rental_date", receiptDate1.toString());
            json.put("customer_id", receiptIdKh);
            json.put("vehicle_id", receiptIdXe);
            json.put("rental_price", receiptPriceXe);
            json.put("vehicle_type", receiptTypeXe);
            json.put("condition_note", receiptNote);
            json.put("prepayment", receiptPrepay);
            json.put("payment_method", receiptMethod);
            json.put("receive_date", receiptDate2.toString());
            json.put("return_date", receiptDate3.toString());

            EmailMessageProducer.sendEmailMessage(json.toString());

            loadData1();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void loadData1() {
        receiptList.clear();
        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            Statement stm = connect.createStatement();
            ResultSet result = stm.executeQuery("SELECT * FROM rental_receipts");
            while (result.next()) {
                receiptList.add(new receipts(result.getString("receipt_id"), result.getDate("rental_date").toLocalDate(),
                        result.getString("customer_id"), result.getString("vehicle_id"),
                        result.getString("rental_price"), result.getString("vehicle_type"),
                        result.getString("condition_note"), result.getString("prepayment"),
                        result.getString("payment_method"), result.getDate("receive_date").toLocalDate(), result.getDate("return_date").toLocalDate()));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void clear1(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Bạn có chắc chắn hủy?", ButtonType.YES, ButtonType.NO);
        alert.setTitle("Xác nhận hủy");
        alert.setHeaderText(null);

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                id_ptField.clear();
                datePicker1.setValue(null);
                id_khChoice.getSelectionModel().clearSelection();
                id_xeChoice.getSelectionModel().clearSelection();
                price_xeField.clear();
                type_xeField.clear();
                noteField.clear();
                prepayField.clear();
                methodChoice.getSelectionModel().clearSelection();
                datePicker2.setValue(null);
                datePicker3.setValue(null);
            }
        });
    }

    @FXML
    public void add1(ActionEvent event){
        table1.getSelectionModel().clearSelection();
        id_ptField.clear();
        datePicker1.setValue(null);
        id_khChoice.getSelectionModel().clearSelection();
        id_khChoice.setValue(null);
        id_xeChoice.getSelectionModel().clearSelection();
        id_xeChoice.setValue(null);
        price_xeField.clear();
        type_xeField.clear();
        noteField.clear();
        prepayField.clear();
        methodChoice.getSelectionModel().clearSelection();
        methodChoice.setValue(null);
        datePicker2.setValue(null);
        datePicker3.setValue(null);
        id_ptField.requestFocus();
    }

    @FXML
    public void update1(ActionEvent event){
        String receiptIdPt = id_ptField.getText();
        LocalDate receiptDate1 = datePicker1.getValue();
        String receiptIdKh = (String)id_khChoice.getValue();
        String receiptIdXe = (String)id_xeChoice.getValue();
        String receiptPriceXe = price_xeField.getText();
        String receiptTypeXe = type_xeField.getText();
        String receiptNote = noteField.getText();
        String receiptPrepay = prepayField.getText();
        String receiptMethod = methodChoice.getValue();
        LocalDate receiptDate2 = datePicker2.getValue();
        LocalDate receiptDate3 = datePicker3.getValue();

        if (receiptIdPt.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Chọn thông tin muốn sửa");
            alert.setHeaderText(null);
            alert.showAndWait();
            return;
        }

        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("UPDATE rental_receipts SET rental_date=?, customer_id=?, vehicle_id=?, rental_price=?, vehicle_type=?, condition_note=?, prepayment=?, payment_method=?, receive_date=?, return_date=? WHERE receipt_id=?");
            stm.setDate(1, Date.valueOf(receiptDate1));
            stm.setString(2, receiptIdKh);
            stm.setString(3, receiptIdXe);
            stm.setString(4, receiptPriceXe);
            stm.setString(5, receiptTypeXe);
            stm.setString(6, receiptNote);
            stm.setString(7, receiptPrepay);
            stm.setString(8, receiptMethod);
            stm.setDate(9, Date.valueOf(receiptDate2));
            stm.setDate(10, Date.valueOf(receiptDate3));
            stm.setString(11, receiptIdPt);

            if(stm.executeUpdate()>0){
                Alert alert1 = new Alert(Alert.AlertType.INFORMATION, "Đã sửa thành công!");
                alert1.setHeaderText(null);
                alert1.showAndWait();
                loadData1();
            }
            else{
                Alert alert2 = new Alert(Alert.AlertType.ERROR, "Không tìm thấy thông tin nhân viên cần sửa");
                alert2.setHeaderText(null);
                alert2.showAndWait();
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void delete1(ActionEvent event){
        String id = id_ptField.getText();
        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("DELETE FROM rental_receipts WHERE receipt_id=?");
            stm.setString(1, id);

            if(stm.executeUpdate()>0){
                Alert alert1 = new Alert(Alert.AlertType.INFORMATION, "Đã xóa thành công!");
                alert1.setHeaderText(null);
                alert1.showAndWait();
                loadData1();
            }
            else{
                Alert alert2 = new Alert(Alert.AlertType.ERROR, "Không tìm thấy thông tin cần xóa");
                alert2.setHeaderText(null);
                alert2.showAndWait();
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public String layEmailKhachHang(String maKH) {
        String query = "SELECT email FROM customers WHERE customer_id = ?";
        try (Connection connect = ConectDatabase.connectDB()) {
            PreparedStatement stm = connect.prepareStatement(query);
            stm.setString(1, maKH);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) return rs.getString("email");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    @FXML
    public String layTenKhachHang(String maKH) {
        String query = "SELECT fullname FROM customers WHERE customer_id = ?";
        try (Connection connect = ConectDatabase.connectDB()) {
            PreparedStatement stm = connect.prepareStatement(query);
            stm.setString(1, maKH);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) return rs.getString("fullname");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Khách hàng";
    }


//Xu ly giao dien invoice

    @FXML
    public void addInvoice(ActionEvent event){

        String invoiceIdHd = id_hdField2.getText();
        LocalDate invoiceDate = datePickerInvoice2.getValue();
        String invoiceIdPt = (String)id_ptChoiceBox2.getValue();
        String invoiceIdKh = id_khField2.getText();
        String invoiceIdNv = id_nvChoiceBox2.getValue();
        String invoiceMethod = (String)methodChoiceBox2.getValue();
        String invoicePrepay = prepayField2.getText();
        String invoiceAddFee = add_feeField2.getText();
        String invoiceReason = reasonFileld2.getText();
        String invoiceTotalPrice = total_priceFIeld2.getText();

        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("INSERT INTO invoices(invoice_id, invoice_date, rental_id, customer_id, staff_id, payment_method, prepayment, additional_fee, reason, rental_price) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
            stm.setString(1, invoiceIdHd);
            stm.setDate(2, Date.valueOf(invoiceDate));
            stm.setString(3, invoiceIdPt);
            stm.setString(4, invoiceIdKh);
            stm.setString(5, invoiceIdNv);
            stm.setString(6, invoiceMethod);
            stm.setString(7, invoicePrepay);
            stm.setString(8, invoiceAddFee);
            stm.setString(9, invoiceReason);
            stm.setString(10, invoiceTotalPrice);

            stm.executeUpdate();

            loadData2();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void loadData2() {
        invoiceList.clear();
        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            Statement stm = connect.createStatement();
            ResultSet result = stm.executeQuery("SELECT * FROM invoices");
            while (result.next()) {
                invoiceList.add(new invoices(
                        result.getString("invoice_id"), result.getDate("invoice_date").toLocalDate(),
                        result.getString("rental_id"), result.getString("customer_id"),
                        result.getString("staff_id"), result.getString("payment_method"),
                        result.getString("prepayment"), result.getString("additional_fee"),
                        result.getString("reason"), result.getString("rental_price")
                ));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void clear2(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Bạn có chắc chắn hủy?", ButtonType.YES, ButtonType.NO);
        alert.setTitle("Xác nhận hủy");
        alert.setHeaderText(null);

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                id_hdField2.clear();
                datePickerInvoice2.setValue(null);
                id_ptChoiceBox2.getSelectionModel().clearSelection();
                id_khField2.clear();
                id_nvChoiceBox2.getSelectionModel().clearSelection();
                methodChoiceBox2.getSelectionModel().clearSelection();
                prepayField2.clear();
                add_feeField2.clear();
                reasonFileld2.clear();
                total_priceFIeld2.clear();
            }
        });
    }

    @FXML
    public void add2(ActionEvent event){
        table2.getSelectionModel().clearSelection();
        id_hdField2.clear();
        datePickerInvoice2.setValue(null);
        id_ptChoiceBox2.getSelectionModel().clearSelection();
        id_ptChoiceBox2.setValue(null);
        id_khField2.clear();
        id_nvChoiceBox2.getSelectionModel().clearSelection();
        id_nvChoiceBox2.setValue(null);
        methodChoiceBox2.getSelectionModel().clearSelection();
        methodChoiceBox2.setValue(null);
        prepayField2.clear();
        add_feeField2.clear();
        reasonFileld2.clear();
        total_priceFIeld2.clear();
        id_hdField2.requestFocus();
    }

    @FXML
    public void update2(ActionEvent event){
        String invoiceIdHd = id_hdField2.getText();
        LocalDate invoiceDate = datePickerInvoice2.getValue();
        String invoiceIdPt = (String)id_ptChoiceBox2.getValue();
        String invoiceIdKh = id_khField2.getText();
        String invoiceIdNv = id_nvChoiceBox2.getValue();
        String invoiceMethod = (String)methodChoiceBox2.getValue();
        String invoicePrepay = prepayField2.getText();
        String invoiceAddFee = add_feeField2.getText();
        String invoiceReason = reasonFileld2.getText();
        String invoiceTotalPrice = total_priceFIeld2.getText();

        if (invoiceIdHd.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Chọn thông tin muốn sửa");
            alert.setHeaderText(null);
            alert.showAndWait();
            return;
        }

        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("UPDATE invoices SET invoice_date=?, rental_id=?, customer_id=?, staff_id=?, payment_method=?, prepayment=?, additional_fee=?, reason=?, rental_price=? WHERE invoice_id=?");

            stm.setDate(1, Date.valueOf(invoiceDate));
            stm.setString(2, invoiceIdPt);
            stm.setString(3, invoiceIdKh);
            stm.setString(4, invoiceIdNv);
            stm.setString(5, invoiceMethod);
            stm.setString(6, invoicePrepay);
            stm.setString(7, invoiceAddFee);
            stm.setString(8, invoiceReason);
            stm.setString(9, invoiceTotalPrice);
            stm.setString(10, invoiceIdHd);

            if(stm.executeUpdate()>0){
                Alert alert1 = new Alert(Alert.AlertType.INFORMATION, "Đã sửa thành công!");
                alert1.setHeaderText(null);
                alert1.showAndWait();
                loadData2();
            }
            else{
                Alert alert2 = new Alert(Alert.AlertType.ERROR, "Không tìm thấy thông tin nhân viên cần sửa");
                alert2.setHeaderText(null);
                alert2.showAndWait();
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void delete2(ActionEvent event){
        String id = id_hdField2.getText();
        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("DELETE FROM invoices WHERE invoice_id =?");
            stm.setString(1, id);

            if(stm.executeUpdate()>0){
                Alert alert1 = new Alert(Alert.AlertType.INFORMATION, "Đã xóa thành công!");
                alert1.setHeaderText(null);
                alert1.showAndWait();
                loadData2();
            }
            else{
                Alert alert2 = new Alert(Alert.AlertType.ERROR, "Không tìm thấy thông tin cần xóa");
                alert2.setHeaderText(null);
                alert2.showAndWait();
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    private void calculateTotal(String receiptId) {
        try (Connection connect = ConectDatabase.connectDB()) {
            String sql = "SELECT rental_price, receive_date, return_date, prepayment " +
                    "FROM rental_receipts WHERE receipt_id = ?";
            PreparedStatement stmt = connect.prepareStatement(sql);
            stmt.setString(1, receiptId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                BigDecimal pricePerDay = rs.getBigDecimal("rental_price");
                LocalDate receiveDate = rs.getDate("receive_date").toLocalDate();
                LocalDate returnDate = rs.getDate("return_date").toLocalDate();
                BigDecimal prepayment = rs.getBigDecimal("prepayment");

                long days = ChronoUnit.DAYS.between(receiveDate, returnDate);
                if (days <= 0) days = 1; // Toi thieu la 1 ngay

                BigDecimal base = pricePerDay.multiply(BigDecimal.valueOf(days));

                // Lay phu thu
                BigDecimal addFee = BigDecimal.ZERO;
                try {
                    addFee = new BigDecimal(add_feeField2.getText().trim());
                } catch (Exception e) {
                    addFee = BigDecimal.ZERO;
                }

                // tinh tong tien
                BigDecimal total = base.subtract(prepayment).add(addFee);

                // Gan vao textfield tong tien
                total_priceFIeld2.setText(total.toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

//xu ly in hoa don
    @FXML
    private ChoiceBox<String> invoiceIdChoiceBox;
    @FXML
    private TextFlow invoiceTextFlow;
    @FXML Button inBtn;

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


    @FXML
    public void goPrintInvoice(ActionEvent e) throws IOException {
        try{
            // Lấy Stage hiện tại
            Stage stage = (Stage)((Node)e.getSource()).getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("PrintInvoice.fxml"));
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
    public void goPrintReceipt(ActionEvent e) throws IOException {
        try{
            // Lấy Stage hiện tại
            Stage stage = (Stage)((Node)e.getSource()).getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("PrintReceipt.fxml"));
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
