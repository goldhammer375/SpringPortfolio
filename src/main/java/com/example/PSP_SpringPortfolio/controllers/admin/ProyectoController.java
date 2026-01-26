package com.example.PSP_SpringPortfolio.controllers.admin;

import com.example.PSP_SpringPortfolio.models.Proyecto;
import com.example.PSP_SpringPortfolio.services.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

@Controller
@RequestMapping("/admin/proyecto")
public class ProyectoController {
    private String view = "admin";
    @Autowired private ProyectoService proyectoService;

    @RequestMapping("/new")
    public String newProyecto() {
        return "admin/admin_components/proyecto_new";
    }
    @PostMapping("/new")
    public String newProyecto(@RequestParam String name, @RequestParam String description, @RequestParam String githubUrl,
                              @RequestParam String imageUrl, @RequestParam String date) throws ParseException {
        Proyecto p = Proyecto.builder()
                .name(name)
                .description(description)
                .githubUrl(githubUrl)
                .imageUrl(imageUrl)
                .date(new SimpleDateFormat("dd/MM/yy").parse(date))
                .build();
        proyectoService.add(p);
        return view;
    }

    @RequestMapping("/mod/{id}")
    public String modProyecto(@PathVariable Long id, Model model) {
        model.addAttribute("proyecto", proyectoService.get(id));
        return "admin/admin_components/proyecto_mod";
    }

    @PutMapping("/mod/{id}")
    public String modProyecto(@PathVariable Long id, @RequestParam String name, @RequestParam String description,
                              @RequestParam String githubUrl, @RequestParam String imageUrl, @RequestParam String date) throws ParseException {
        Proyecto p = Proyecto.builder()
                .name(name)
                .description(description)
                .githubUrl(githubUrl)
                .imageUrl(imageUrl)
                .date(new SimpleDateFormat("dd/MM/yy").parse(date))
                .build();
        proyectoService.update(id, p);
        return view;
    }

    @RequestMapping("/del/{id}")
    public String delProyecto(@PathVariable Long id) {
        proyectoService.delete(id);
        return view;
    }
}
