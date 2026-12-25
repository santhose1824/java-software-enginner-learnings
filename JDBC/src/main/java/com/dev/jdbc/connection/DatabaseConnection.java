package com.dev.jdbc.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String  URL = "jdbc:mysql://localhost:3306/student_managment";
    private static final String USER = "root";
    private static final String  PASSWORD = "Password123";

    public static Connection getConnection(){
        try{
            Connection connection = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );
            System.out.println("Connected to database successfully");
            return connection;
        } catch (SQLException e) {
            System.out.println("Connection Failed! Check output console");
            System.out.println( e.getMessage());
            return null;
        }
    }
}
