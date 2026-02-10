package database.pck.myapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Database {

    private Connection conn;

    public Database() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/empresa?useSSL=false&serverTimezone=UTC",
                "root",
                "Admin$1234"
            );

            System.out.println(" Conexión exitosa a la base de datos empresa");

        } catch (Exception e) {
            System.out.println(" ERROR al conectar con MySQL");
            e.printStackTrace(); 
        }
    }

    public ResultSet getQuery(String sql) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery(sql);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}