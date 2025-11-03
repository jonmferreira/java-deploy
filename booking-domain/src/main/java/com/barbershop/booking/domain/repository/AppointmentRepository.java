package com.barbershop.booking.domain.repository;

import com.barbershop.booking.domain.model.Appointment;
import com.barbershop.booking.domain.value.AppointmentId;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {
    Appointment save(Appointment appointment);

    Optional<Appointment> findById(AppointmentId id);

    boolean existsConflict(Appointment appointment);

    List<Appointment> findByDate(LocalDate date);
}
