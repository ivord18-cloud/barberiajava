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
import javax.servlet.http.HttpSession;

@WebServlet(name = "RegistroServlet", urlPatterns = {"/RegistroServlet"})
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // CAPTURA DE DATOS
        String usuario = request.getParameter("usuario");
        String correo = request.getParameter("correo");
        String clave = request.getParameter("clave");

        // VALIDACIÓN DE SEGURIDAD (Mínimo 5 caracteres)
        if (clave == null || clave.length() < 5) {
            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<script>");
                out.println("alert('La clave debe tener al menos 5 caracteres');");
                out.println("window.history.back();");
                out.println("</script>");
            }
            return; // Detiene la ejecución si falla la validación
        }

        //  PERSISTENCIA EN MYSQL
        Conexion co = new Conexion();
        Connection con = co.getConexion();

        if (con != null) {
            try {
                String sql = "INSERT INTO usuarios (usuario, correo, clave) VALUES (?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, usuario);
                ps.setString(2, correo);
                ps.setString(3, clave);
                
                ps.executeUpdate();
                con.close();
                System.out.println("Usuario " + usuario + " guardado exitosamente.");
            } catch (Exception e) {
                System.out.println("Error en la base de datos: " + e.getMessage());
            }
        }

        // 4. MANEJO DE SESIÓN
        HttpSession misecion = request.getSession();
        misecion.setAttribute("nombreCliente", usuario);

        // 5. RESPUESTA HTML 
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Registro Exitoso</title>");
            out.println("<style>");
            out.println("  body { font-family: 'Segoe UI', sans-serif; background-color: #0a0a0a; color: #eeeeee; text-align: center; padding-top: 100px; }");
            out.println("  .card { background: #1a1a1a; border: 1px solid #d4af37; display: inline-block; padding: 50px; border-radius: 15px; }");
            out.println("  h1 { color: #d4af37; text-transform: uppercase; }");
            out.println("  b { color: #d4af37; }");
            out.println("  .btn { display: inline-block; margin-top: 25px; padding: 12px 20px; border: 1px solid #d4af37; color: #d4af37; text-decoration: none; font-weight: bold; text-transform: uppercase; }");
            out.println("  .btn:hover { background: #d4af37; color: black; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("  <div class='card'>");
            out.println("    <h1>¡Registro Completado!</h1>");
            out.println("    <p>Bienvenido a la élite, <b>" + usuario + "</b></p>"); 
            out.println("    <p>Hemos vinculado tu cuenta a: <b>" + correo + "</b></p>");
            out.println("    <div style='margin-top: 30px;'>");
            out.println("        <a href='index.jsp' class='btn' style='margin-right: 10px;'>Ir a Agendar Cita</a>");
            out.println("        <a href='registro.jsp' class='btn' style='background: transparent;'>Registrar otro usuario</a>");
            out.println("    </div>");
            out.println("  </div>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}