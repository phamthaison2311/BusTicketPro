package com.bus_ticket_pro.service;

import com.bus_ticket_pro.model.dto.BusDTO;
import com.bus_ticket_pro.model.entity.Bus;
import com.bus_ticket_pro.model.entity.Route;
import com.bus_ticket_pro.repository.BusRepository;
import com.bus_ticket_pro.repository.RouteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BusService {

    private final BusRepository busRepo;
    private final RouteRepository routeRepo;

    public List<Bus> getAll() {
        return busRepo.findAll();
    }

    public void create(BusDTO dto) {

        Route route = routeRepo.findById(dto.getRouteId())
                .orElseThrow(() -> new RuntimeException("Route not found"));

        Bus bus = Bus.builder()
                .name(dto.getName())
                .licensePlate(dto.getLicensePlate())
                .totalSeats(dto.getTotalSeats())
                .route(route)
                .build();

        busRepo.save(bus);
    }

    public void delete(Long id) {
        busRepo.deleteById(id);
    }
}