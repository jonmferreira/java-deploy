package com.barbershop.booking.application.usecase;

import com.barbershop.booking.application.dto.AppointmentView;
import com.barbershop.booking.application.dto.ConfirmAttendanceCommand;
import com.barbershop.booking.application.service.AttendanceConfirmationService;
import com.barbershop.booking.domain.event.AppointmentConfirmed;
import com.barbershop.booking.domain.model.Appointment;
import com.barbershop.booking.domain.repository.AppointmentRepository;
import com.barbershop.booking.domain.value.AppointmentId;
import com.barbershop.shared.domain.EventPublisher;

import java.util.Objects;

public class ConfirmAttendanceUseCase {

    private final AppointmentRepository appointmentRepository;
    private final AttendanceConfirmationService confirmationService;
    private final EventPublisher eventPublisher;

    public ConfirmAttendanceUseCase(AppointmentRepository appointmentRepository,
                                    AttendanceConfirmationService confirmationService,
                                    EventPublisher eventPublisher) {
        this.appointmentRepository = Objects.requireNonNull(appointmentRepository);
        this.confirmationService = Objects.requireNonNull(confirmationService);
        this.eventPublisher = Objects.requireNonNull(eventPublisher);
    }

    public AppointmentView execute(ConfirmAttendanceCommand command) {
        AppointmentId appointmentId = new AppointmentId(command.appointmentId());
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found"));

        if (!confirmationService.isValidToken(appointmentId, command.token())) {
            throw new IllegalArgumentException("Invalid confirmation token");
        }

        appointment.confirm();
        Appointment saved = appointmentRepository.save(appointment);
        eventPublisher.publish(new AppointmentConfirmed(saved));
        return AppointmentView.from(saved);
    }
}
