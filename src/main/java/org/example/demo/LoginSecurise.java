package org.example.demo;

import org.example.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginSecurise {

    public static boolean login(String login, String pwd) throws SQLException {
        String sql = "SELECT * FROM users WHERE login=? AND pwd=?";
        System.out.println("SQL envoyé : " + sql);
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, login);
            ps.setString(2, pwd);
            try (ResultSet r = ps.executeQuery()) {
                return r.next();
            }
        }
    }
}
