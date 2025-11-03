package com.barbershop.booking.infra.persistence.repository;

import com.barbershop.booking.domain.model.ServiceOffering;
import com.barbershop.booking.domain.repository.ServiceOfferingRepository;
import com.barbershop.booking.domain.value.ServiceId;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaServiceOfferingRepository implements ServiceOfferingRepository {

    private final ServiceOfferingJpaRepository repository;

    public JpaServiceOfferingRepository(ServiceOfferingJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<ServiceOffering> findById(ServiceId id) {
        return repository.findById(id.value())
                .map(entity -> new ServiceOffering(new ServiceId(entity.getId()), entity.getName(), entity.getDuration()));
    }
}
