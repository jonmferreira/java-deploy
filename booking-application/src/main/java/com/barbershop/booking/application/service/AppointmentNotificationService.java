package com.barbershop.booking.application.service;

import com.barbershop.booking.domain.model.Appointment;

public interface AppointmentNotificationService {
    void notifyNewAppointment(Appointment appointment, String confirmationLink);

    void notifyReminder(Appointment appointment);
}
