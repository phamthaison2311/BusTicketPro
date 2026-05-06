package com.bus_ticket_pro.model.dto;

import lombok.Data;

@Data
public class BusDTO {
    private String name;
    private String licensePlate;
    private int totalSeats;
    private Long routeId;
}