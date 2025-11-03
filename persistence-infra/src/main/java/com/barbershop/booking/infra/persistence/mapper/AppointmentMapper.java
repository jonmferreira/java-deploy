package com.barbershop.booking.infra.persistence.mapper;

import com.barbershop.booking.domain.model.Appointment;
import com.barbershop.booking.domain.value.AppointmentId;
import com.barbershop.booking.domain.value.BarberId;
import com.barbershop.booking.domain.value.CustomerId;
import com.barbershop.booking.domain.value.Location;
import com.barbershop.booking.domain.value.ServiceId;
import com.barbershop.booking.domain.value.TimeSlot;
import com.barbershop.booking.infra.persistence.entity.AppointmentEntity;

public final class AppointmentMapper {

    private AppointmentMapper() {
    }

    public static AppointmentEntity toEntity(Appointment appointment) {
        return new AppointmentEntity(
                appointment.id().value(),
                appointment.customerId().value(),
                appointment.barberId().value(),
                appointment.serviceId().value(),
                appointment.timeSlot().start(),
                appointment.timeSlot().end(),
                appointment.location().toString(),
                appointment.status(),
                appointment.createdAt()
        );
    }

    public static Appointment toDomain(AppointmentEntity entity) {
        return Appointment.restore(
                new AppointmentId(entity.getId()),
                new CustomerId(entity.getCustomerId()),
                new BarberId(entity.getBarberId()),
                new ServiceId(entity.getServiceId()),
                new TimeSlot(entity.getStartTime(), entity.getEndTime()),
                new Location(entity.getLocation()),
                entity.getStatus(),
                entity.getCreatedAt()
        );
    }
}
