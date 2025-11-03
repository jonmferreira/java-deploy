package com.barbershop.booking.infra.persistence.repository;

import com.barbershop.booking.infra.persistence.entity.ServiceOfferingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ServiceOfferingJpaRepository extends JpaRepository<ServiceOfferingEntity, UUID> {
}
