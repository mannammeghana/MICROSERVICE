

package com.example.booking_service.service;

import com.example.booking_service.model.Booking;
import com.example.booking_service.repository.BookingRepositpry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {
    @Autowired
    private BookingRepositpry repository;

    public List<Booking> getAll() { return repository.findAll(); }
    public Booking getById(Long id) { return repository.findById(id).orElse(null); }
    public Booking create(Booking b) { return repository.save(b); }
    public Booking update(Long id, Booking b) {
        b.setId(id); return repository.save(b);
    }
    public void delete(Long id) { repository.deleteById(id); }
}
