package com.gasolinera.corte_turno.controller;

import com.gasolinera.corte_turno.model.Corte;
import com.gasolinera.corte_turno.model.Usuario; 
import com.gasolinera.corte_turno.service.CorteService;
import jakarta.servlet.http.HttpSession; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CorteController {

    @Autowired
    private CorteService corteService;

    
    @GetMapping("/calculador")
    public String mostrarCalculador(Model model) {
        model.addAttribute("corte", new Corte()); 
        
        model.addAttribute("empleadoLogueado", "Aaron Rubio"); 
        
        return "index"; // Busca automáticamente src/main/resources/templates/index.html
    }

   
    @PostMapping("/calcular")
    public String guardarDesdeWeb(
            @ModelAttribute("corte") Corte corte, 
            HttpSession session, // ◄ QUIRÚRGICO: Capturamos la sesión activa del servidor
            Model model) {
        try {
            // 1. EXTRAER EL USUARIO AUTENTICADO DE LA SESIÓN
            Usuario usuarioActivo = (Usuario) session.getAttribute("usuarioSesion");
            
            // 2. ASIGNAR EL NOMBRE REAL AL CORTE ANTES DE GUARDAR
            if (usuarioActivo != null) {
                corte.setEmpleado(usuarioActivo.getNombre()); // 
            } else {
                corte.setEmpleado("Aaron Rubio"); // Respaldo por seguridad en caso de pruebas locales
            }

            // El Service calcula: (Fin - Inicio) * Precio - Deducciones
            Corte resultado = corteService.calcularYGuardarCorte(corte);
            
            // Mandamos el objeto calculado a la vista 
            model.addAttribute("corte", resultado);
            model.addAttribute("mensaje", "¡Corte de turno procesado correctamente!");
            
            return "resultado"; // Buscará resultado.html en templates
            
        } catch (Exception e) {
            // Si algo falla, recargamos el formulario mostrando el error
            model.addAttribute("error", "Hubo un error al calcular: " + e.getMessage());
            model.addAttribute("empleadoLogueado", corte.getEmpleado());
            return "index";
        }
    }

    
    @GetMapping("/historial")
    public String mostrarHistorial(Model model) {
        List<Corte> listaCortes = corteService.obtenerTodos();
        model.addAttribute("cortes", listaCortes);
        
        return "historial"; // Buscará historial.html en templates
    }
}