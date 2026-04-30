package com.example.demo.controladores;

import com.example.demo.entidades.usuario_entidad;
import com.example.demo.servicios.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    @GetMapping("/login")
    public String mostrarLogin(@RequestParam(required = false) String error,
                              @RequestParam(required = false) String logout,
                              Model model,
                              org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {
        // Verificar si hay mensajes flash
        if (model.containsAttribute("error")) {
            // Ya está en el modelo desde flash
        } else if (error != null) {
            model.addAttribute("error", "Usuario o contraseña incorrectos");
        }
        
        if (model.containsAttribute("mensaje")) {
            // Ya está en el modelo desde flash
        } else if (logout != null) {
            model.addAttribute("mensaje", "Sesión cerrada correctamente");
        }
        return "login";
    }

    @PostMapping("/login")
    public String procesarLogin(@RequestParam String username,
                                @RequestParam String password,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        Optional<usuario_entidad> usuarioOpt = authService.validarCredenciales(username, password);
        
        if (usuarioOpt.isPresent()) {
            usuario_entidad usuario = usuarioOpt.get();
            session.setAttribute("usuario", usuario);
            session.setAttribute("username", usuario.getUsername());
            session.setAttribute("rol", usuario.getRol().name());
            
            // Redirigir según el rol
            switch (usuario.getRol()) {
                case ADMIN:
                    return "redirect:/dashboard";
                case MONITOR:
                    return "redirect:/monitores";
                case ESTUDIANTE:
                    return "redirect:/estudiante/dashboard";
                default:
                    return "redirect:/dashboard";
            }
        } else {
            redirectAttributes.addFlashAttribute("error", "Usuario o contraseña incorrectos");
            return "redirect:/login?error=true";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?logout=true";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/login";
        }
        usuario_entidad usuario = (usuario_entidad) session.getAttribute("usuario");
        model.addAttribute("usuario", usuario);
        return "dashboard";
    }
}

