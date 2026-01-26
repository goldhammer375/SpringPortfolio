package com.example.PSP_SpringPortfolio.controllers.admin;

import com.example.PSP_SpringPortfolio.models.Experiencia;
import com.example.PSP_SpringPortfolio.services.ExperienciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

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
                .start(new SimpleDateFormat("dd-MM-yy").parse(start))
                .end(new SimpleDateFormat("dd-MM-yy").parse(end))
                .build();
        experienciaService.add(e);
        return "redirect:/admin";
    }

    @RequestMapping("/mod/{id}")
    public String modExperiencia(@PathVariable Long id, Model model) {
        model.addAttribute("experiencia", experienciaService.get(id));
        return "admin/admin_components/experiencia_mod";
    }

    @PutMapping("/mod/{id}")
    public String modExperiencia(@PathVariable Long id, @RequestParam String puesto, @RequestParam String empresa,
                                 @RequestParam String description, @RequestParam Date start, @RequestParam Date end) {
        experienciaService.update(id, new Experiencia(id, puesto, empresa, description, start, end));
        return "redirect:/admin";
    }

    @RequestMapping("/del/{id}")
    public String delExperiencia(@PathVariable Long id) {
        experienciaService.delete(id);
        return "redirect:/admin";
    }
}
