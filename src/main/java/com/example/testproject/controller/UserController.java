package com.example.testproject.controller;

import com.example.testproject.dto.LoginForm;
import com.example.testproject.dto.RegisterForm;
import com.example.testproject.entity.UserEntity;
import com.example.testproject.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping("/register")
    public String handleRegister(RegisterForm registerForm, Model model) {
        try {
            userService.handleRegister(registerForm);
            return "redirect:/login";
        } catch(IllegalArgumentException e) {
            model.addAttribute("errorMsg", e.getMessage());
            return "register";
        }
    }

    @PostMapping("/login")
    public String handleLogin(LoginForm loginForm, HttpSession session, Model model) {
        boolean success = userService.handleLogin(loginForm);

        if (success) {
            UserEntity loginUser = userService.findUserByUsernameAndPassword(loginForm.getUsername(), loginForm.getPassword());
            session.setAttribute("loginUser", loginUser);
            return "redirect:/main";
        } else {
            model.addAttribute("errorMsg", "IDまたはPWが一致しません");
            return "login";
        }
    }
}
