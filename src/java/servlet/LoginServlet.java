package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String correo = request.getParameter("correo");
        String clave = request.getParameter("clave");

        Conexion co = new Conexion();
        
        try {
            Connection con = co.getConexion();
            String sql = "SELECT * FROM usuarios WHERE correo = ? AND clave = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, correo);
            ps.setString(2, clave);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // 1. ÉXITO: Creamos sesión y guardamos el nombre del usuario
                HttpSession session = request.getSession();
                session.setAttribute("nombreCliente", rs.getString("usuario"));
                
                // 2. Cerramos conexión antes de redirigir
                if(con != null) con.close(); 
                
                // 3. Mandamos a la agenda
                response.sendRedirect("index.jsp");
                return; 
            } else {
                // ERROR: Datos no coinciden
                if(con != null) con.close(); 
                response.setContentType("text/html;charset=UTF-8");
                PrintWriter out = response.getWriter();
                out.println("<script>alert('Correo o clave incorrectos'); window.history.back();</script>");
            }
            
        } catch (Exception e) {
            // Si hay error de base de datos, lo veremos aquí
            response.setContentType("text/html");
            response.getWriter().println("Error tecnico: " + e.getMessage());
            e.printStackTrace();
        }
    }
}