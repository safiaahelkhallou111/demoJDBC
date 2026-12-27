package org.example;

import org.example.util.DBUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class TestData {

    public static void reset() throws SQLException, IOException {
        StringBuilder sb = new StringBuilder();
        for (String ligne : Files.readAllLines(Path.of("sql", "schema.sql"))) {
            if (!ligne.trim().startsWith("--")) {
                sb.append(ligne).append('\n');
            }
        }
        try (Connection c = DBUtil.getConnection();
             Statement st = c.createStatement()) {
            for (String requete : sb.toString().split(";")) {
                if (!requete.isBlank()) {
                    st.execute(requete);
                }
            }
        }
    }
}
