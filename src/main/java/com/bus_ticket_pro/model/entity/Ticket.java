package com.bus_ticket_pro.model.entity;

import com.bus_ticket_pro.enums.TicketStatus;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String phone;

    @Enumerated(EnumType.STRING)
    private TicketStatus status;

    @ManyToOne
    private Trip trip;

    @OneToOne
    private Seat seat;
}