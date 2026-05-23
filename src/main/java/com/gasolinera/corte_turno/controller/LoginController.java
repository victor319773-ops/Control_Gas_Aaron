package com.gasolinera.corte_turno.controller;

import com.gasolinera.corte_turno.model.Usuario;
import com.gasolinera.corte_turno.model.Corte; 
import com.gasolinera.corte_turno.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private UsuarioService usuarioService;

    // Redirige la raíz al formulario de login automáticamente
    @GetMapping("/")
    public String raiz() {
        return "redirect:/login";
    }

    // Carga la vista limpia de login.html
    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    // Procesa el envío del formulario usando POST seguro
    @PostMapping("/login")
    public String procesarLogin(
            @RequestParam("usuario") String username,     
            @RequestParam("contrasenia") String password, 
            HttpSession session,
            Model model) {

        Usuario usuarioLogueado = usuarioService.autenticar(username, password);

        if (usuarioLogueado != null) {
            // Guardamos el objeto de sesión para validar accesos futuros
            session.setAttribute("usuarioSesion", usuarioLogueado);
            return "redirect:/index"; 
        } else {
            // Regresa al login inyectando el mensaje de error para el cuadro rojo
            model.addAttribute("error", "Usuario o contraseña incorrectos.");
            return "login"; 
        }
    }

    // Destruye la sesión activa del despachador/administrador
    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session) {
        session.invalidate(); 
        return "redirect:/login";
    }

    // Mapeo del Index 
    @GetMapping("/index")
    public String mostrarIndex(HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioSesion");
        
        // Bloqueo de seguridad: Si intentan saltarse el login, se les rebota
        if (usuario == null) {
            return "redirect:/login";
        }
        
        // 1. Enviamos el nombre del empleado que inició sesión
        model.addAttribute("empleadoLogueado", usuario.getNombre());
        
        // 2. ENVIAR OBJETO CORTE VACÍO: Esto evita que el motor Thymeleaf explote
        model.addAttribute("corte", new Corte());
        
        return "index"; 
    }

   
    // 1. Abre la pantalla de registrar.html
    @GetMapping("/registrar")
    public String mostrarRegistro() {
        return "registrar";
    }

    // 2. Procesa el formulario de registro y lo mete a MySQL
    @PostMapping("/registrar")
    public String procesarRegistro(
            @RequestParam("nombre") String nombre,
            @RequestParam("usuario") String username,
            @RequestParam("contrasenia") String password,
            Model model) {
        try {
            // Construimos el nuevo objeto mapeándolo idéntico a tu Usuario.java
            Usuario nuevoUsuario = new Usuario();
            nuevoUsuario.setNombre(nombre);
            nuevoUsuario.setUsername(username); // Sincronizado con private String username
            nuevoUsuario.setPassword(password); // Sincronizado con private String password
            nuevoUsuario.setRol("DESPACHADOR"); // Rol automático por defecto

            // Guarda el registro usando el servicio
            usuarioService.guardarUsuario(nuevoUsuario);

            model.addAttribute("exito", "¡Usuario registrado con éxito! Ya puedes volver al login.");
            return "registrar";

        } catch (Exception e) {
            model.addAttribute("error", "El nombre de usuario ya existe o está duplicado.");
            return "registrar";
        }
    }
}