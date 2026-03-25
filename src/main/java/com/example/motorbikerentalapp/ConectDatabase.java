package com.example.motorbikerentalapp;
import java.sql.*;
public class ConectDatabase {
    public static Connection connectDB(){
        String url = "jdbc:mysql://localhost:3306/motorbikerental";
        String user = "root";
        String password = "";
        try{
            return DriverManager.getConnection(url, user, password);
        }catch(SQLException ex){
            System.out.println("Ket noi database that bai! "+ ex.getMessage());
            ex.printStackTrace();
            return null;
        }
    }
}
