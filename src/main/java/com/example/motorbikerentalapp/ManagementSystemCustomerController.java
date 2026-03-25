package com.example.motorbikerentalapp;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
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
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;

public class ManagementSystemCustomerController {

    @FXML
    private TextField idField;
    @FXML
    private TextField nameField;
    @FXML
    private TextField addressField;
    @FXML
    private TextField id_cccdField;
    @FXML
    private TextField phoneField;
    @FXML
    private TextField bank_accountField;
    @FXML
    private ChoiceBox<String> bank_nameChoiceBox;
    @FXML
    private TextField cccd_tField;
    @FXML
    private Button cccd_tBtn;
    @FXML
    private TextField cccd_sField;
    @FXML
    private Button cccd_sBtn;
    @FXML
    private TextField emailField;

    @FXML
    private TableView<customers> table;
    @FXML
    private TableColumn<customers, String> idColumn;
    @FXML
    private TableColumn<customers, String> nameColumn;
    @FXML
    private TableColumn<customers, String> addressColumn;
    @FXML
    private TableColumn<customers, String> id_cccdColumn;
    @FXML
    private TableColumn<customers, String> phoneColumn;
    @FXML
    private TableColumn<customers, String> bank_accountColumn;
    @FXML
    private TableColumn<customers, String> bank_nameColumn;
    @FXML
    private TableColumn<customers, ImageView> cccd_tColumn;
    @FXML
    private TableColumn<customers, ImageView> cccd_sColumn;
    @FXML
    private TableColumn<customers, String> emailColumn;
    @FXML
    private ObservableList<customers> customerList = FXCollections.observableArrayList();

//code xu ly cac su kien

    @FXML
    private AnchorPane customersPane;

    @FXML
    private void btnManageCustomer(ActionEvent event) {
        customersPane.setVisible(true);
    }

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

        bank_nameChoiceBox.getItems().addAll("Agribank", "BIDV (BID)", "VietinBank (CTG)", "Vietcombank (VCB)", "VPBank (VPB)", "MBBank (MBB)", "Techcombank (TCB)", "Sacombank (STB)", "TPBank (TPB)", "Oceanbank", "GPBank", "CB");

