package com.barbershop.booking.infra.persistence.repository;

import com.barbershop.booking.infra.persistence.entity.AttendanceConfirmationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AttendanceConfirmationJpaRepository extends JpaRepository<AttendanceConfirmationEntity, UUID> {
}
