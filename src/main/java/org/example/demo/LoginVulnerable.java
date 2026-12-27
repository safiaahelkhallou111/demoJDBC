package org.example.demo;

import org.example.util.DBUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class LoginVulnerable {

    public static boolean login(String login, String pwd) throws SQLException {
        String sql = "SELECT * FROM users WHERE login='" + login + "' AND pwd='" + pwd + "'";
        System.out.println("SQL envoyé : " + sql);
        try (Connection c = DBUtil.getConnection();
             Statement st = c.createStatement();
             ResultSet r = st.executeQuery(sql)) {
            return r.next();
        }
    }
}
