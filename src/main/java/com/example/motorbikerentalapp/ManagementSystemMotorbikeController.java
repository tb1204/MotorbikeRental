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
import java.util.ArrayList;
import java.util.List;


public class ManagementSystemMotorbikeController {

//Khai bao cho scene nhap thong tin xe
    @FXML
    private TextField idField;
    @FXML
    private TextField typeField;
    @FXML
    private TextField nameField;
    @FXML
    private TextField licenseField;
    @FXML
    private TextField featureField;
    @FXML
    private ChoiceBox<String> statusChoice;
    @FXML
    private TextField priceField;
    @FXML
    private TextField imageField;
    @FXML
    private Button image_btn;

    @FXML
    private TableView<vehicles> table;
    @FXML
    private TableColumn<vehicles, String> idColumn;
    @FXML
    private TableColumn<vehicles, String> typeColumn;
    @FXML
    private TableColumn<vehicles, String> nameColumn;
    @FXML
    private TableColumn<vehicles, String> licenseColumn;
    @FXML
    private TableColumn<vehicles, String> featureColumn;
    @FXML
    private TableColumn<vehicles, String> statusColumn;
    @FXML
    private TableColumn<vehicles, String> priceColumn;
    @FXML
    private TableColumn<vehicles, ImageView> imageColumn;

    @FXML
    private ObservableList<vehicles> vehicleList = FXCollections.observableArrayList();
//Khai cho cho scene loc thong tin xe
    @FXML
    private TableColumn<vehicles, String> idColumn1;
    @FXML
    private TableColumn<vehicles, String> typeColumn1;
    @FXML
    private TableColumn<vehicles, String> nameColumn1;
    @FXML
    private TableColumn<vehicles, String> licenseColumn1;
    @FXML
    private TableColumn<vehicles, String> featureColumn1;
    @FXML
    private TableColumn<vehicles, String> statusColumn1;
    @FXML
    private TableColumn<vehicles, String> priceColumn1;
    @FXML
    private TableColumn<vehicles, ImageView> imageColumn1;

    @FXML
    private ChoiceBox<String> priceChoiceBox;
    @FXML
    private ChoiceBox<String> typeChoiceBox;
    @FXML
    private Label priceCountLabel;
    @FXML
    private Label typeCountLabel;
    @FXML
    private TableView<vehicles> table1;
    @FXML
    private ObservableList<vehicles> listPrice = FXCollections.observableArrayList();
    @FXML
    private ObservableList<vehicles> listType = FXCollections.observableArrayList();

    //visible 2 scene
    @FXML
    private AnchorPane ManagePane;
    @FXML
    private AnchorPane FilterPane;

    @FXML
    private void btnManageVehicle(ActionEvent event) {
        FilterPane.setVisible(false);
        ManagePane.setVisible(true);
    }

