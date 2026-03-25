module com.example.motorbikerentalapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires de.jensd.fx.glyphs.fontawesome;
    requires java.desktop;
    //requires amqp.client;
    requires org.json;
    requires jakarta.mail;
    requires com.rabbitmq.client;


    opens com.example.motorbikerentalapp to javafx.fxml;
    exports com.example.motorbikerentalapp;
}