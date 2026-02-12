package com.luis.cursospringboot.portfolio.myportfoliobackend.controller;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String showLoginForm(@RequestParam(value ="error", required = false) String error,
                                @RequestParam(value ="logout", required = false)String logout,
                                Model model,
                                Authentication authentication ){
        if( authentication!= null && authentication.isAuthenticated() && !(authentication instanceof AnonymousAuthenticationToken)) {
            return "redirect:/personal-info";
        }
        if( error!= null ) model.addAttribute("error", "Usuario o contraseña incorrecta");
        if( logout!= null ) model.addAttribute("message", "Has cerrado sesión correctamente");


        return "auth/form-login";
    }
}
