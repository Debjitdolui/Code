package com.pharmacy.aggregator.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // TODO: Update these values with your database details
    private static final String URL = "jdbc:postgresql://YOUR_HOST:5432/healthdb?currentSchema=dev";
    private static final String USER = "YOUR_USERNAME";
    private static final String PASSWORD = "YOUR_PASSWORD";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
