package com.bus_ticket_pro.controller;

import com.bus_ticket_pro.model.dto.BusDTO;
import com.bus_ticket_pro.service.BusService;
import com.bus_ticket_pro.repository.RouteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/bus")
@RequiredArgsConstructor
public class BusController {

    private final BusService busService;
    private final RouteRepository routeRepo;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("buses", busService.getAll());
        model.addAttribute("routes", routeRepo.findAll());
        model.addAttribute("busDTO", new BusDTO());
        return "admin/bus-list";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute BusDTO dto) {
        busService.create(dto);
        return "redirect:/admin/bus";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        busService.delete(id);
        return "redirect:/admin/bus";
    }
}