package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {

        String url = "jdbc:mysql://localhost:3306/fixbuddy";
        String username = "root";
        String password = "$as2812007";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            return con;

        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            System.out.println(e.getMessage());
            return null;
        }
    }
}