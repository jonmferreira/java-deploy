package com.barbershop.booking.application.usecase;

import com.barbershop.booking.application.service.AppointmentNotificationService;
import com.barbershop.booking.domain.model.Appointment;
import com.barbershop.booking.domain.repository.AppointmentRepository;
import com.barbershop.shared.time.ClockProvider;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class SendDailyRemindersUseCase {

    private final AppointmentRepository appointmentRepository;
    private final AppointmentNotificationService notificationService;
    private final ClockProvider clockProvider;

    public SendDailyRemindersUseCase(AppointmentRepository appointmentRepository,
                                     AppointmentNotificationService notificationService,
                                     ClockProvider clockProvider) {
        this.appointmentRepository = Objects.requireNonNull(appointmentRepository);
        this.notificationService = Objects.requireNonNull(notificationService);
        this.clockProvider = Objects.requireNonNull(clockProvider);
    }

    public void execute() {
        LocalDate today = LocalDate.now(clockProvider.clock());
        List<Appointment> appointments = appointmentRepository.findByDate(today);
        appointments.forEach(notificationService::notifyReminder);
    }
}
