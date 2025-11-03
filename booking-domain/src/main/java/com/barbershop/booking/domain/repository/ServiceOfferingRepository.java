package com.barbershop.booking.domain.repository;

import com.barbershop.booking.domain.model.ServiceOffering;
import com.barbershop.booking.domain.value.ServiceId;

import java.util.Optional;

public interface ServiceOfferingRepository {
    Optional<ServiceOffering> findById(ServiceId id);
}
