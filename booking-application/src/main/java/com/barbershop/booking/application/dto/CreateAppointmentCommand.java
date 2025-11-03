package com.barbershop.booking.application.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record CreateAppointmentCommand(
        UUID customerId,
        UUID barberId,
        UUID serviceId,
        LocalDateTime start,
        LocalDateTime end,
        String locationDescription
) {
}
