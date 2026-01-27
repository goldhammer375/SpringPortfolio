package com.example.PSP_SpringPortfolio.controllers.admin;

import com.example.PSP_SpringPortfolio.models.Estudio;
import com.example.PSP_SpringPortfolio.services.EstudioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/estudio")
public class EstudioController {
    @Autowired private EstudioService estudioService;

    @RequestMapping("/new")
    public String newEstudio(Model m) {
        m.addAttribute("estudio", new Estudio());
        return "admin/admin_components/estudio_form";
    }

    @PostMapping("/new")
    public String newEstudio(@ModelAttribute("estudio") Estudio estudio) {
        estudioService.add(estudio);
        return "redirect:/admin";
    }

    @RequestMapping("/mod/{id}")
    public String modEstudio(@PathVariable Long id, Model model) {
        Estudio e = estudioService.get(id);
        model.addAttribute("estudio", e);
        return "admin/admin_components/estudio_form";
    }

    @PostMapping("/mod/{id}")
    public String modEstudio(@ModelAttribute("estudio") Estudio estudio) {
        estudioService.update(estudio.getId(), estudio);
        return "redirect:/admin";
    }

    @RequestMapping("/del/{id}")
    public String delEstudio(@PathVariable Long id) {
        estudioService.delete(id);
        return "redirect:/admin?del_estudio=true";
    }

}
