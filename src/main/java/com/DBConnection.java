package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static final String URL = "jdbc:postgresql://localhost:5432/PushonTest";
    public static final String USER = "postgres";
    public static final String PASSWORD = "root";

    private static Connection connection;

    //Private constructor to prevent instantiation
    private DBConnection(){}

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()){
            try {
                Class.forName("org.postgresql.Driver");
                connection = DriverManager.getConnection(URL,USER,PASSWORD);
                System.out.println("Connected to the database"); 
            } catch (ClassNotFoundException e) {
                System.out.println("Postgressql JDBC Driver not found");
                e.printStackTrace();
            }
        }

        return connection;

    }
  
}