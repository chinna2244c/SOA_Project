package com.klu.bookingservice.repository;

import com.klu.bookingservice.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserId(Long userId);

    List<Booking> findByBookingStatus(String bookingStatus);

    @Query("SELECT SUM(b.totalFare) FROM Booking b WHERE b.bookingStatus = 'CONFIRMED'")
    Double calculateTotalFare();

    @Query("SELECT SUM(b.numberOfTickets) FROM Booking b WHERE b.bookingStatus = 'CONFIRMED'")
    Long calculateTotalTickets();

    long countByBookingStatus(String bookingStatus);
}
