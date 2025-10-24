package com.example.evaluacion.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.evaluacion.service.ServicioService;

@Controller
public class serviciosController {

    @Autowired
    private ServicioService servicioService;

    @GetMapping("/")
    public String listarServicios(Model model) {
        model.addAttribute("servicios", servicioService.listarTodos());
        return "index"; // Ojo: sin ".html"
    }
}
