package com.example.eparking.repository;

import com.example.eparking.entity.ParkingTicket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParkingRepository extends JpaRepository<ParkingTicket, Long> {

    // ✅ REQUIRED METHOD
    List<ParkingTicket> findByExitTimeIsNull();
}
