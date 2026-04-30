package com.example.demo.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entidades.usuario_entidad;
import com.example.demo.repositorios.usuario_repositorio;
import com.example.demo.servicios.AuthService;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;

@Controller
public class usuario_controller {

    @Autowired
    private usuario_repositorio repositorio;

    @Autowired
    private AuthService authService;

    // Ruta raíz -> redirige al login o dashboard
    @GetMapping("/")
    public String redirigir(HttpSession session) {
        if (session.getAttribute("usuario") != null) {
            return "redirect:/dashboard";
        }
        return "redirect:/login";
    }

    private boolean validarSesion(HttpSession session) {
        return session.getAttribute("usuario") != null;
    }

    // Listar usuarios (usa index.html)
    @GetMapping("/usuario")
    public String listarUsuarios(Model model, HttpSession session) {
        if (!validarSesion(session)) {
            return "redirect:/login";
        }
        model.addAttribute("usuario", session.getAttribute("usuario"));
        model.addAttribute("listaUsuarios", repositorio.findAll());
        return "admin/adminusuario/index";
    }

    // Mostrar formulario para agregar nuevo usuario
    @GetMapping("/addStudent")
    public String mostrarFormularioAgregar(Model model, HttpSession session) {
        if (!validarSesion(session)) {
            return "redirect:/login";
        }
        model.addAttribute("usuario", session.getAttribute("usuario"));
        model.addAttribute("nuevoUsuario", new usuario_entidad());
        return "admin/adminusuario/add";
    }

    // Insertar nuevo usuario
    @PostMapping("/insertStudent")
    public String insertarUsuario(@ModelAttribute("nuevoUsuario") usuario_entidad nuevoUsuario, 
                                   RedirectAttributes redirectAttributes,
                                   HttpSession session) {
        if (!validarSesion(session)) {
            return "redirect:/login";
        }
        try {
            // Validar que el username no exista
            if (repositorio.findByUsername(nuevoUsuario.getUsername()).isPresent()) {
                redirectAttributes.addFlashAttribute("error", "El nombre de usuario ya existe.");
                return "redirect:/addStudent";
            }
            authService.encriptarPassword(nuevoUsuario);
            repositorio.save(nuevoUsuario);
            redirectAttributes.addFlashAttribute("mensaje", "Usuario registrado con éxito.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al registrar usuario: " + e.getMessage());
        }
        return "redirect:/usuario";
    }

    // Mostrar formulario de edición
    @GetMapping("/edit/{id}")
    public String mostrarFormularioEditar(@PathVariable int id, Model model, HttpSession session) {
        if (!validarSesion(session)) {
            return "redirect:/login";
        }
        usuario_entidad usuario = repositorio.findById(id).orElse(null);
        if (usuario == null) {
            return "redirect:/usuario";
        }
        model.addAttribute("usuarioSesion", session.getAttribute("usuario"));
        model.addAttribute("usuario", usuario);
        return "admin/adminusuario/edit";
    }

    // Actualizar usuario
    @PostMapping("/update")
    public String actualizarUsuario(@ModelAttribute usuario_entidad usuario, 
                                    RedirectAttributes redirectAttributes,
                                    HttpSession session) {
        if (!validarSesion(session)) {
            return "redirect:/login";
        }
        try {
            // Si la contraseña no está encriptada, encriptarla
            authService.encriptarPassword(usuario);
            repositorio.save(usuario);
            redirectAttributes.addFlashAttribute("mensaje", "Usuario actualizado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar usuario: " + e.getMessage());
        }
        return "redirect:/usuario";
    }

    // Eliminar usuario
    @GetMapping("/delete/{id}")
    public String eliminarUsuario(@PathVariable int id, 
                                   RedirectAttributes redirectAttributes,
                                   HttpSession session) {
        if (!validarSesion(session)) {
            return "redirect:/login";
        }
        try {
            repositorio.deleteById(id);
            redirectAttributes.addFlashAttribute("mensaje", "Usuario eliminado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar usuario: " + e.getMessage());
        }
        return "redirect:/usuario";
    }
    
    
}
