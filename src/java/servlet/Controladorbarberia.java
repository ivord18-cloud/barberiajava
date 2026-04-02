package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "Controladorbarberia", urlPatterns = {"/BarberiaServlet"})
public class Controladorbarberia extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Captura de datos del formulario
        String nombre = request.getParameter("cliente");
        String servicio = request.getParameter("servicio");
        String fecha = request.getParameter("fecha");

        // 2. BLOQUE DE PERSISTENCIA (Guardar en MySQL)
        Conexion co = new Conexion();
        Connection con = co.getConexion();

        if (con != null) {
            try {
                // Preparamos la sentencia SQL (Asegúrate que coincida con tu tabla de phpMyAdmin)
                String sql = "INSERT INTO citas (Cliente, Servicio, Fecha) VALUES (?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, nombre);
                ps.setString(2, servicio);
                ps.setString(3, fecha);
                
                ps.executeUpdate(); // Ejecuta la inserción
                con.close(); // Cerramos conexión
                System.out.println("Cita guardada en la base de datos con éxito.");
            } catch (Exception e) {
                System.out.println("Error al insertar en la BD: " + e.getMessage());
            }
        }

        // 3. Respuesta visual al usuario
        response.setContentType("text/html;charset=UTF-8");
        
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Confirmación Barbería</title>");
            out.println("<style>");
            out.println("  body { font-family: 'Playfair Display', serif; background-color: #0a0a0a; color: #eeeeee; text-align: center; padding-top: 80px; }");
            out.println("  .card { background: #1a1a1a; border: 1px solid #d4af37; display: inline-block; padding: 40px; box-shadow: 0 0 20px rgba(212,175,55,0.2); }");
            out.println("  h1 { color: #d4af37; text-transform: uppercase; letter-spacing: 5px; margin-bottom: 30px; font-size: 2.5em; }");
            out.println("  p { font-size: 1.3em; margin: 10px 0; font-family: 'Arial', sans-serif; }");
            out.println("  b { color: #d4af37; }");
            out.println("  .btn { display: inline-block; margin-top: 30px; padding: 12px 25px; border: 1px solid #d4af37; color: #d4af37; text-decoration: none; text-transform: uppercase; font-weight: bold; transition: 0.3s; }");
            out.println("  .btn:hover { background: #d4af37; color: black; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("  <div class='card'>");
            out.println("    <h1>¡Cita Registrada!</h1>");
            out.println("    <p>Caballero: <b>" + nombre + "</b></p>");
            out.println("    <p>Servicio: <b>" + servicio + "</b></p>");
            out.println("    <p>Fecha: <b>" + fecha + "</b></p>");
            out.println("    <a href='registro.jsp' class='btn'>Volver al Inicio</a>");
            out.println("  </div>"); 
            out.println("</body>");
            out.println("</html>");
        }
    }
}