package com.example.eparking.service;

import com.example.eparking.entity.ParkingTicket;
import com.example.eparking.repository.ParkingRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ParkingService {

    private final ParkingRepository repo;

    public ParkingService(ParkingRepository repo) {
        this.repo = repo;
    }

    public ParkingTicket park(ParkingTicket ticket) {
        ticket.setEntryTime(LocalDateTime.now());
        return repo.save(ticket);
    }

    public ParkingTicket exit(Long id) {
        ParkingTicket t = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        t.setExitTime(LocalDateTime.now());

        long seconds = Duration.between(t.getEntryTime(), t.getExitTime()).getSeconds();
        t.setFee(t.getVehicleType().equalsIgnoreCase("BIKE") ? seconds * 0.5 : seconds);

        return repo.save(t);
    }

    // ✅ THIS METHOD FIXES YOUR ERROR
    public List<ParkingTicket> getAll() {
        return repo.findAll();
    }
}
