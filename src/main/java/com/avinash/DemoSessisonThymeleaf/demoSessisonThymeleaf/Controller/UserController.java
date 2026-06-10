package com.avinash.DemoSessisonThymeleaf.demoSessisonThymeleaf.Controller;

import com.avinash.DemoSessisonThymeleaf.demoSessisonThymeleaf.Entity.User;
import com.avinash.DemoSessisonThymeleaf.demoSessisonThymeleaf.Service.Services;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
public class UserController {

    private Services services;
    private PasswordEncoder passwordEncoder;

    public UserController(Services service, PasswordEncoder passwordEncoder) {
        this.services = service;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/saveUser")
    public String saveUser(@ModelAttribute User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("ROLE_USER");
        services.saveUser(user);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }


    @GetMapping("/firstpage")
    public String firstpage() {
        return "firstpage";
    }
}
