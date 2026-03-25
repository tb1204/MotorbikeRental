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
;
public class ManagementSystemStaffController {

    @FXML
    private AnchorPane loginPane;
    @FXML
    private AnchorPane staffPane;

    //login_accounts
    @FXML
    private TextField idField1;
    @FXML
    private TextField nameField1;
    @FXML
    private TextField passField1;
    @FXML
    private ChoiceBox<String> roleChoice1;

    @FXML
    private TableView<login_accounts> table1;
    @FXML
    private TableColumn<login_accounts, String> idColumn1;
    @FXML
    private TableColumn<login_accounts, String> userColumn1;
    @FXML
    private TableColumn<login_accounts, String> passColumn1;
    @FXML
    private TableColumn<login_accounts, String> roleColumn1;
    @FXML
    private ObservableList<login_accounts> accountList = FXCollections.observableArrayList();

    //staffs
    @FXML
    private TextField idField2;
    @FXML
    private TextField nameField2;
    @FXML
    private DatePicker datePicker2;
    @FXML
    private ChoiceBox<String> genderChoice2;

    @FXML
    private TextField cccdtField2;
    @FXML
    private Button cccdt_btnField2;
    @FXML
    private TextField cccdsField2;
    @FXML
    private Button cccds_btnField2;

    @FXML
    private TableView<staffs> table2;
    @FXML
    private TableColumn<staffs, String> idColumn2;
    @FXML
    private TableColumn<staffs, String> nameColumn2;
    @FXML
    private TableColumn<staffs, String> dateColumn2;
    @FXML
    private TableColumn<staffs, String> genderColumn2;
    @FXML
    private TableColumn<staffs, ImageView> cccdtColumn2;
    @FXML
    private TableColumn<staffs, ImageView> cccdsColumn2;
    @FXML
    private ObservableList<staffs> staffList = FXCollections.observableArrayList();
// /////////////////// code xu ly cac su kien
    //login_accounts
    @FXML
    private Button login;
    @FXML
    private Button staff;

    @FXML
    private void btnManageStaff(ActionEvent event) {
        loginPane.setVisible(false);
        staffPane.setVisible(true);
    }

