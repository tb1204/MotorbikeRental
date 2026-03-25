package com.example.motorbikerentalapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CheckLoginAdminController {

    @FXML
    private TextField username;
    @FXML
    private TextField password;
    @FXML
    private Button loginBtn;

    @FXML
    private double x=0;
    private double y=0;

    @FXML
    public void handleExit(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Bạn có chắc chắn muốn thoát?", ButtonType.YES, ButtonType.NO);
        alert.setTitle("Xác nhận thoát");
        alert.setHeaderText(null);

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
                FXMLLoader loader = new FXMLLoader(getClass().getResource("ManagementSystem.fxml"));
                Parent root = null;
                try {
                    root = loader.load();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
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
        });
    }

    @FXML   //kiem tra dang nhap dung tai khoan
    private void checkLoginAdmin(ActionEvent event){
        String name = username.getText();
        String pass = password.getText();

        try(Connection connect = ConectDatabase.connectDB()){
            assert connect != null;
            PreparedStatement stmt = connect.prepareStatement("SELECT * FROM login_accounts WHERE username = ? AND password = ?");
            stmt.setString(1, name);
            stmt.setString(2, pass);

            ResultSet result = stmt.executeQuery();

            Alert alert;
            if(name.isEmpty() || pass.isEmpty() ){
                alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Vui lòng nhập đầy đủ!");
                alert.setHeaderText(null);
                alert.showAndWait();
            }else{
                if(result.next()){
                    if(result.getString("role").trim().equalsIgnoreCase("ADMIN")){
                        alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setContentText("Đăng nhập thành công!");
                        alert.setHeaderText(null);
                        alert.showAndWait();
                        //An login form
                        loginBtn.getScene().getWindow().hide();
                        //Duong dan toi scene chinh
                        Parent root = FXMLLoader.load(getClass().getResource("ManagementSystemStaff.fxml"));
                        Stage stage = new Stage();
                        Scene scene = new Scene(root);

                        scene.setFill(Color.TRANSPARENT);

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

                        stage.initStyle(StageStyle.TRANSPARENT);

                        stage.setScene(scene);
                        stage.show();
                    }
                    else{
                        alert = new Alert(Alert.AlertType.ERROR);
                        alert.setContentText("Không phải tài khoản admin!");
                        alert.setHeaderText(null);
                        alert.showAndWait();
                    }
                }else{
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Tài khoản hoặc mật khẩu không đúng!");
                    alert.setHeaderText(null);
                    alert.showAndWait();
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
