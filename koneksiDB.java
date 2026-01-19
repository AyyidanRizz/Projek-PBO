package Encapsulation;

import java.sql.Connection;
import java.sql.DriverManager;

public class koneksiDB {
    public static Connection getConnection() {
        try {
            String url = "jdbc:postgresql://localhost:5432/db_baju";
            String user = "postgres";
            String pass = "b3|@LarG@k!";

            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
