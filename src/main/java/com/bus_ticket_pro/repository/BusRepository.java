package com.bus_ticket_pro.repository;

import com.bus_ticket_pro.model.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BusRepository extends JpaRepository<Bus, Long> {
}
