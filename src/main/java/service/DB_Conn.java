package main.java.service;

import javafx.scene.Parent;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB_Conn {
    private static Connection connection;
    public static Connection db_connection() throws SQLException, ClassNotFoundException {
        if (connection == null || connection.isClosed()) {
            String url = "jdbc:postgresql://localhost:5432/postgres";
            String user = "attendance_admin";
            String pass = "12131945#Et";
            Class.forName("org.postgresql.Driver");
            connection = DriverManager.getConnection(url, user, pass);
            System.out.println(connection);
        }
        return connection;
    }
}
