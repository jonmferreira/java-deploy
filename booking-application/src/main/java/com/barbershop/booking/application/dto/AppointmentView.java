package com.barbershop.booking.application.dto;

import com.barbershop.booking.domain.model.Appointment;

public record AppointmentView(
        String id,
        String status,
        String customerId,
        String barberId,
        String serviceId,
        String start,
        String end,
        String location
) {
    public static AppointmentView from(Appointment appointment) {
        return new AppointmentView(
                appointment.id().toString(),
                appointment.status().name(),
                appointment.customerId().toString(),
                appointment.barberId().toString(),
                appointment.serviceId().toString(),
                appointment.timeSlot().start().toString(),
                appointment.timeSlot().end().toString(),
                appointment.location().toString()
        );
    }
}
