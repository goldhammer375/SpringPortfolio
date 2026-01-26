package com.example.PSP_SpringPortfolio.controllers.admin;

import com.example.PSP_SpringPortfolio.models.Lenguaje;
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
    public String newLenguaje() {
        return "admin/admin_components/lenguaje_new";
    }

    @PostMapping("/new")
    public String newLenguaje(@RequestParam String name, @RequestParam String iconUrl) {
        Lenguaje l = Lenguaje.builder()
                .name(name)
                .iconUrl(iconUrl)
                .projects(new ArrayList<>())
                .build();
        lenguajeService.add(l);
        return "redirect:/admin";
    }

    @RequestMapping("/mod/{id}")
    public String modLenguaje(@PathVariable Long id, Model model) {
        model.addAttribute("lenguaje", lenguajeService.get(id));
        model.addAttribute("proyectos", lenguajeService.getAll());
        return "admin/admin_components/lenguaje_mod";
    }

    @PutMapping("/mod/{id}")
    public String modLenguaje(@PathVariable Long id, @RequestParam String name, @RequestParam String iconUrl) {
        Lenguaje l = Lenguaje.builder()
                .name(name)
                .iconUrl(iconUrl)
                .build();
        lenguajeService.update(id, l);
        return "redirect:/admin";
    }

    @RequestMapping("/del/{id}")
    public String delLenguaje(@PathVariable Long id, @RequestParam String name, @RequestParam String iconUrl) {
        lenguajeService.delete(id);
        return "redirect:/admin";
    }
}
