package com.barbershop.booking.infra.notification.realtime;

import com.barbershop.booking.application.service.RealtimeAppointmentNotifier;
import com.barbershop.booking.domain.model.Appointment;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class StompRealtimeAppointmentNotifier implements RealtimeAppointmentNotifier {

    private final SimpMessagingTemplate messagingTemplate;

    public StompRealtimeAppointmentNotifier(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    public void broadcast(Appointment appointment) {
        Map<String, Object> payload = Map.of(
                "id", appointment.id().toString(),
                "customerId", appointment.customerId().toString(),
                "barberId", appointment.barberId().toString(),
                "serviceId", appointment.serviceId().toString(),
                "status", appointment.status().name(),
                "start", appointment.timeSlot().start().toString(),
                "end", appointment.timeSlot().end().toString(),
                "location", appointment.location().toString()
        );
        messagingTemplate.convertAndSend("/topic/appointments", payload);
    }
}
