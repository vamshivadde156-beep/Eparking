package com.example.eparking.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.eparking.entity.ParkingTicket;

public interface ParkingTicketRepository  extends JpaRepository<ParkingTicket,Long>{

	Optional<ParkingTicket> findByVehicleNo(String vehicleNo);
}
