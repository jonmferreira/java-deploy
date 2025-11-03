package com.barbershop.booking.infra.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "attendance_confirmations")
public class AttendanceConfirmationEntity {

    @Id
    private UUID appointmentId;

    @Column(nullable = false)
    private String token;

    @Column(nullable = false)
    private Instant createdAt;

    protected AttendanceConfirmationEntity() {
    }

    public AttendanceConfirmationEntity(UUID appointmentId, String token, Instant createdAt) {
        this.appointmentId = appointmentId;
        this.token = token;
        this.createdAt = createdAt;
    }

    public UUID getAppointmentId() {
        return appointmentId;
    }

    public String getToken() {
        return token;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
