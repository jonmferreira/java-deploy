package com.barbershop.booking.infra.persistence.repository;

import com.barbershop.booking.domain.model.Appointment;
import com.barbershop.booking.domain.model.enums.AppointmentStatus;
import com.barbershop.booking.domain.repository.AppointmentRepository;
import com.barbershop.booking.domain.value.AppointmentId;
import com.barbershop.booking.infra.persistence.entity.AppointmentEntity;
import com.barbershop.booking.infra.persistence.mapper.AppointmentMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public class JpaAppointmentRepository implements AppointmentRepository {

    private final AppointmentJpaRepository repository;

    public JpaAppointmentRepository(AppointmentJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Appointment save(Appointment appointment) {
        AppointmentEntity entity = AppointmentMapper.toEntity(appointment);
        AppointmentEntity saved = repository.save(entity);
        return AppointmentMapper.toDomain(saved);
    }

    @Override
    public Optional<Appointment> findById(AppointmentId id) {
        return repository.findById(id.value()).map(AppointmentMapper::toDomain);
    }

    @Override
    public boolean existsConflict(Appointment appointment) {
        return repository.existsConflict(
                appointment.barberId().value(),
                appointment.id().value(),
                appointment.timeSlot().start(),
                appointment.timeSlot().end(),
                AppointmentStatus.CANCELLED
        );
    }

    @Override
    public List<Appointment> findByDate(LocalDate date) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.atTime(LocalTime.MAX);
        return repository.findByDay(start, end).stream()
                .map(AppointmentMapper::toDomain)
                .toList();
    }
}
