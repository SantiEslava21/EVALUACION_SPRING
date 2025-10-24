package com.example.evaluacion.controller;

import com.example.evaluacion.model.*;
import com.example.evaluacion.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdministradorController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private ProfesionalService profesionalService;

    @Autowired
    private ServicioService servicioService;

    @Autowired
    private CitaService citaService;

    // -------------------- Mostrar vistaas --------------------
    @GetMapping
    public String panelAdmin(Model model) {
        return "admin/panel"; // templates/admin/panel.html
    }
    
    @GetMapping("/usuarios")
    public String listarUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "admin/usuarios/index.html"; // ruta a tu HTML de usuarios
    }
    
    @GetMapping("/profesionales")
    public String listarProfesionales(Model model) {
        model.addAttribute("profesionales", profesionalService.listarTodos());
        return "admin/profesional/index.html"; // vista: templates/admin/profesional/lista.html
    }
    
    @GetMapping("/servicios")
    public String listarServicios(Model model) {
        model.addAttribute("servicios", servicioService.listarTodos());
        return "admin/servicios/index.html"; // vista: templates/admin/servicios/lista.html
    }
    
    @GetMapping("/citas")
    public String listarCitas(Model model) {
        model.addAttribute("citas", citaService.listarTodas());
        return "admin/citas/index.html"; // vista: templates/admin/cita/lista.html
    }


    // ============================================================
    // ============= USUARIOS CRUD ================================
    // ============================================================

    @GetMapping("/usuarios/nuevo")
    public String nuevoUsuario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "admin/usuarios/nuevo.html"; // ✅ coincide con tu carpeta
    }

    @PostMapping("/usuarios/guardar")
    public String guardarUsuario(@ModelAttribute Usuario usuario) {
        usuarioService.guardar(usuario);
        if (usuario.getId() != null) {
            Usuario existente = usuarioService.buscarPorId(usuario.getId()).orElse(null);
            if (existente != null && (usuario.getPassword() == null || usuario.getPassword().isEmpty())) {
                usuario.setPassword(existente.getPassword());
            }
        }
        return "redirect:/admin/usuarios";
    }

    @GetMapping("/usuarios/editar/{id}")
    public String editarUsuario(@PathVariable Integer id, Model model) {
        model.addAttribute("usuario", usuarioService.buscarPorId(id).orElse(new Usuario()));
        return "admin/usuarios/editar.html"; // ✅ mismo formulario
    }

    @GetMapping("/usuarios/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            usuarioService.eliminar(id);
            redirectAttributes.addFlashAttribute("success", "Usuario eliminado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "No se puede eliminar el usuario porque tiene registros asociados.");
        }
        return "redirect:/admin/usuarios";
    }


    // ============================================================
    // ============= PROFESIONALES CRUD ===========================
    // ============================================================

    @GetMapping("/profesionales/nuevo")
    public String nuevoProfesionalForm(Model model) {
        model.addAttribute("profesional", new Profesional());
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "admin/profesional/nuevo";
    }

    @PostMapping("/profesionales/guardar")
    public String guardarProfesional(@ModelAttribute Profesional profesional) {
        profesionalService.guardar(profesional);
        return "redirect:/admin";
    }

    @GetMapping("/profesionales/editar/{id}")
    public String editarProfesional(@PathVariable Integer id, Model model) {
        model.addAttribute("profesional", profesionalService.buscarPorId(id).orElse(new Profesional()));
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "admin/profesional/editar";
    }

    @GetMapping("/profesionales/eliminar/{id}")
    public String eliminarProfesional(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            profesionalService.eliminar(id);
            redirectAttributes.addFlashAttribute("success", "Profesional eliminado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "No se puede eliminar el profesional porque tiene citas asociadas.");
        }
        return "redirect:/admin"; // ✅ redirige a la lista correcta
    }



    // ============================================================
    // ============= SERVICIOS CRUD ===============================
    // ============================================================

    @GetMapping("/servicios/nuevo")
    public String nuevoServicioForm(Model model) {
        model.addAttribute("servicio", new Servicio());
        return "admin/servicios/nuevo"; // ✅ coincide con mayúscula
    }

    @PostMapping("/servicios/guardar")
    public String guardarServicio(@ModelAttribute Servicio servicio) {
        servicioService.guardar(servicio);
        return "redirect:/admin/servicios";
    }

    @GetMapping("/servicios/editar/{id}")
    public String editarServicio(@PathVariable Integer id, Model model) {
        model.addAttribute("servicio", servicioService.buscarPorId(id).orElse(new Servicio()));
        return "admin/servicios/editar"; // ✅ mismo nombre
    }

    @GetMapping("/servicios/eliminar/{id}")
    public String eliminarServicio(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            servicioService.eliminar(id);
            redirectAttributes.addFlashAttribute("success", "Servicio eliminado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "No se puede eliminar el servicio porque está asociado a citas.");
        }
        return "redirect:/admin/servicios";
    }

    // ============================================================
    // ============= CITAS CRUD ==================================
    // ============================================================

    @GetMapping("/citas/nuevo")
    public String nuevaCitaForm(Model model) {
        model.addAttribute("cita", new Cita());
        model.addAttribute("usuarios", usuarioService.listarTodos());
        model.addAttribute("profesionales", profesionalService.listarTodos());
        model.addAttribute("servicios", servicioService.listarTodos());
        return "admin/cita/nuevo";
    }

    @PostMapping("/citas/guardar")
    public String guardarCita(@ModelAttribute Cita cita) {
        citaService.guardar(cita);
        return "redirect:/admin";
    }

    @GetMapping("/citas/editar/{id}")
    public String editarCita(@PathVariable Integer id, Model model) {
        model.addAttribute("cita", citaService.buscarPorId(id).orElse(new Cita()));
        model.addAttribute("usuarios", usuarioService.listarTodos());
        model.addAttribute("profesionales", profesionalService.listarTodos());
        model.addAttribute("servicios", servicioService.listarTodos());
        return "admin/cita/editar";
    }

    @GetMapping("/citas/eliminar/{id}")
    public String eliminarCita(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            citaService.eliminar(id);
            redirectAttributes.addFlashAttribute("success", "Cita eliminada correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "No se puede eliminar la cita porque está relacionada con otros datos.");
        }
        return "redirect:/admin/citas";
    }

}
