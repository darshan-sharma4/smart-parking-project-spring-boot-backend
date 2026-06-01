package com.smart_tech.smart_parking_system.controller;

import com.smart_tech.smart_parking_system.entity.ParkingTicket;
import com.smart_tech.smart_parking_system.service.ParkingTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tickets")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class ParkingTicketController {

    private final ParkingTicketService parkingTicketService;

    @GetMapping
    public ResponseEntity<List<ParkingTicket>> getAllTickets() {
        return ResponseEntity.ok(parkingTicketService.getAllTickets());
    }

    @PostMapping("/entry")
    public ResponseEntity<?> createTicket(@RequestBody Map<String, String> request) {
        String vehicleNumber = request.get("vehicleNumber");
        if (vehicleNumber == null || vehicleNumber.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Vehicle number is required"));
        }

        try {
            ParkingTicket ticket = parkingTicketService.createTicket(vehicleNumber);
            
            // We pass the ticket ID as the QR data for the frontend to render the QR code
            Map<String, Object> response = new HashMap<>();
            response.put("ticket", ticket);
            response.put("qrData", ticket.getId());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("error", "An error occurred during ticket creation."));
        }
    }

    @PostMapping("/exit/{ticketId}")
    public ResponseEntity<?> validateExit(@PathVariable String ticketId) {
        try {
            ParkingTicket ticket = parkingTicketService.validateExit(ticketId);
            return ResponseEntity.ok(ticket);
        } catch (IllegalArgumentException e) {
            // Catches our specific "Invalid ticket" and "Already used" errors
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("error", "An error occurred during exit validation."));
        }
    }
}
