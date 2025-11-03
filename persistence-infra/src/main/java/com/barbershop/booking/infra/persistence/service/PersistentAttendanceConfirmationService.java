package com.barbershop.booking.infra.persistence.service;

import com.barbershop.booking.application.service.AttendanceConfirmationService;
import com.barbershop.booking.domain.value.AppointmentId;
import com.barbershop.booking.infra.persistence.entity.AttendanceConfirmationEntity;
import com.barbershop.booking.infra.persistence.repository.AttendanceConfirmationJpaRepository;
import com.barbershop.shared.time.ClockProvider;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class PersistentAttendanceConfirmationService implements AttendanceConfirmationService {

    private final AttendanceConfirmationJpaRepository repository;
    private final ClockProvider clockProvider;

    public PersistentAttendanceConfirmationService(AttendanceConfirmationJpaRepository repository,
                                                    ClockProvider clockProvider) {
        this.repository = repository;
        this.clockProvider = clockProvider;
    }

    @Override
    public String issueToken(AppointmentId appointmentId) {
        String token = UUID.randomUUID().toString();
        AttendanceConfirmationEntity entity = new AttendanceConfirmationEntity(
                appointmentId.value(),
                token,
                Instant.now(clockProvider.clock())
        );
        repository.save(entity);
        return token;
    }

    @Override
    public boolean isValidToken(AppointmentId appointmentId, String token) {
        return repository.findById(appointmentId.value())
                .map(AttendanceConfirmationEntity::getToken)
                .filter(existing -> existing.equals(token))
                .isPresent();
    }
}
