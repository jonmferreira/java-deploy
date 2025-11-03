package com.barbershop.booking.application.usecase;

import com.barbershop.booking.application.dto.AppointmentView;
import com.barbershop.booking.application.dto.CreateAppointmentCommand;
import com.barbershop.booking.application.service.AttendanceConfirmationService;
import com.barbershop.booking.application.service.AppointmentNotificationService;
import com.barbershop.booking.application.service.RealtimeAppointmentNotifier;
import com.barbershop.booking.domain.event.AppointmentCreated;
import com.barbershop.booking.domain.model.Appointment;
import com.barbershop.booking.domain.model.Barber;
import com.barbershop.booking.domain.model.Customer;
import com.barbershop.booking.domain.model.ServiceOffering;
import com.barbershop.booking.domain.repository.AppointmentRepository;
import com.barbershop.booking.domain.repository.BarberRepository;
import com.barbershop.booking.domain.repository.CustomerRepository;
import com.barbershop.booking.domain.repository.ServiceOfferingRepository;
import com.barbershop.booking.domain.value.BarberId;
import com.barbershop.booking.domain.value.CustomerId;
import com.barbershop.booking.domain.value.Location;
import com.barbershop.booking.domain.value.ServiceId;
import com.barbershop.booking.domain.value.TimeSlot;
import com.barbershop.shared.domain.EventPublisher;
import com.barbershop.shared.time.ClockProvider;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class CreateAppointmentUseCase {

    private final AppointmentRepository appointmentRepository;
    private final CustomerRepository customerRepository;
    private final BarberRepository barberRepository;
    private final ServiceOfferingRepository serviceRepository;
    private final EventPublisher eventPublisher;
    private final ClockProvider clockProvider;
    private final AttendanceConfirmationService confirmationService;
    private final AppointmentNotificationService notificationService;
    private final RealtimeAppointmentNotifier realtimeNotifier;

    public CreateAppointmentUseCase(AppointmentRepository appointmentRepository,
                                    CustomerRepository customerRepository,
                                    BarberRepository barberRepository,
                                    ServiceOfferingRepository serviceRepository,
                                    EventPublisher eventPublisher,
                                    ClockProvider clockProvider,
                                    AttendanceConfirmationService confirmationService,
                                    AppointmentNotificationService notificationService,
                                    RealtimeAppointmentNotifier realtimeNotifier) {
        this.appointmentRepository = Objects.requireNonNull(appointmentRepository);
        this.customerRepository = Objects.requireNonNull(customerRepository);
        this.barberRepository = Objects.requireNonNull(barberRepository);
        this.serviceRepository = Objects.requireNonNull(serviceRepository);
        this.eventPublisher = Objects.requireNonNull(eventPublisher);
        this.clockProvider = Objects.requireNonNull(clockProvider);
        this.confirmationService = Objects.requireNonNull(confirmationService);
        this.notificationService = Objects.requireNonNull(notificationService);
        this.realtimeNotifier = Objects.requireNonNull(realtimeNotifier);
    }

    public AppointmentView execute(CreateAppointmentCommand command) {
        Customer customer = customerRepository.findById(new CustomerId(command.customerId()))
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
        Barber barber = barberRepository.findById(new BarberId(command.barberId()))
                .orElseThrow(() -> new IllegalArgumentException("Barber not found"));
        ServiceOffering service = serviceRepository.findById(new ServiceId(command.serviceId()))
                .orElseThrow(() -> new IllegalArgumentException("Service not found"));

        TimeSlot slot = new TimeSlot(command.start(), command.end());
        if (!slot.duration().equals(service.duration())) {
            throw new IllegalArgumentException("Time slot duration must match service duration");
        }
        Location location = new Location(command.locationDescription());

        Appointment appointment = Appointment.schedule(customer.id(), barber.id(), service.id(), slot, location,
                Instant.now(clockProvider.clock()));

        if (appointmentRepository.existsConflict(appointment)) {
            throw new IllegalStateException("Appointment conflicts with an existing booking");
        }

        Appointment saved = appointmentRepository.save(appointment);

        eventPublisher.publish(new AppointmentCreated(saved));

        String token = confirmationService.issueToken(saved.id());
        String confirmationLink = buildConfirmationLink(saved.id().value(), token);
        notificationService.notifyNewAppointment(saved, confirmationLink);
        realtimeNotifier.broadcast(saved);

        return AppointmentView.from(saved);
    }

    private String buildConfirmationLink(UUID appointmentId, String token) {
        return "/appointments/" + appointmentId + "/confirm?token=" + token;
    }
}
