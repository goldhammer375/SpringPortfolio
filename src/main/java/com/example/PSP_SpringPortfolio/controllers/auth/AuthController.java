package com.example.PSP_SpringPortfolio.controllers.auth;

import com.example.PSP_SpringPortfolio.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/log")
@Controller
public class AuthController {
    private String registerView = "log/register";
    private String loginView = "log/login";


    @Autowired private UsuarioService usuarioService;

    @RequestMapping("/in")
    public String getLogin(
            @RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            Model model) {
        if (error != null) {
            model.addAttribute("error", "Usuario o contraseña incorrectos");
        }
        if (logout != null) {
            model.addAttribute("message", "Has cerrado sesión correctamente");
        }
        return loginView;
    }

    @GetMapping("/reg")
    public String getRegisterView() {
        return registerView;
    }

    @PostMapping("/reg")
    public String registerUser(
            @RequestParam("username") String username, @RequestParam("password") String password,
            @RequestParam("email") String email, Model model) {
        try {
            if (username.isEmpty() || password.isEmpty() || email.isEmpty()) {
                model.addAttribute("error", "Todos los campos son obligatorios");
                return registerView;
            }
            if (password.length() < 6) {
                model.addAttribute("error", "La contraseña debe tener al menos 6 caracteres");
                return registerView;
            }
            usuarioService.registrarUsuario(username, password, email);
            model.addAttribute("message", "Usuario registrado correctamente");
            return loginView;
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return registerView;
        }
    }
}
