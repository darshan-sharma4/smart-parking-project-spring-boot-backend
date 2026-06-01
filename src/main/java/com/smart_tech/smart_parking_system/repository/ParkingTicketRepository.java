package com.smart_tech.smart_parking_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.smart_tech.smart_parking_system.entity.ParkingTicket;

@Repository
public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, String> {

	List<ParkingTicket> findTop10ByOrderByEntryTimeDesc();
}
