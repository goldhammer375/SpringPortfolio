package com.example.PSP_SpringPortfolio.controllers.admin;

import com.example.PSP_SpringPortfolio.models.Experiencia;
import com.example.PSP_SpringPortfolio.services.ExperienciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/experiencia")
public class ExperienciaController {
    @Autowired private ExperienciaService experienciaService;

    @RequestMapping("/new")
    public String newExperiencia(Model m) {
        m.addAttribute("experiencia", new Experiencia());
        return "admin/admin_components/experiencia_form";
    }

    @PostMapping("/new")
    public String newExperiencia(@ModelAttribute("experiencia") Experiencia experiencia) {
        experienciaService.add(experiencia);
        return "redirect:/admin";
    }

    @RequestMapping("/mod/{id}")
    public String modExperiencia(@PathVariable Long id, Model model) {
        Experiencia e = experienciaService.get(id);
        model.addAttribute("experiencia", e);
        return "admin/admin_components/experiencia_form";
    }

    @PostMapping("/mod/{id}")
    public String modExperiencia(@ModelAttribute("experiencia") Experiencia experiencia) {
        experienciaService.update(experiencia.getId(), experiencia);
        return "redirect:/admin";
    }

    @RequestMapping("/del/{id}")
    public String delExperiencia(@PathVariable Long id) {
        experienciaService.delete(id);
        return "redirect:/admin?del_experiencia=true";
    }
}
