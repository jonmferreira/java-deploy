package com.barbershop.booking.domain.model;

import com.barbershop.booking.domain.value.BarberId;
import com.barbershop.booking.domain.value.Location;

public record Barber(BarberId id, String name, Location location) {
}
