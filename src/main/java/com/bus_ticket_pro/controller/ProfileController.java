package com.bus_ticket_pro.controller;

import com.bus_ticket_pro.model.dto.ProfileDTO;
import com.bus_ticket_pro.model.entity.User;
import com.bus_ticket_pro.service.ProfileService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/profile")
public class ProfileController {

    private final ProfileService profileService;

    private User getUser(HttpSession session) {
        return (User) session.getAttribute("user");
    }

    @GetMapping
    public String profilePage(HttpSession session, Model model) {

        User user = getUser(session);
        if (user == null) return "redirect:/auth/login";

        ProfileDTO dto = profileService.getProfile(user.getId());
        model.addAttribute("profile", dto);

        return "profile";
    }

    @PostMapping
    public String updateProfile(@ModelAttribute ProfileDTO dto,
                                HttpSession session) {

        User user = getUser(session);
        if (user == null) return "redirect:/auth/login";

        profileService.updateProfile(user.getId(), dto);

        return "redirect:/profile";
    }
}