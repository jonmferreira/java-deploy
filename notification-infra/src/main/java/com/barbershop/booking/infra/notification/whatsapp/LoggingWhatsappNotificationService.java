package com.barbershop.booking.infra.notification.whatsapp;

import com.barbershop.booking.application.service.AppointmentNotificationService;
import com.barbershop.booking.domain.model.Appointment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class LoggingWhatsappNotificationService implements AppointmentNotificationService {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingWhatsappNotificationService.class);

    @Override
    public void notifyNewAppointment(Appointment appointment, String confirmationLink) {
        LOGGER.info("[WhatsApp] Novo agendamento {} para cliente {} às {}. Link: {}",
                appointment.id(), appointment.customerId(), appointment.timeSlot().start(), confirmationLink);
    }

    @Override
    public void notifyReminder(Appointment appointment) {
        LOGGER.info("[WhatsApp] Lembrete do agendamento {} às {} no local {}",
                appointment.id(), appointment.timeSlot().start(), appointment.location());
    }
}
