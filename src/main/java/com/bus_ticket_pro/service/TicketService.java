package com.bus_ticket_pro.service;

import com.bus_ticket_pro.enums.SeatStatus;
import com.bus_ticket_pro.enums.TicketStatus;
import com.bus_ticket_pro.model.entity.Seat;
import com.bus_ticket_pro.model.entity.Ticket;
import com.bus_ticket_pro.repository.SeatRepository;
import com.bus_ticket_pro.repository.TicketRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final SeatRepository seatRepository;

    @Transactional
    public Ticket bookTicket(Long seatId, String name, String phone) {
        Seat seat = seatRepository.findById(seatId).orElseThrow();

        if (seat.getStatus() != SeatStatus.AVAILABLE) {
            throw new RuntimeException("Seat is not available");
        }

        seat.setStatus(SeatStatus.PENDING);

        Ticket ticket = new Ticket();
        ticket.setCustomerName(name);
        ticket.setPhone(phone);
        ticket.setSeat(seat);
        ticket.setTrip(seat.getTrip());
        ticket.setStatus(TicketStatus.PENDING);

        return ticketRepository.save(ticket);
    }
}
