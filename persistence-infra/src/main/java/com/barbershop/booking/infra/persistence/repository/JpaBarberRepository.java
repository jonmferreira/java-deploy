package com.barbershop.booking.infra.persistence.repository;

import com.barbershop.booking.domain.model.Barber;
import com.barbershop.booking.domain.repository.BarberRepository;
import com.barbershop.booking.domain.value.BarberId;
import com.barbershop.booking.domain.value.Location;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaBarberRepository implements BarberRepository {

    private final BarberJpaRepository repository;

    public JpaBarberRepository(BarberJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Barber> findById(BarberId id) {
        return repository.findById(id.value())
                .map(entity -> new Barber(new BarberId(entity.getId()), entity.getName(), new Location(entity.getLocation())));
    }
}
