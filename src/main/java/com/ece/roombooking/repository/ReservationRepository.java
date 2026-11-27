package com.ece.roombooking.repository;


import com.ece.roombooking.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;


public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByRoomIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            Long roomId,
            LocalDateTime endDate,
            LocalDateTime startDate
    );
}

