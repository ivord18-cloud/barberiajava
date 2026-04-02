<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Barbería - Acceso</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; background-color: #0a0a0a; color: white; text-align: center; padding-top: 80px; }
        .card { background: #1a1a1a; border: 1px solid #d4af37; display: inline-block; padding: 40px; border-radius: 15px; width: 320px; box-shadow: 0 0 20px rgba(212,175,55,0.1); }
        h1 { color: #d4af37; text-transform: uppercase; letter-spacing: 2px; }
        input { display: block; margin: 15px auto; padding: 12px; width: 100%; background: #222; border: 1px solid #444; color: white; border-radius: 5px; box-sizing: border-box; }
        button { background: #d4af37; color: black; padding: 12px; width: 100%; font-weight: bold; cursor: pointer; border: none; text-transform: uppercase; transition: 0.3s; }
        button:hover { background: #b8962e; }
        .sr-only { position: absolute; width: 1px; height: 1px; padding: 0; margin: -1px; overflow: hidden; clip: rect(0, 0, 0, 0); border: 0; }
        .switch-link { color: #d4af37; text-decoration: none; display: block; margin-top: 20px; font-size: 0.9em; cursor: pointer; }
    </style>
</head>
<body>
    <div class="card">
        <h1 id="titulo-form">Crear Cuenta</h1>
        
        <form id="form-acceso" action="RegistroServlet" method="POST">
            <div id="contenedor-usuario">
                <label for="campo-usuario" class="sr-only">Nombre de usuario</label>
                <input type="text" id="campo-usuario" name="usuario" placeholder="Nombre de usuario">
            </div>

            <label for="campo-correo" class="sr-only">Correo electrónico</label>
            <input type="email" id="campo-correo" name="correo" placeholder="Correo electrónico" required>

            <label for="campo-clave" class="sr-only">Contraseña</label>
            <input type="password" id="campo-clave" name="clave" placeholder="Contraseña" minlength="5" required>

            <button type="submit" id="btn-accion">REGISTRARME</button>
        </form>
        
        <span class="switch-link" id="btn-cambiar" onclick="toggleForm()">
            ¿Ya tienes cuenta? Inicia sesión
        </span>
    </div>

    <script>
        function toggleForm() {
            const titulo = document.getElementById('titulo-form');
            const form = document.getElementById('form-acceso');
            const btn = document.getElementById('btn-accion');
            const link = document.getElementById('btn-cambiar');
            const usuarioDiv = document.getElementById('contenedor-usuario');
            const inputUsuario = document.getElementById('campo-usuario');

            // Comparamos con el texto exacto del botón
            if (btn.innerText === 'REGISTRARME') {
                form.action = 'LoginServlet';
                titulo.innerText = 'Iniciar Sesión';
                btn.innerText = 'ENTRAR';
                link.innerText = '¿No tienes cuenta? Regístrate';
                usuarioDiv.style.display = 'none';
                inputUsuario.required = false;
            } else {
                form.action = 'RegistroServlet';
                titulo.innerText = 'Crear Cuenta';
                btn.innerText = 'REGISTRARME';
                link.innerText = '¿Ya tienes cuenta? Inicia sesión';
                usuarioDiv.style.display = 'block';
                inputUsuario.required = true;
            }
        }
    </script>
</body>
</html>