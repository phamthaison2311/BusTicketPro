package com.bus_ticket_pro.repository;

import com.bus_ticket_pro.model.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RouteRepository extends JpaRepository<Route, Long> {}