package com.barbershop.booking.domain.value;

import java.util.Objects;

public record Location(String description) {
    public Location {
        Objects.requireNonNull(description, "description");
    }

    @Override
    public String toString() {
        return description;
    }
}
