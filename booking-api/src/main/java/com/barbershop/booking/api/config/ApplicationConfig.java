package com.barbershop.booking.api.config;

import com.barbershop.booking.application.service.AttendanceConfirmationService;
import com.barbershop.booking.application.service.AppointmentNotificationService;
import com.barbershop.booking.application.service.RealtimeAppointmentNotifier;
import com.barbershop.booking.application.usecase.ConfirmAttendanceUseCase;
import com.barbershop.booking.application.usecase.CreateAppointmentUseCase;
import com.barbershop.booking.application.usecase.SendDailyRemindersUseCase;
import com.barbershop.booking.domain.repository.AppointmentRepository;
import com.barbershop.booking.domain.repository.BarberRepository;
import com.barbershop.booking.domain.repository.CustomerRepository;
import com.barbershop.booking.domain.repository.ServiceOfferingRepository;
import com.barbershop.shared.domain.EventPublisher;
import com.barbershop.shared.time.ClockProvider;
import com.barbershop.shared.time.SystemClockProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public ClockProvider clockProvider() {
        return new SystemClockProvider();
    }

    @Bean
    public CreateAppointmentUseCase createAppointmentUseCase(AppointmentRepository appointmentRepository,
                                                             CustomerRepository customerRepository,
                                                             BarberRepository barberRepository,
                                                             ServiceOfferingRepository serviceRepository,
                                                             EventPublisher eventPublisher,
                                                             ClockProvider clockProvider,
                                                             AttendanceConfirmationService confirmationService,
                                                             AppointmentNotificationService notificationService,
                                                             RealtimeAppointmentNotifier realtimeNotifier) {
        return new CreateAppointmentUseCase(appointmentRepository, customerRepository, barberRepository,
                serviceRepository, eventPublisher, clockProvider, confirmationService, notificationService,
                realtimeNotifier);
    }

    @Bean
    public ConfirmAttendanceUseCase confirmAttendanceUseCase(AppointmentRepository appointmentRepository,
                                                             AttendanceConfirmationService confirmationService,
                                                             EventPublisher eventPublisher) {
        return new ConfirmAttendanceUseCase(appointmentRepository, confirmationService, eventPublisher);
    }

    @Bean
    public SendDailyRemindersUseCase sendDailyRemindersUseCase(AppointmentRepository appointmentRepository,
                                                               AppointmentNotificationService notificationService,
                                                               ClockProvider clockProvider) {
        return new SendDailyRemindersUseCase(appointmentRepository, notificationService, clockProvider);
    }
}
