package servlet;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    // Datos de tu XAMPP
    private String url = "jdbc:mysql://localhost:3306/barberia_db";
    private String user = "root";
    private String pass = ""; 

    public Connection getConexion() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
            System.out.println("¡Conexión Exitosa con la Barbería!");
        } catch (Exception e) {
            System.err.println("Error de conexión: " + e);
        }
        return con;
    }
}