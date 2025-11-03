package com.barbershop.booking.domain.model;

import com.barbershop.booking.domain.value.CustomerId;

public record Customer(CustomerId id, String name, String phoneNumber) {
}