        idColumn.setCellValueFactory(new PropertyValueFactory<customers, String>("customerId"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<customers, String>("customerName"));
        addressColumn.setCellValueFactory(new PropertyValueFactory<customers, String>("customerAddress"));
        id_cccdColumn.setCellValueFactory(new PropertyValueFactory<customers, String>("customerId_cccd"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<customers, String>("customerPhone"));
        bank_accountColumn.setCellValueFactory(new PropertyValueFactory<customers, String>("customerBank_account"));
        bank_nameColumn.setCellValueFactory(new PropertyValueFactory<customers, String>("customerBank_name"));
        cccd_tColumn.setCellValueFactory(new PropertyValueFactory<customers, ImageView>("customerCccd_t"));
        cccd_sColumn.setCellValueFactory(new PropertyValueFactory<customers, ImageView>("customerCccd_s"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<customers, String>("customerEmail"));

        table.setItems(customerList);

        table.setOnMouseClicked(e -> {
            customers acc = table.getSelectionModel().getSelectedItem();
            if (acc != null) {
                idField.setText(acc.getCustomerId());
                nameField.setText(acc.getCustomerName());
                addressField.setText(acc.getCustomerAddress());
                id_cccdField.setText(acc.getCustomerId_cccd());
                phoneField.setText(acc.getCustomerPhone());
                bank_accountField.setText(acc.getCustomerBank_account());
                bank_nameChoiceBox.setValue(acc.getCustomerBank_name());
                cccd_tField.setText(acc.getCustomerCccd_t());
                cccd_sField.setText(acc.getCustomerCccd_s());
                emailField.setText(acc.getCustomerEmail());
            }
        });

        //load image vao tableView
        cccd_tColumn.setCellValueFactory(cellData->{
            String path = cellData.getValue().getCustomerCccd_t();
            ImageView imageView = createImage(path);
            return new ReadOnlyObjectWrapper<>(imageView);
        });

        cccd_sColumn.setCellValueFactory(cellData->{
            String path = cellData.getValue().getCustomerCccd_s();
            ImageView imageView = createImage(path);
            return new ReadOnlyObjectWrapper<>(imageView);
        });

        //Phong ta anh cccd
        cccd_tColumn.setCellFactory(col -> {
            TableCell<customers, ImageView> cell = new TableCell<>() {
                @Override
                protected void updateItem(ImageView item, boolean empty) {
                    super.updateItem(item, empty);
                    setGraphic(empty ? null : item);
                    setAlignment(Pos.CENTER);
                }
            };
            cell.setOnMouseClicked(e -> {
                // Lấy object Staff của dòng hiện tại
                customers st = cell.getTableView().getItems().get(cell.getIndex());
                String path = st.getCustomerCccd_t();
                if (path == null || path.isBlank()) return;

                Image img = new Image("file:" + path);          // KHÔNG resize
                ImageView big = new ImageView(img);
                big.setPreserveRatio(true);
                big.setFitWidth(600);                           // phóng ở đây

                Stage stage = new Stage();
                stage.setScene(new Scene(new StackPane(big)));
                stage.setTitle("Xem ảnh CCCD");
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.show();
            });
            return cell;
        });

        cccd_sColumn.setCellFactory(col -> {
            TableCell<customers, ImageView> cell = new TableCell<>() {
                @Override
                protected void updateItem(ImageView item, boolean empty) {
                    super.updateItem(item, empty);
                    setGraphic(empty ? null : item);
                    setAlignment(Pos.CENTER);
                }
            };
            cell.setOnMouseClicked(e -> {
                // Lấy object Staff của dòng hiện tại
                customers st = cell.getTableView().getItems().get(cell.getIndex());
                String path = st.getCustomerCccd_s();
                if (path == null || path.isBlank()) return;

                Image img = new Image("file:" + path);          // KHÔNG resize
                ImageView big = new ImageView(img);
                big.setPreserveRatio(true);
                big.setFitWidth(600);                           // phóng ở đây

                Stage stage = new Stage();
                stage.setScene(new Scene(new StackPane(big)));
                stage.setTitle("Xem ảnh CCCD");
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.show();
            });
            return cell;
        });
        //
        loadData();
    }

    @FXML
    public void chooseCCCDT(ActionEvent event){
        FileChooser fc = new FileChooser();
        fc.setTitle("Chọn ảnh cccd");

        fc.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("ảnh", "*.jpg", "*.png", "*.gif", "*.jpeg", "*.bmp"));
        Stage stage1 = (Stage) ((Node) event.getSource()).getScene().getWindow();
        File selectedFile = fc.showOpenDialog(stage1);
        if (selectedFile != null) {
            cccd_tField.setText(selectedFile.getAbsolutePath());
        }
    }

    @FXML
    public void chooseCCCDS(ActionEvent event){
        FileChooser fc = new FileChooser();
        fc.setTitle("Chọn ảnh cccd");

        fc.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("ảnh", "*.jpg", "*.png", "*.gif", "*.jpeg", "*.bmp"));
        Stage stage1 = (Stage) ((Node) event.getSource()).getScene().getWindow();
        File selectedFile = fc.showOpenDialog(stage1);
        if (selectedFile != null) {
            cccd_sField.setText(selectedFile.getAbsolutePath());
        }
    }

    @FXML
    private ImageView createImage(String path){
        if(path==null || path.isEmpty())
            return null;
        try{
            Image image = new Image("file:" +path, 60, 40, true, true); // resize width=60 height=40
            ImageView imageView = new ImageView(image);
            imageView.setPreserveRatio(true);
            return imageView;
        }catch (Exception e) {
            System.out.println("Lỗi load ảnh: " + e.getMessage());
            return null;
        }
    }

