package com.example.PSP_SpringPortfolio.controllers.admin;

import com.example.PSP_SpringPortfolio.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
    public String admin(@RequestParam(value = "del_estudio", required = false) String delEstudio,
                        @RequestParam(value = "del_experiencia", required = false) String delExperiencia,
                        @RequestParam(value = "del_lenguaje", required = false) String delLenguaje,
                        @RequestParam(value = "del_proyecto", required = false) String delProyecto ,Model m) {
        m.addAttribute("info", infoService.getAll().stream().findFirst());
        m.addAttribute("estudios", estudioService.getAll());
        m.addAttribute("experiencias", experienciaService.getAll());
        m.addAttribute("lenguajes", lenguajeService.getAll());
        m.addAttribute("proyectos", proyectoService.getAll());
        if (delEstudio != null) {
            m.addAttribute("del_estudio", "El estudio se ha borrado correctamente.");
        } else if (delExperiencia != null) {
            m.addAttribute("del_experiencia", "La experiencia se ha borrado correctamente");
        } else if (delLenguaje != null) {
            m.addAttribute("del_lenguaje", "El lenguaje se ha borrado correctamente");
        } else if (delProyecto != null) {
            m.addAttribute("del_proyecto", "El proyecto se ha borrado correctamente");
        }
        return "admin/admin";
    }

}
