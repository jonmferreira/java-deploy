package com.barbershop.booking.application.service;

import com.barbershop.booking.domain.value.AppointmentId;

public interface AttendanceConfirmationService {
    String issueToken(AppointmentId appointmentId);

    boolean isValidToken(AppointmentId appointmentId, String token);
}
