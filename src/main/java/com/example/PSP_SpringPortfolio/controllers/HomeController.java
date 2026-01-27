package com.example.PSP_SpringPortfolio.controllers;

import com.example.PSP_SpringPortfolio.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.text.SimpleDateFormat;

@RequestMapping
@Controller
public class HomeController {
    @Autowired private InfoService infoService;
    @Autowired private EstudioService estudioService;
    @Autowired private ExperienciaService experienciaService;
    @Autowired private LenguajeService lenguajeService;
    @Autowired private ProyectoService proyectoService;

    @RequestMapping
    public String getRoot(Model model, @RequestParam(name = "email_confirm", required = false) String emailConfirmation) {
        model.addAttribute("info", infoService.getAll().stream().findFirst());
        model.addAttribute("estudios", estudioService.getAll());
        model.addAttribute("experiencias", experienciaService.getAll());
        model.addAttribute("lenguajes", lenguajeService.getAll());
        model.addAttribute("proyectos", proyectoService.getAll());
        if (emailConfirmation != null) {
            model.addAttribute("confirm", "Se ha enviado el correo correctamente :)");
        }
        return "base/index";
    }
}
