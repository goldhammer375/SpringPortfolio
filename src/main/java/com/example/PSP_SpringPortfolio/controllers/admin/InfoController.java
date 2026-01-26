package com.example.PSP_SpringPortfolio.controllers.admin;

import com.example.PSP_SpringPortfolio.models.Info;
import com.example.PSP_SpringPortfolio.services.InfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin/info")
public class InfoController {
    private String view = "admin/admin";
    @Autowired private InfoService infoService;

    @PutMapping("/mod")
    public String modInfo(@RequestParam Long id, @RequestParam String name,
                          @RequestParam String email, @RequestParam String description,
                          @RequestParam String linkedinUrl, @RequestParam String githubUrl,
                          @RequestParam String photoUrl) {
        infoService.update(id, new Info(id, name, description, photoUrl, email, linkedinUrl, githubUrl));
        return "redirect:/admin";
    }

    @PostMapping("/mod")
    public String modInfoPost(@RequestParam Long id, @RequestParam String name,
                          @RequestParam String email, @RequestParam String description,
                          @RequestParam String linkedinUrl, @RequestParam String githubUrl,
                          @RequestParam String photoUrl) {
        System.out.println(description);
        infoService.update(id, new Info(id, name, description, photoUrl, email, linkedinUrl, githubUrl));
        return "redirect:/admin";
    }

}
