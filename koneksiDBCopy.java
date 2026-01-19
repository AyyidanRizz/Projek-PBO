package Encapsulation;

import java.sql.Connection;
import java.sql.DriverManager;

//harusnya sih ada pw ama user, cuman karena ini copy jadi gak ada
public class koneksiDBCopy {
    public static Connection getConnection() {
        try {
            String url = "jdbc:postgresql://localhost:5432/db_baju";
            String user = "";
            String pass = "";

            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
