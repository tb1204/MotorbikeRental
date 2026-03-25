package com.example.motorbikerentalapp;

import de.jensd.fx.glyphs.fontawesome.FontAwesomeIconView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.concurrent.atomic.AtomicReference;

public class MotorbikeRentalAppController {

    @FXML
    private TextField username;
    @FXML
    private TextField password;
    @FXML
    private Button loginBtn;

    @FXML private PasswordField passwordField;
    @FXML private TextField passwordTextField;
    @FXML private Button toggleVisibilityBtn;
    @FXML private FontAwesomeIconView eyeIcon;


    @FXML
    private void handleExit(ActionEvent event){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Bạn có chắc chắn muốn thoát?", ButtonType.YES, ButtonType.NO);
        alert.setTitle("Xác nhận thoát");
        alert.setHeaderText(null);

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                System.exit(0);
            }
        });
    }

    private double x =0;
    private double y =0;
    @FXML   //kiem tra dang nhap dung tai khoan
    private void checkLogin(ActionEvent event){
        String name = username.getText();
        String pass = passwordField.getText();

        try(Connection connect = ConectDatabase.connectDB()){
            assert connect != null;
            PreparedStatement stmt = connect.prepareStatement("SELECT * FROM login_accounts WHERE username = ? AND password = ?");
            stmt.setString(1, name);
            stmt.setString(2, pass);

            ResultSet result = stmt.executeQuery();

            Alert alert;
            if(name.isEmpty() || pass.isEmpty()){
                alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Vui lòng nhập đầy đủ!");
                alert.setHeaderText(null);
                alert.showAndWait();
            }else{
                if(result.next()){
                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setContentText("Đăng nhập thành công!");
                    alert.setHeaderText(null);
                    alert.showAndWait();
                    //An login form
                    loginBtn.getScene().getWindow().hide();
                    //Duong dan toi scene chinh
                    Parent root = FXMLLoader.load(getClass().getResource("ManagementSystem.fxml"));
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

                }else{
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Sai tài khoản hoặc mật khẩu");
                    alert.setHeaderText(null);
                    alert.showAndWait();
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    private void togglePasswordVisibility(ActionEvent event) {
        if (passwordField.isVisible()) {
            // Hiện mật khẩu
            passwordTextField.setText(passwordField.getText());
            passwordTextField.setVisible(true);
            passwordTextField.setManaged(true);
            passwordField.setVisible(false);
            passwordField.setManaged(false);
            eyeIcon.setGlyphName("EYE_SLASH");
        } else {
            // Ẩn mật khẩu
            passwordField.setText(passwordTextField.getText());
            passwordField.setVisible(true);
            passwordField.setManaged(true);
            passwordTextField.setVisible(false);
            passwordTextField.setManaged(false);
            eyeIcon.setGlyphName("EYE");
        }
    }


//

}