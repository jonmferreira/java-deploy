package com.barbershop.booking.infra.persistence.repository;

import com.barbershop.booking.infra.persistence.entity.BarberEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BarberJpaRepository extends JpaRepository<BarberEntity, UUID> {
}
