package com.barbershop.booking.domain.event;

import com.barbershop.booking.domain.model.Appointment;
import com.barbershop.shared.domain.DomainEvent;

import java.time.Instant;

public record AppointmentCreated(Appointment appointment, Instant occurredOn) implements DomainEvent {

    public AppointmentCreated(Appointment appointment) {
        this(appointment, Instant.now());
    }

    @Override
    public String type() {
        return "AppointmentCreated";
    }
}
