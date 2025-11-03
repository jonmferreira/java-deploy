package com.barbershop.booking.infra.persistence.repository;

import com.barbershop.booking.domain.model.Customer;
import com.barbershop.booking.domain.repository.CustomerRepository;
import com.barbershop.booking.domain.value.CustomerId;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaCustomerRepository implements CustomerRepository {

    private final CustomerJpaRepository repository;

    public JpaCustomerRepository(CustomerJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Customer> findById(CustomerId id) {
        return repository.findById(id.value())
                .map(entity -> new Customer(new CustomerId(entity.getId()), entity.getName(), entity.getPhoneNumber()));
    }
}
