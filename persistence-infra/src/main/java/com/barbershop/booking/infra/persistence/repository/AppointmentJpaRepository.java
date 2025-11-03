package com.barbershop.booking.infra.persistence.repository;

import com.barbershop.booking.domain.model.enums.AppointmentStatus;
import com.barbershop.booking.infra.persistence.entity.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface AppointmentJpaRepository extends JpaRepository<AppointmentEntity, UUID> {

    @Query("select case when count(a) > 0 then true else false end from AppointmentEntity a " +
            "where a.barberId = :barberId and a.id <> :appointmentId and " +
            "((a.startTime < :endTime and a.endTime > :startTime)) and a.status <> :cancelled")
    boolean existsConflict(@Param("barberId") UUID barberId,
                           @Param("appointmentId") UUID appointmentId,
                           @Param("startTime") LocalDateTime startTime,
                           @Param("endTime") LocalDateTime endTime,
                           @Param("cancelled") AppointmentStatus cancelled);

    @Query("select a from AppointmentEntity a where a.startTime between :start and :end")
    List<AppointmentEntity> findByDay(@Param("start") LocalDateTime start,
                                      @Param("end") LocalDateTime end);
}
