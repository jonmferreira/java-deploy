package com.barbershop.booking.domain.value;

import java.util.Objects;
import java.util.UUID;

public record ServiceId(UUID value) {
    public ServiceId {
        Objects.requireNonNull(value, "ServiceId cannot be null");
    }

    public static ServiceId newId() {
        return new ServiceId(UUID.randomUUID());
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
