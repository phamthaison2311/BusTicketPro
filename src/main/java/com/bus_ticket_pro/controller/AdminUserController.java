package com.bus_ticket_pro.controller;

import com.bus_ticket_pro.model.entity.User;
import com.bus_ticket_pro.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/user")
@RequiredArgsConstructor
public class AdminUserController {

    private final UserService userService;

    @GetMapping
    public String list(HttpSession session, Model model) {

        User admin = (User) session.getAttribute("user");

        if (admin == null) return "redirect:/auth/login";
        if (!admin.getRole().name().equals("ADMIN")) return "redirect:/home";

        model.addAttribute("users", userService.getAll());
        model.addAttribute("user", admin);

        return "admin/user-list";
    }

    @GetMapping("/role/{id}")
    public String changeRole(@PathVariable Long id) {
        userService.toggleRole(id);
        return "redirect:/admin/user";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        userService.delete(id);
        return "redirect:/admin/user";
    }
}
