package com.barbershop.booking.domain.event;

import com.barbershop.booking.domain.model.Appointment;
import com.barbershop.shared.domain.DomainEvent;

import java.time.Instant;

public record AppointmentConfirmed(Appointment appointment, Instant occurredOn) implements DomainEvent {

    public AppointmentConfirmed(Appointment appointment) {
        this(appointment, Instant.now());
    }

    @Override
    public String type() {
        return "AppointmentConfirmed";
    }
}
