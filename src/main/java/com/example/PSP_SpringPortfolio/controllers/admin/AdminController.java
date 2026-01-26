package com.example.PSP_SpringPortfolio.controllers.admin;

import com.example.PSP_SpringPortfolio.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private InfoService infoService;
    @Autowired
    private EstudioService estudioService;
    @Autowired
    private ExperienciaService experienciaService;
    @Autowired
    private LenguajeService lenguajeService;
    @Autowired
    private ProyectoService proyectoService;

    @GetMapping
    public String admin(Model m) {
        m.addAttribute("info", infoService.getAll().stream().findFirst());
        m.addAttribute("estudios", estudioService.getAll());
        m.addAttribute("experiencias", experienciaService.getAll());
        m.addAttribute("lenguajes", lenguajeService.getAll());
        m.addAttribute("proyectos", proyectoService.getAll());
        return "admin/admin";
    }

}