    @FXML
    public void addCustomer(ActionEvent event){
        String customerId = idField.getText();
        String customerName = nameField.getText();
        String customerAddress = addressField.getText();
        String customerId_cccd = id_cccdField.getText();
        String customerPhone = phoneField.getText();
        String customerBank_account = bank_accountField.getText();
        String customerBank_name = (String)bank_nameChoiceBox.getValue();
        String customerCccd_t = (String)cccd_tField.getText();
        String customerCccd_s = (String)cccd_sField.getText();
        String customerEmail = emailField.getText();

        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("INSERT INTO customers(customer_id, fullname, address, id_cccd, phone, bank_account, bank_name, cccd_front, cccd_back, email) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
            stm.setString(1, customerId);
            stm.setString(2, customerName);
            stm.setString(3, customerAddress);
            stm.setString(4, customerId_cccd);
            stm.setString(5, customerPhone);
            stm.setString(6, customerBank_account);
            stm.setString(7, customerBank_name);
            stm.setString(8, customerCccd_t);
            stm.setString(9, customerCccd_s);
            stm.setString(10, customerEmail);
            stm.executeUpdate();

            loadData();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void loadData() {
        customerList.clear();
        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            Statement stm = connect.createStatement();
            ResultSet result = stm.executeQuery("SELECT * FROM customers");
            while (result.next()) {
                customerList.add(new customers(result.getString("customer_id"), result.getString("fullname"),
                        result.getString("address"),result.getString("id_cccd"),result.getString("phone"),
                        result.getString("bank_account"), result.getString("bank_name"),
                        result.getString("cccd_front"), result.getString("cccd_back"), result.getString("email")));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void clear(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Bạn có chắc chắn hủy?", ButtonType.YES, ButtonType.NO);
        alert.setTitle("Xác nhận hủy");
        alert.setHeaderText(null);

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                idField.clear();
                nameField.clear();
                addressField.clear();
                id_cccdField.clear();
                phoneField.clear();
                bank_accountField.clear();
                bank_nameChoiceBox.getSelectionModel().clearSelection();
                cccd_tField.clear();
                cccd_sField.clear();
                emailField.clear();
            }
        });
    }

    @FXML
    public void add(ActionEvent event){
        table.getSelectionModel().clearSelection();
        idField.clear();
        nameField.clear();
        addressField.clear();
        id_cccdField.clear();
        phoneField.clear();
        bank_accountField.clear();
        bank_nameChoiceBox.getSelectionModel().clearSelection();
        bank_nameChoiceBox.setValue(null);
        cccd_tField.clear();
        cccd_sField.clear();
        emailField.clear();

        idField.requestFocus();
    }

    @FXML
    public void update(ActionEvent event){
        String customerId = idField.getText();
        String customerName = nameField.getText();
        String customerAddress = addressField.getText();
        String customerId_cccd = id_cccdField.getText();
        String customerPhone = phoneField.getText();
        String customerBank_account = bank_accountField.getText();
        String customerBank_name = (String)bank_nameChoiceBox.getValue();
        String customerCccd_t = (String)cccd_tField.getText();
        String customerCccd_s = (String)cccd_sField.getText();
        String customerEmail = emailField.getText();

        if (customerId.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Chọn thông tin nhân viên muốn sửa");
            alert.setHeaderText(null);
            alert.showAndWait();
            return;
        }

        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("UPDATE customers SET fullname=?, address=?, id_cccd=?, phone=?, bank_account=?, bank_name=?, cccd_front=?, cccd_back=?, email=? WHERE customer_id=?");
            stm.setString(1, customerName);
            stm.setString(2, customerAddress);
            stm.setString(3, customerId_cccd);
            stm.setString(4, customerPhone);
            stm.setString(5, customerBank_account);
            stm.setString(6, customerBank_name);
            stm.setString(7, customerCccd_t);
            stm.setString(8, customerCccd_s);
            stm.setString(9, customerEmail);
            stm.setString(10, customerId);

            if(stm.executeUpdate()>0){
                Alert alert1 = new Alert(Alert.AlertType.INFORMATION, "Đã sửa thành công!");
                alert1.setHeaderText(null);
                alert1.showAndWait();
                loadData();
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
    public void delete(ActionEvent event){
        String id = idField.getText();
        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("DELETE FROM customers WHERE customer_id=?");
            stm.setString(1, id);

            if(stm.executeUpdate()>0){
                Alert alert1 = new Alert(Alert.AlertType.INFORMATION, "Đã xóa thành công!");
                alert1.setHeaderText(null);
                alert1.showAndWait();
                loadData();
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
}
