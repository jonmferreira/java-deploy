package com.barbershop.booking.infra.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Duration;
import java.util.UUID;

@Entity
@Table(name = "services")
public class ServiceOfferingEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Long durationMinutes;

    protected ServiceOfferingEntity() {
    }

    public ServiceOfferingEntity(UUID id, String name, Duration duration) {
        this.id = id;
        this.name = name;
        this.durationMinutes = duration.toMinutes();
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Duration getDuration() {
        return Duration.ofMinutes(durationMinutes);
    }
}
