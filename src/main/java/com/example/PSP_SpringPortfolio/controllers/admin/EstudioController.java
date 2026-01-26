package com.example.PSP_SpringPortfolio.controllers.admin;

import com.example.PSP_SpringPortfolio.models.Estudio;
import com.example.PSP_SpringPortfolio.services.EstudioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.thymeleaf.util.DateUtils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

@Controller
@RequestMapping("/admin/estudio")
public class EstudioController {
    @Autowired private EstudioService estudioService;

    @RequestMapping("/new")
    public String newEstudio() {
        return "admin/admin_components/estudio_new";
    }

    @PostMapping("/new")
    public String newEstudio(@RequestParam String title, @RequestParam String institution,
                           @RequestParam String description, @RequestParam String start, @RequestParam String end) throws ParseException {
        Estudio e = Estudio.builder()
                .title(title)
                .institution(institution)
                .description(description)
                .start(new SimpleDateFormat("dd-MM-yy").parse(start))
                .end(new SimpleDateFormat("dd-MM-yy").parse(end))
                .build();
        estudioService.add(e);
        return "redirect:/admin";
    }

    @RequestMapping("/mod/{id}")
    public String modEstudio(@PathVariable Long id, Model model) throws ParseException {
        Estudio e = estudioService.get(id);
        model.addAttribute("estudio", e);
        model.addAttribute("e_start", (e.getStart().getYear() + 1900) + "-" + (e.getStart().getMonth() + 1) + "-" + e.getStart().getDate());
        model.addAttribute("e_end", new SimpleDateFormat("dd-MM-yy").parse(e.getEnd().toString()));

        return "admin/admin_components/estudio_mod";
    }

    @PostMapping("/mod/{id}")
    public String modEstudio(@PathVariable Long id, @RequestParam String title, @RequestParam String institution,
                             @RequestParam String description, @RequestParam String start, @RequestParam String end) throws ParseException {
        Estudio e = Estudio.builder()
                .id(id)
                .title(title)
                .institution(institution)
                .description(description)
                .start(new SimpleDateFormat("dd/MM/yy").parse(start))
                .end(new SimpleDateFormat("dd/MM/yy").parse(end))
                .build();
        estudioService.update(id, e);
        return "redirect:/admin";
    }

    @RequestMapping("/del/{id}")
    public String delEstudio(@PathVariable Long id) {
        estudioService.delete(id);
        return "redirect:/admin";
    }

}
