package com.barbershop.booking.application.service;

import com.barbershop.booking.domain.model.Appointment;

public interface RealtimeAppointmentNotifier {
    void broadcast(Appointment appointment);
}
