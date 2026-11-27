package com.ece.roombooking.service;

import com.ece.roombooking.model.Reservation;
import java.util.List;
import com.ece.roombooking.repository.ReservationRepository;
import org.springframework.stereotype.Service;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }
    public Reservation saveReservation(Reservation reservation) {

        List<Reservation> conflicts =
                reservationRepository
                        .findByRoomIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                                reservation.getRoom().getId(),
                                reservation.getEndDate(),
                                reservation.getStartDate()
                        );
        if (reservation.getEndDate().isBefore(reservation.getStartDate())) {
            throw new RuntimeException("La date de fin doit être après la date de début");
        }

        if (!conflicts.isEmpty()) {
            throw new RuntimeException("Salle déjà réservée sur ce créneau");
        }

        return reservationRepository.save(reservation);
    }
    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }
    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }
    public Reservation updateReservation(Long id, Reservation reservation) {
        Reservation existingReservation =
                reservationRepository.findById(id).orElse(null);

        if (existingReservation != null &&
                "ANNULEE".equals(existingReservation.getStatus())) {

            throw new RuntimeException(
                    "Une réservation annulée ne peut pas être modifiée"
            );
        }
        reservation.setId(id);
        return reservationRepository.save(reservation);
    }
}