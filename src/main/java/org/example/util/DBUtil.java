package org.example.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBUtil {

    public static Connection getConnection() throws SQLException {
        Properties p = new Properties();
        try (FileInputStream f = new FileInputStream("db.properties")) {
            p.load(f);
        } catch (IOException e) {
            throw new SQLException("db.properties introuvable", e);
        }

        String url = p.getProperty("db.url");
        String user = p.getProperty("db.user");
        String password = p.getProperty("db.password", "");
        String driver = p.getProperty("db.driver");

        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver invalide : " + driver, e);
        }
        return DriverManager.getConnection(url, user, password);
    }
}
