package com.barbershop.booking.application.dto;

import java.util.UUID;

public record ConfirmAttendanceCommand(UUID appointmentId, String token) {
}
