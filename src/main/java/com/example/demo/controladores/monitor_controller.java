package com.example.demo.controladores;

import com.example.demo.entidades.monitor_entidad;
import com.example.demo.entidades.cita_entidad;
import com.example.demo.servicios.monitor_servicio;
import com.example.demo.servicios.cita_servicio;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/monitores")
public class monitor_controller {

    @Autowired
    private monitor_servicio servicio;

    @Autowired
    private cita_servicio citaServicio;

    private boolean validarSesion(HttpSession session) {
        return session.getAttribute("usuario") != null;
    }

    @GetMapping
    public String listar(Model model, HttpSession session) {
        if (!validarSesion(session)) {
            return "redirect:/login";
        }
        model.addAttribute("usuario", session.getAttribute("usuario"));
        model.addAttribute("listaMonitores", servicio.obtenerMonitores());
        return "admin/admindirectorio/directorio";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable int id, Model model, HttpSession session) {
        if (!validarSesion(session)) {
            return "redirect:/login";
        }
        monitor_entidad monitor = servicio.obtenerMonitorPorId(id);
        if (monitor == null) {
            return "redirect:/monitores";
        }
        model.addAttribute("usuario", session.getAttribute("usuario"));
        model.addAttribute("monitor", monitor);
        return "admin/admindirectorio/edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute monitor_entidad monitor, 
                         RedirectAttributes redirectAttributes,
                         HttpSession session) {
        if (!validarSesion(session)) {
            return "redirect:/login";
        }
        try {
            if (monitor.getIdCarrera() == null || monitor.getIdCarrera() <= 0) {
                redirectAttributes.addFlashAttribute("error", "Debe seleccionar un ID_CARRERA válido.");
                return "redirect:/monitores/edit/" + monitor.getIdUsuario();
            }
            servicio.guardarMonitor(monitor);
            redirectAttributes.addFlashAttribute("mensaje", "Monitor actualizado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar monitor: " + e.getMessage());
        }
        return "redirect:/monitores";
    }

    @GetMapping("/find")
    public String findMonitor(@RequestParam(name = "q", required = false) String q, 
                              Model model, 
                              HttpSession session) {
        if (!validarSesion(session)) {
            return "redirect:/login";
        }
        model.addAttribute("usuario", session.getAttribute("usuario"));
        model.addAttribute("listaMonitores", servicio.buscarPorMateriaONombre(q));
        model.addAttribute("q", q);
        return "admin/admindirectorio/find";
    }

    @GetMapping("/appointments")
    public String appointments(Model model, HttpSession session) {
        if (!validarSesion(session)) {
            return "redirect:/login";
        }
        model.addAttribute("usuario", session.getAttribute("usuario"));
        model.addAttribute("listaCitas", citaServicio.obtenerTodasLasCitas());
        return "admin/admindirectorio/appointments";
    }

    @GetMapping("/agendar/{id}")
    public String mostrarFormularioAgendar(@PathVariable int id, Model model, HttpSession session) {
        if (!validarSesion(session)) {
            return "redirect:/login";
        }
        monitor_entidad monitor = servicio.obtenerMonitorPorId(id);
        if (monitor == null) {
            return "redirect:/monitores";
        }
        model.addAttribute("usuario", session.getAttribute("usuario"));
        model.addAttribute("monitor", monitor);
        return "admin/admindirectorio/agendar";
    }

    @PostMapping("/agendar/{id}")
    public String procesarAgendar(
            @PathVariable int id,
            @RequestParam("studentName") String studentName,
            HttpSession session,
            RedirectAttributes redirectAttrs
    ) {
        if (!validarSesion(session)) {
            return "redirect:/login";
        }
        if (studentName == null || studentName.trim().isEmpty()) {
            redirectAttrs.addFlashAttribute("error", "El nombre del estudiante es obligatorio.");
            return "redirect:/monitores/agendar/" + id;
        }

        // Obtener el monitor
        monitor_entidad monitor = servicio.obtenerMonitorPorId(id);
        if (monitor == null) {
            redirectAttrs.addFlashAttribute("error", "Monitor no encontrado.");
            return "redirect:/monitores";
        }

        // Crear y guardar la cita en la base de datos
        cita_entidad nuevaCita = new cita_entidad();
        nuevaCita.setIdMonitor(monitor.getIdUsuario());
        nuevaCita.setNombreMonitor(monitor.getNombre() + (monitor.getApellido() != null && !monitor.getApellido().equals("-") ? " " + monitor.getApellido() : ""));
        nuevaCita.setNombreEstudiante(studentName.trim());
        nuevaCita.setMaterias(monitor.getMaterias());
        nuevaCita.setDisponibilidad(monitor.getDisponibilidad());
        
        citaServicio.guardarCita(nuevaCita);
        
        redirectAttrs.addFlashAttribute("mensaje", "Cita agendada exitosamente.");
        return "redirect:/monitores/appointments";
    }

    @GetMapping("/{id}/appointments")
    public String showAppointmentsForMonitor(
            @PathVariable int id,
            Model model,
            HttpSession session
    ) {
        if (!validarSesion(session)) {
            return "redirect:/login";
        }
        monitor_entidad monitor = servicio.obtenerMonitorPorId(id);
        if (monitor == null) {
            return "redirect:/monitores";
        }

        model.addAttribute("usuario", session.getAttribute("usuario"));
        model.addAttribute("monitor", monitor);
        model.addAttribute("listaCitas", citaServicio.obtenerCitasPorMonitor(id));

        return "admin/admindirectorio/appointments";
    }

}
