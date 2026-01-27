package com.example.PSP_SpringPortfolio.controllers.admin;

import com.example.PSP_SpringPortfolio.models.Lenguaje;
import com.example.PSP_SpringPortfolio.models.Proyecto;
import com.example.PSP_SpringPortfolio.services.LenguajeService;
import com.example.PSP_SpringPortfolio.services.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/admin/lenguaje")
public class LenguajeController {
    @Autowired private LenguajeService lenguajeService;
    @Autowired private ProyectoService proyectoService;

    @RequestMapping("/new")
    public String newLenguaje(Model m) {
        m.addAttribute("lenguaje", new Lenguaje());
        m.addAttribute("todosProyectos", proyectoService.getAll());
        return "admin/admin_components/lenguaje_form";
    }

    @PostMapping("/new")
    public String newLenguaje(@ModelAttribute("lenguaje") Lenguaje lenguaje) {
        lenguajeService.add(lenguaje);
        return "redirect:/admin";
    }

    @RequestMapping("/mod/{id}")
    public String modLenguaje(@PathVariable Long id, Model model) {
        model.addAttribute("lenguaje", lenguajeService.get(id));
        model.addAttribute("todosProyectos", proyectoService.getAll());
        return "admin/admin_components/lenguaje_form";
    }

    @PostMapping("/mod/{id}")
    public String modLenguaje(@ModelAttribute("lenguaje") Lenguaje lenguaje) {

        // todo

        lenguajeService.update(lenguaje.getId(), lenguaje);
        return "redirect:/admin";
    }

    @RequestMapping("/del/{id}")
    public String delLenguaje(@PathVariable Long id) {
        lenguajeService.delete(id);
        return "redirect:/admin?del_lenguaje=true";
    }
}
