package com.example.motorbikerentalapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

public class MotorbikeRentalApp extends Application {
    private double x=0;
    private double y=0;
    @Override
    public void start(Stage stage) throws IOException {
        //FXMLLoader fxmlLoader = new FXMLLoader(MotorbikeRentalApp.class.getResource("MotorbikeRentalApp.fxml"));
        Parent root = FXMLLoader.load(getClass().getResource("MotorbikeRentalApp.fxml"));
        Scene scene = new Scene(root);
        scene.setFill(Color.TRANSPARENT);

        //lay khoang cach giua chuot va goc trai man hinh
        root.setOnMousePressed(event -> {
            x = event.getScreenX() - stage.getX();
            y = event.getScreenY() - stage.getY();
        });

        //Cap nhat vi tri man hinh
        root.setOnMouseDragged(event -> {
            stage.setX(event.getScreenX() - x);
            stage.setY(event.getScreenY() - y);
        });

        stage.initStyle(StageStyle.TRANSPARENT);
        stage.setTitle("MotorbikeRentalApp");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}