    @FXML
    private void btnManageLogin(ActionEvent event) {
        loginPane.setVisible(true);
        staffPane.setVisible(false);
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
        loginPane.setVisible(true);
        staffPane.setVisible(false);

        //login_accounts
        roleChoice1.getItems().addAll("ADMIN", "EMPLOYEE");

        idColumn1.setCellValueFactory(new PropertyValueFactory<login_accounts, String>("id"));
        userColumn1.setCellValueFactory(new PropertyValueFactory<login_accounts, String>("username"));
        passColumn1.setCellValueFactory(new PropertyValueFactory<login_accounts, String>("password"));
        roleColumn1.setCellValueFactory(new PropertyValueFactory<login_accounts, String>("role"));

        table1.setItems(accountList);

        table1.setOnMouseClicked(e -> {
            login_accounts acc = table1.getSelectionModel().getSelectedItem();
            if (acc != null) {
                idField1.setText(acc.getId());
                nameField1.setText(acc.getUsername());
                passField1.setText(acc.getPassword());
                roleChoice1.setValue(acc.getRole());
            }
        });
        loadData1();

        //staff
        genderChoice2.getItems().addAll("Male", "Female");
        idColumn2.setCellValueFactory(new PropertyValueFactory<staffs, String>("staffId"));
        nameColumn2.setCellValueFactory(new PropertyValueFactory<staffs, String>("staffName"));
        dateColumn2.setCellValueFactory(new PropertyValueFactory<staffs, String>("staffDate"));
        genderColumn2.setCellValueFactory(new PropertyValueFactory<staffs, String>("staffGender"));
        cccdtColumn2.setCellValueFactory(new PropertyValueFactory<staffs, ImageView>("staff_cccdt"));
        cccdsColumn2.setCellValueFactory(new PropertyValueFactory<staffs, ImageView>("staff_cccds"));

        table2.setItems(staffList);

        table2.setOnMouseClicked(e -> {
            staffs acc = table2.getSelectionModel().getSelectedItem();
            if (acc != null) {
               idField2.setText(acc.getStaffId());
               nameField2.setText(acc.getStaffName());
               datePicker2.setValue(acc.getStaffDate());
               genderChoice2.setValue(acc.getStaffGender());
               cccdtField2.setText(acc.getStaff_cccdt());
               cccdsField2.setText(acc.getStaff_cccds());
            }
        });

        //load image vao tableView
        cccdtColumn2.setCellValueFactory(cellData->{
            String path = cellData.getValue().getStaff_cccdt();
            ImageView imageView = createImage(path);
            return new ReadOnlyObjectWrapper<>(imageView);
        });

        cccdsColumn2.setCellValueFactory(cellData->{
            String path = cellData.getValue().getStaff_cccds();
            ImageView imageView = createImage(path);
            return new ReadOnlyObjectWrapper<>(imageView);
        });

        //Phong ta anh cccd
        cccdtColumn2.setCellFactory(col -> {
            TableCell<staffs, ImageView> cell = new TableCell<>() {
                @Override
                protected void updateItem(ImageView item, boolean empty) {
                    super.updateItem(item, empty);
                    setGraphic(empty ? null : item);
                    setAlignment(Pos.CENTER);
                }
            };
            cell.setOnMouseClicked(e -> {
                // Lấy object Staff của dòng hiện tại
                staffs st = cell.getTableView().getItems().get(cell.getIndex());
                String path = st.getStaff_cccdt();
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

        cccdsColumn2.setCellFactory(col -> {
            TableCell<staffs, ImageView> cell = new TableCell<>() {
                @Override
                protected void updateItem(ImageView item, boolean empty) {
                    super.updateItem(item, empty);
                    setGraphic(empty ? null : item);
                    setAlignment(Pos.CENTER);
                }
            };
            cell.setOnMouseClicked(e -> {
                // Lấy object Staff của dòng hiện tại
                staffs st = cell.getTableView().getItems().get(cell.getIndex());
                String path = st.getStaff_cccds();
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
        loadData2();

    }
//Xu ly giao dien Account
    @FXML
    public void addAccount(ActionEvent event) {
        String id = idField1.getText();
        String username = nameField1.getText();
        String password = passField1.getText();
        String role = (String)roleChoice1.getValue();

        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("INSERT INTO login_accounts(staff_id, username, password, role) VALUES (?, ?, ?, ?)");
            stm.setString(1, id);
            stm.setString(2, username);
            stm.setString(3, password);
            stm.setString(4, role);
            stm.executeUpdate();

            loadData1();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void loadData1() {
        accountList.clear();
        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            Statement stm = connect.createStatement();
            ResultSet result = stm.executeQuery("SELECT * FROM login_accounts");
            while (result.next()) {
                accountList.add(new login_accounts(result.getString("staff_id"), result.getString("username"),
                        result.getString("password"), result.getString("role")));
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
                idField1.clear();
                nameField1.clear();
                passField1.clear();
                roleChoice1.getSelectionModel().clearSelection();
            }
        });
    }

    @FXML
    public void add1(ActionEvent event){
        idField1.clear();
        nameField1.clear();
        passField1.clear();
        roleChoice1.getSelectionModel().clearSelection();
        idField1.requestFocus();
    }

    @FXML
    public void update1(ActionEvent event){
        String id = idField1.getText();
        String username = nameField1.getText();
        String password = passField1.getText();
        String role = (String)roleChoice1.getValue();
        if (id.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Chọn một tài khoản để sửa!");
            alert.setHeaderText(null);
            alert.showAndWait();
            return;
        }

        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("UPDATE login_accounts SET username=?, password=?, role=? WHERE staff_id=?");
            stm.setString(1, username);
            stm.setString(2, password);
            stm.setString(3, role);
            stm.setString(4, id);

            if(stm.executeUpdate()>0){
                Alert alert1 = new Alert(Alert.AlertType.INFORMATION, "Đã sửa thành công!");
                alert1.setHeaderText(null);
                alert1.showAndWait();
                loadData1();
            }
            else{
                Alert alert2 = new Alert(Alert.AlertType.ERROR, "Không tìm thấy tài khoản cần sửa");
                alert2.setHeaderText(null);
                alert2.showAndWait();
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void delete1(ActionEvent event){
        String id = idField1.getText();
        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("DELETE FROM login_accounts WHERE staff_id=?");
            stm.setString(1, id);

            if(stm.executeUpdate()>0){
                Alert alert1 = new Alert(Alert.AlertType.INFORMATION, "Đã xóa thành công!");
                alert1.setHeaderText(null);
                alert1.showAndWait();
                loadData1();
            }
            else{
                Alert alert2 = new Alert(Alert.AlertType.ERROR, "Không tìm thấy tài khoản cần xóa");
                alert2.setHeaderText(null);
                alert2.showAndWait();
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

// Xu ly giao dien Staff
    @FXML
    public void chooseCCCDT(ActionEvent event){
        FileChooser fc = new FileChooser();
        fc.setTitle("Chọn ảnh cccd");

        fc.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("ảnh", "*.jpg", "*.png", "*.gif", "*.jpeg", "*.bmp"));
        Stage stage1 = (Stage) ((Node) event.getSource()).getScene().getWindow();
        File selectedFile = fc.showOpenDialog(stage1);
        if (selectedFile != null) {
            cccdtField2.setText(selectedFile.getAbsolutePath());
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
            cccdsField2.setText(selectedFile.getAbsolutePath());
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
    public void addStaff(ActionEvent event){
        String staffId = idField2.getText();
        String staffName = nameField2.getText();
        LocalDate staffDate = datePicker2.getValue();
        String staffGender = (String)genderChoice2.getValue();
        String staffCccdT = (String)cccdtField2.getText();
        String staffCccdS = (String)cccdsField2.getText();

        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("INSERT INTO staffs(staff_id, fullname, birthday, gender, cccd_front, cccd_back) VALUES (?, ?, ?, ?, ?, ?)");
            stm.setString(1, staffId);
            stm.setString(2, staffName);
            stm.setDate(3, Date.valueOf(staffDate));
            stm.setString(4, staffGender);
            stm.setString(5, staffCccdT);
            stm.setString(6, staffCccdS);
            stm.executeUpdate();

            loadData2();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void loadData2() {
        staffList.clear();
        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            Statement stm = connect.createStatement();
            ResultSet result = stm.executeQuery("SELECT * FROM staffs");
            while (result.next()) {
                staffList.add(new staffs(result.getString("staff_id"), result.getString("fullname"),
                        result.getDate("birthday").toLocalDate(), result.getString("gender"),
                        result.getString("cccd_front"), result.getString("cccd_back")));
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
                idField2.clear();
                nameField2.clear();
                datePicker2.setValue(null);
                genderChoice2.getSelectionModel().clearSelection();
                cccdtField2.clear();
                cccdsField2.clear();
            }
        });
    }

    @FXML
    public void add2(ActionEvent event){
        table2.getSelectionModel().clearSelection();
        idField2.clear();
        nameField2.clear();
        datePicker2.setValue(null);
        //datePicker2.getEditor().clear();
        genderChoice2.getSelectionModel().clearSelection();
        genderChoice2.setValue(null);
        cccdtField2.clear();
        cccdsField2.clear();
        idField2.requestFocus();
    }

    @FXML
    public void update2(ActionEvent event){
        String staffId = idField2.getText();
        String staffName = nameField2.getText();
        LocalDate staffDate = datePicker2.getValue();
        String staffGender = (String)genderChoice2.getValue();
        String staffCccdT = (String)cccdtField2.getText();
        String staffCccdS = (String)cccdsField2.getText();
        if (staffId.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Chọn thông tin nhân viên muốn sửa");
            alert.setHeaderText(null);
            alert.showAndWait();
            return;
        }

        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("UPDATE staffs SET fullname=?, birthday=?, gender=?, cccd_front=?, cccd_back=? WHERE staff_id=?");
            stm.setString(1, staffName);
            stm.setDate(2, Date.valueOf(staffDate));
            stm.setString(3, staffGender);
            stm.setString(4, staffCccdT);
            stm.setString(5, staffCccdS);
            stm.setString(6, staffId);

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
        String id = idField2.getText();
        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("DELETE FROM staffs WHERE staff_id=?");
            stm.setString(1, id);

            if(stm.executeUpdate()>0){
                Alert alert1 = new Alert(Alert.AlertType.INFORMATION, "Đã xóa thành công!");
                alert1.setHeaderText(null);
                alert1.showAndWait();
                loadData2();
            }
            else{
                Alert alert2 = new Alert(Alert.AlertType.ERROR, "Không tìm thấy thông tin nhân viên cần xóa");
                alert2.setHeaderText(null);
                alert2.showAndWait();
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }



}


