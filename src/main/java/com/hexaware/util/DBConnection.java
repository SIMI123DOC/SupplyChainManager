
package com.hexaware.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws SQLException {

        String url = PropertyReader.getProperty("db.url");
        String username = PropertyReader.getProperty("db.username");
        String password = PropertyReader.getProperty("db.password");

        return DriverManager.getConnection(url, username, password);
    }
}
