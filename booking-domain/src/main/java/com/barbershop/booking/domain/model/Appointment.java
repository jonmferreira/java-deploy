package com.barbershop.booking.domain.model;

import com.barbershop.booking.domain.model.enums.AppointmentStatus;
import com.barbershop.booking.domain.value.AppointmentId;
import com.barbershop.booking.domain.value.BarberId;
import com.barbershop.booking.domain.value.CustomerId;
import com.barbershop.booking.domain.value.Location;
import com.barbershop.booking.domain.value.ServiceId;
import com.barbershop.booking.domain.value.TimeSlot;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

public class Appointment {
    private final AppointmentId id;
    private final CustomerId customerId;
    private final BarberId barberId;
    private final ServiceId serviceId;
    private final TimeSlot timeSlot;
    private final Location location;
    private AppointmentStatus status;
    private final Instant createdAt;

    private Appointment(AppointmentId id,
                       CustomerId customerId,
                       BarberId barberId,
                       ServiceId serviceId,
                       TimeSlot timeSlot,
                       Location location,
                       AppointmentStatus status,
                       Instant createdAt) {
        this.id = Objects.requireNonNull(id);
        this.customerId = Objects.requireNonNull(customerId);
        this.barberId = Objects.requireNonNull(barberId);
        this.serviceId = Objects.requireNonNull(serviceId);
        this.timeSlot = Objects.requireNonNull(timeSlot);
        this.location = Objects.requireNonNull(location);
        this.status = Objects.requireNonNull(status);
        this.createdAt = Objects.requireNonNull(createdAt);
    }

    public static Appointment schedule(CustomerId customerId,
                                       BarberId barberId,
                                       ServiceId serviceId,
                                       TimeSlot timeSlot,
                                       Location location,
                                       Instant createdAt) {
        return new Appointment(AppointmentId.newId(), customerId, barberId, serviceId, timeSlot, location,
                AppointmentStatus.SCHEDULED, createdAt);
    }

    public static Appointment restore(AppointmentId id,
                                      CustomerId customerId,
                                      BarberId barberId,
                                      ServiceId serviceId,
                                      TimeSlot timeSlot,
                                      Location location,
                                      AppointmentStatus status,
                                      Instant createdAt) {
        return new Appointment(id, customerId, barberId, serviceId, timeSlot, location, status, createdAt);
    }

    public void confirm() {
        if (status == AppointmentStatus.CANCELLED) {
            throw new IllegalStateException("Cannot confirm a cancelled appointment");
        }
        this.status = AppointmentStatus.CONFIRMED;
    }

    public void cancel() {
        this.status = AppointmentStatus.CANCELLED;
    }

    public boolean occursOn(LocalDate date) {
        return timeSlot.start().toLocalDate().equals(date);
    }

    public AppointmentId id() {
        return id;
    }

    public CustomerId customerId() {
        return customerId;
    }

    public BarberId barberId() {
        return barberId;
    }

    public ServiceId serviceId() {
        return serviceId;
    }

    public TimeSlot timeSlot() {
        return timeSlot;
    }

    public Location location() {
        return location;
    }

    public AppointmentStatus status() {
        return status;
    }

    public Instant createdAt() {
        return createdAt;
    }
}
