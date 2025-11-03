package com.barbershop.booking.domain.value;

import java.util.Objects;
import java.util.UUID;

public record BarberId(UUID value) {
    public BarberId {
        Objects.requireNonNull(value, "BarberId cannot be null");
    }

    public static BarberId newId() {
        return new BarberId(UUID.randomUUID());
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
