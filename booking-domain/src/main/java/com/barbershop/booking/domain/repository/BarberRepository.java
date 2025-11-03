package com.barbershop.booking.domain.repository;

import com.barbershop.booking.domain.model.Barber;
import com.barbershop.booking.domain.value.BarberId;

import java.util.Optional;

public interface BarberRepository {
    Optional<Barber> findById(BarberId id);
}
