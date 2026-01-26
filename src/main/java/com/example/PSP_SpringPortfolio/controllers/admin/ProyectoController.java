package com.example.PSP_SpringPortfolio.controllers.admin;

import com.example.PSP_SpringPortfolio.models.Proyecto;
import com.example.PSP_SpringPortfolio.services.LenguajeService;
import com.example.PSP_SpringPortfolio.services.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

@Controller
@RequestMapping("/admin/proyecto")
public class ProyectoController {
    @Autowired private ProyectoService proyectoService;
    @Autowired private LenguajeService lenguajeService;

    @RequestMapping("/new")
    public String newProyecto(Model m) {
        m.addAttribute("proyecto", new Proyecto());
        m.addAttribute("todosLenguajes", lenguajeService.getAll());
        return "admin/admin_components/proyecto_form";
    }
    @PostMapping("/new")
    public String newProyecto(@ModelAttribute("proyecto") Proyecto proyecto) throws ParseException {
        proyectoService.add(proyecto);
        return "redirect:/admin";
    }

    @RequestMapping("/mod/{id}")
    public String modProyecto(@PathVariable Long id, Model model) {
        Proyecto p = proyectoService.get(id);
        DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        model.addAttribute("proyecto", p);
        model.addAttribute("todosLenguajes", lenguajeService.getAll());
        return "admin/admin_components/proyecto_form";
    }

    @PostMapping("/mod/{id}")
    public String modProyecto(@ModelAttribute("proyecto") Proyecto proyecto) throws ParseException {
        proyectoService.update(proyecto.getId(), proyecto);
        return "redirect:/admin";
    }

    @RequestMapping("/del/{id}")
    public String delProyecto(@PathVariable Long id) {
        proyectoService.delete(id);
        return "redirect:/admin";
    }
}
