<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <%
        // Validación de sesión para seguridad
        if (session.getAttribute("nombreCliente") == null) {
            response.sendRedirect("registro.jsp");
        }
    %>
    <head>
        <title>Barbería - Agendar Cita</title>
        <style>
            body { font-family: 'Segoe UI', Tahoma, sans-serif; background: #121212; color: #d4af37; text-align: center; padding-top: 50px; margin: 0; }
            form { border: 2px solid #d4af37; padding: 30px; display: inline-block; border-radius: 15px; background: #1a1a1a; box-shadow: 0 0 15px rgba(212,175,55,0.2); width: 320px; }
            h1 { text-transform: uppercase; letter-spacing: 2px; }
            label { display: block; margin-top: 10px; font-weight: bold; font-size: 0.9em; }
            input, select { display: block; margin: 10px auto; padding: 12px; width: 100%; background: #222; border: 1px solid #444; color: white; border-radius: 5px; box-sizing: border-box; }
            button { background: #d4af37; color: black; border: none; padding: 12px; font-weight: bold; cursor: pointer; width: 100%; text-transform: uppercase; margin-top: 20px; transition: 0.3s; }
            button:hover { background: #b8962e; }
            
            /* Estilo para el botón de cancelar */
            .btn-cancelar {
                display: inline-block;
                margin-top: 20px;
                color: #666; 
                text-decoration: none; 
                font-size: 0.85em;
                text-transform: uppercase;
                transition: 0.3s;
            }
            .btn-cancelar:hover { color: #d4af37; text-decoration: underline; }
        </style>
    </head>
    <body>
        
        <div style="text-align: right; padding: 20px; max-width: 800px; margin: 0 auto;">
            <a href="LogoutServlet" style="color: #d4af37; text-decoration: none; border: 1px solid #d4af37; padding: 8px 15px; border-radius: 5px; font-size: 0.8em; text-transform: uppercase;">
                Cerrar Sesión
            </a>
        </div>
        
        <h1>Reserva tu cita</h1>
        
        <%
            // Captura del nombre de usuario desde la sesión
            String nombreSesion = (session.getAttribute("nombreCliente") != null) ? 
                                 (String) session.getAttribute("nombreCliente") : "";
        %>

        <form action="BarberiaServlet" method="POST">
            <label for="cliente">Cliente:</label>
            <input type="text" id="cliente" name="cliente" value="<%= nombreSesion %>" required>
            
            <label for="servicio">Servicio:</label>
            <select id="servicio" name="servicio">
                <option value="Corte">Corte Clásico</option>
                <option value="Barba">Arreglo de Barba</option>
            </select>
            
            <label for="fecha">Fecha:</label>
            <input type="date" id="fecha" name="fecha" required>
            
            <button type="submit">Agendar Cita</button>
            
            <a href="LogoutServlet" id="btn-logout-main" class="btn-cancelar" title="Salir del sistema">
                Cancelar y salir
            </a>
        </form>
    </body>
</html>