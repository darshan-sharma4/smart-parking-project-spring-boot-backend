package com.smart_tech.smart_parking_system.service;

import com.smart_tech.smart_parking_system.entity.ParkingTicket;
import com.smart_tech.smart_parking_system.enums.TicketStatus;
import com.smart_tech.smart_parking_system.repository.ParkingTicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ParkingTicketService {

    private final ParkingTicketRepository parkingTicketRepository;

    public ParkingTicket createTicket(String vehicleNumber) {
        ParkingTicket ticket = new ParkingTicket();
        
        // Generate a unique ID with prefix PK-
        String uniqueId = "PK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        ticket.setId(uniqueId);
        
        ticket.setVehicleNumber(vehicleNumber);
        ticket.setEntryTime(LocalDateTime.now());
        ticket.setStatus(TicketStatus.ACTIVE);
        
        return parkingTicketRepository.save(ticket);
    }

    public ParkingTicket validateExit(String ticketId) {
        ParkingTicket ticket = parkingTicketRepository.findById(ticketId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid ticket error: Ticket not found"));

        if (ticket.getStatus() == TicketStatus.EXITED) {
            throw new IllegalArgumentException("Already used error: Ticket has already been validated for exit");
        }

        ticket.setExitTime(LocalDateTime.now());
        ticket.setStatus(TicketStatus.EXITED);

        return parkingTicketRepository.save(ticket);
    }

    public List<ParkingTicket> getAllTickets() {
        return parkingTicketRepository.findAll();
    }
}
