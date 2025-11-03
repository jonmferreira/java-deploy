package com.barbershop.booking.domain.repository;

import com.barbershop.booking.domain.model.Customer;
import com.barbershop.booking.domain.value.CustomerId;

import java.util.Optional;

public interface CustomerRepository {
    Optional<Customer> findById(CustomerId id);
}