    @FXML
    private void btnManageFilter(ActionEvent event) {
        ManagePane.setVisible(false);
        FilterPane.setVisible(true);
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

//Table View 0
        statusChoice.getItems().addAll("AVAILABLE", "RENTED", "MAINTENANCE");

        idColumn.setCellValueFactory(new PropertyValueFactory<vehicles, String>("vehicleId"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<vehicles, String>("vehicleType"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<vehicles, String>("vehicleName"));
        licenseColumn.setCellValueFactory(new PropertyValueFactory<vehicles, String>("vehicleLisence"));
        featureColumn.setCellValueFactory(new PropertyValueFactory<vehicles, String>("vehicleFeature"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<vehicles, String>("vehicleStatus"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<vehicles, String>("vehiclePrice"));
        imageColumn.setCellValueFactory(new PropertyValueFactory<vehicles, ImageView>("vehicleImage"));

        table.setItems(vehicleList);

        table.setOnMouseClicked(e -> {
            vehicles acc = table.getSelectionModel().getSelectedItem();
            if (acc != null) {
                idField.setText(acc.getVehicleId());
                typeField.setText(acc.getVehicleType());
                nameField.setText(acc.getVehicleName());
                licenseField.setText(acc.getVehicleLisence());
                featureField.setText(acc.getVehicleFeature());
                statusChoice.setValue(acc.getVehicleStatus());
                priceField.setText(acc.getVehiclePrice());
                imageField.setText(acc.getVehicleImage());
            }
        });

        //load image vao tableView
        imageColumn.setCellValueFactory(cellData->{
            String path = cellData.getValue().getVehicleImage();
            ImageView imageView = createImage(path);
            return new ReadOnlyObjectWrapper<>(imageView);
        });

        //Phong ta anh cccd
        imageColumn.setCellFactory(col -> {
            TableCell<vehicles, ImageView> cell = new TableCell<>() {
                @Override
                protected void updateItem(ImageView item, boolean empty) {
                    super.updateItem(item, empty);
                    setGraphic(empty ? null : item);
                    setAlignment(Pos.CENTER);
                }
            };
            cell.setOnMouseClicked(e -> {
                // Lấy object Staff của dòng hiện tại
                vehicles st = cell.getTableView().getItems().get(cell.getIndex());
                String path = st.getVehicleImage();
                if (path == null || path.isBlank()) return;

                Image img = new Image("file:" + path);          //  resize
                ImageView big = new ImageView(img);
                big.setPreserveRatio(true);
                big.setFitWidth(600);                           // phóng ở đây

                Stage stage = new Stage();
                stage.setScene(new Scene(new StackPane(big)));
                stage.setTitle("Xem ảnh xe");
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.show();
            });
            return cell;
        });
        //
        loadData();
//TableView 1
    idColumn1.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
    typeColumn1.setCellValueFactory(new PropertyValueFactory<>("vehicleType"));
    nameColumn1.setCellValueFactory(new PropertyValueFactory<>("vehicleName"));
    licenseColumn1.setCellValueFactory(new PropertyValueFactory<>("vehicleLisence"));
    featureColumn1.setCellValueFactory(new PropertyValueFactory<>("vehicleFeature"));
    statusColumn1.setCellValueFactory(new PropertyValueFactory<>("vehicleStatus"));
    priceColumn1.setCellValueFactory(new PropertyValueFactory<>("vehiclePrice"));
    imageColumn1.setCellValueFactory(cellData -> {
        String path = cellData.getValue().getVehicleImage();
        ImageView imageView = createImage(path);
        return new ReadOnlyObjectWrapper<>(imageView);
    });

    imageColumn1.setCellFactory(col -> {
        TableCell<vehicles, ImageView> cell = new TableCell<>() {
            @Override
            protected void updateItem(ImageView item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : item);
                setAlignment(Pos.CENTER);
            }
        };
        cell.setOnMouseClicked(e -> {
            vehicles v = cell.getTableView().getItems().get(cell.getIndex());
            String path = v.getVehicleImage();
            if (path == null || path.isBlank()) return;
            Image img = new Image("file:" + path);
            ImageView big = new ImageView(img);
            big.setPreserveRatio(true);
            big.setFitWidth(600);
            Stage stage = new Stage();
            stage.setScene(new Scene(new StackPane(big)));
            stage.setTitle("Xem ảnh xe");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();
        });
        return cell;
    });

    priceChoiceBox.setItems(FXCollections.observableArrayList(
            "Dưới 100k", "100k - 150k", "Trên 150k"
    ));

    try (Connection connect = ConectDatabase.connectDB()) {
        PreparedStatement stm = connect.prepareStatement("SELECT DISTINCT vehicle_type FROM vehicles");
        ResultSet rs = stm.executeQuery();
        List<String> types = new ArrayList<>();
        while (rs.next()) {
            types.add(rs.getString("vehicle_type"));
        }
        typeChoiceBox.setItems(FXCollections.observableArrayList(types));
    } catch (Exception e) {
        e.printStackTrace();
    }

    }

    //tao anh thu nho trong tableview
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

//Xu ly giao dien them xe

    @FXML
    public void chooseImageVehicle(ActionEvent event){
        FileChooser fc = new FileChooser();
        fc.setTitle("Chọn ảnh xe");

        fc.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("ảnh", "*.jpg", "*.png", "*.gif", "*.jpeg", "*.bmp"));
        Stage stage1 = (Stage) ((Node) event.getSource()).getScene().getWindow();
        File selectedFile = fc.showOpenDialog(stage1);
        if (selectedFile != null) {
            imageField.setText(selectedFile.getAbsolutePath());
        }
    }

    @FXML
    public void addVehicle(ActionEvent event) {
        String id = idField.getText();
        String type = typeField.getText();
        String name = nameField.getText();
        String license = licenseField.getText();
        String feature = featureField.getText();
        String status = (String)statusChoice.getValue();
        String price = priceField.getText();
        String image = imageField.getText();


        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("INSERT INTO vehicles (\n" +
                    "vehicle_id, vehicle_type, name, license_plate, special_feature,\n" +
                    "status, rental_price, image_path\n" +
                    ") VALUES (?, ?, ?, ?, ?, ?, ?, ?);");
            stm.setString(1, id);
            stm.setString(2, type);
            stm.setString(3, name);
            stm.setString(4, license);
            stm.setString(5, feature);
            stm.setString(6, status);
            stm.setString(7, price);
            stm.setString(8, image);
            stm.executeUpdate();

            loadData();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void loadData() {
        vehicleList.clear();
        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            Statement stm = connect.createStatement();
            ResultSet result = stm.executeQuery("SELECT * FROM vehicles");
            while (result.next()) {
                vehicleList.add(new vehicles(result.getString("vehicle_id"), result.getString("vehicle_type"),
                        result.getString("name"), result.getString("license_plate"), result.getString("special_feature"),
                        result.getString("status"), result.getString("rental_price"),  result.getString("image_path"))
                );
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
                typeField.clear();
                nameField.clear();
                licenseField.clear();
                featureField.clear();
                statusChoice.getSelectionModel().clearSelection();
                priceField.clear();
                imageField.clear();
            }
        });
    }

    @FXML
    public void add(ActionEvent event){
        table.getSelectionModel().clearSelection();
        idField.clear();
        typeField.clear();
        nameField.clear();
        licenseField.clear();
        featureField.clear();
        statusChoice.getSelectionModel().clearSelection();
        statusChoice.setValue(null);
        priceField.clear();
        imageField.clear();
        idField.requestFocus();
    }

    @FXML
    public void update(ActionEvent event){
        String id = idField.getText();
        String type = typeField.getText();
        String name = nameField.getText();
        String license = licenseField.getText();
        String feature = featureField.getText();
        String status = (String)statusChoice.getValue();
        String price = priceField.getText();
        String image = imageField.getText();

        if (id.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Chọn thông tin xe muốn sửa");
            alert.setHeaderText(null);
            alert.showAndWait();
            return;
        }

        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("UPDATE vehicles SET  vehicle_type=?, name=?, license_plate=?, special_feature=?, status=?, rental_price=?, image_path=? WHERE vehicle_id=?");
            stm.setString(1, type);
            stm.setString(2, name);
            stm.setString(3, license);
            stm.setString(4, feature);
            stm.setString(5, status);
            stm.setString(6, price);
            stm.setString(7, image);
            stm.setString(8, id);

            if(stm.executeUpdate()>0){
                Alert alert1 = new Alert(Alert.AlertType.INFORMATION, "Đã sửa thành công!");
                alert1.setHeaderText(null);
                alert1.showAndWait();
                loadData();
            }
            else{
                Alert alert2 = new Alert(Alert.AlertType.ERROR, "Không tìm thấy thông tin cần sửa");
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
            PreparedStatement stm = connect.prepareStatement("DELETE FROM vehicles WHERE staff_id=?");
            stm.setString(1, id);

            if(stm.executeUpdate()>0){
                Alert alert1 = new Alert(Alert.AlertType.INFORMATION, "Đã xóa thành công!");
                alert1.setHeaderText(null);
                alert1.showAndWait();
                loadData();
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

//Xu ly giao dien loc xe


    @FXML
    public void filterByPrice(ActionEvent event) {
        String selected = priceChoiceBox.getValue();
        if (selected == null) return;

        double min = 0, max = Double.MAX_VALUE;
        if (selected.equals("Dưới 100k")) {
            max = 99999;
        } else if (selected.equals("100k - 150k")) {
            min = 100000;
            max = 150000;
        } else if (selected.equals("Trên 150k")) {
            min = 150001;
        }

        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("SELECT * FROM vehicles WHERE rental_price BETWEEN ? AND ?");
            stm.setDouble(1, min);
            stm.setDouble(2, max);
            ResultSet result = stm.executeQuery();

            listPrice.clear();//clear de ko bi chong du lieu cu

            while (result.next()) {
                listPrice.add(new vehicles(
                        result.getString("vehicle_id"),
                        result.getString("vehicle_type"),
                        result.getString("name"),
                        result.getString("license_plate"),
                        result.getString("special_feature"),
                        result.getString("status"),
                        String.valueOf(result.getDouble("rental_price")),
                        result.getString("image_path")
                ));
            }

            table1.setItems(listPrice);
            priceCountLabel.setText(String.valueOf(listPrice.size()));

            //reset gia tri loc theo loai
            typeChoiceBox.setValue(null);
            typeCountLabel.setText("0");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void filterByType(ActionEvent event) {
        String selectedType = typeChoiceBox.getValue();
        if (selectedType == null || selectedType.isBlank()) return;

        try (Connection connect = ConectDatabase.connectDB()) {
            assert connect != null;
            PreparedStatement stm = connect.prepareStatement("SELECT * FROM vehicles WHERE vehicle_type = ?");
            stm.setString(1, selectedType);
            ResultSet result = stm.executeQuery();

            listType.clear();  // clear dữ liệu cũ

            while (result.next()) {
                listType.add(new vehicles(
                        result.getString("vehicle_id"),
                        result.getString("vehicle_type"),
                        result.getString("name"),
                        result.getString("license_plate"),
                        result.getString("special_feature"),
                        result.getString("status"),
                        String.valueOf(result.getDouble("rental_price")),
                        result.getString("image_path")
                ));
            }

            table1.setItems(listType);
            typeCountLabel.setText(String.valueOf(listType.size()));

            //reset gia tri loc theo gia
            priceChoiceBox.setValue(null);
            priceCountLabel.setText("0");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
