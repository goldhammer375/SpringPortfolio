package com.example.PSP_SpringPortfolio.controllers.admin;

import com.example.PSP_SpringPortfolio.models.Experiencia;
import com.example.PSP_SpringPortfolio.services.ExperienciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;

@Controller
@RequestMapping("/admin/experiencia")
public class ExperienciaController {
    @Autowired private ExperienciaService experienciaService;

    @RequestMapping("/new")
    public String newExperiencia() {
        return "admin/admin_components/experiencia_new";
    }

    @PostMapping("/new")
    public String newExperiencia(@RequestParam String puesto, @RequestParam String empresa,
                                 @RequestParam String description, @RequestParam String start, @RequestParam String end) throws ParseException {
        Experiencia e = Experiencia.builder()
                .puesto(puesto)
                .empresa(empresa)
                .description(description)
                .start(new SimpleDateFormat("yyyy-MM-dd").parse(start))
                .end(new SimpleDateFormat("yyyy-MM-dd").parse(end))
                .build();
        experienciaService.add(e);
        return "redirect:/admin";
    }

    @RequestMapping("/mod/{id}")
    public String modExperiencia(@PathVariable Long id, Model model) {
        Experiencia e = experienciaService.get(id);
        model.addAttribute("experiencia", e);
        model.addAttribute("e_start", (e.getStart().getYear() + 1900) + "-" + (e.getStart().getMonth() + 1) + "-" + e.getStart().getDate());
        model.addAttribute("e_end", (e.getEnd().getYear() + 1900) + "-" + (e.getEnd().getMonth() + 1) + "-" + e.getEnd().getDate());
        return "admin/admin_components/experiencia_mod";
    }

    @PutMapping("/mod/{id}")
    public String modExperiencia(@PathVariable Long id, @RequestParam String puesto, @RequestParam String empresa,
                                 @RequestParam String description, @RequestParam String start, @RequestParam String end) throws ParseException {
        Experiencia e = Experiencia.builder()
                        .id(id)
                        .puesto(puesto)
                        .empresa(empresa)
                        .description(description)
                        .start(new SimpleDateFormat("yyyy-MM-dd").parse(start))
                        .end(new SimpleDateFormat("yyyy-MM-dd").parse(end))
                        .build();
        experienciaService.update(id, e);
        return "redirect:/admin";
    }

    @RequestMapping("/del/{id}")
    public String delExperiencia(@PathVariable Long id) {
        experienciaService.delete(id);
        return "redirect:/admin";
    }
}
