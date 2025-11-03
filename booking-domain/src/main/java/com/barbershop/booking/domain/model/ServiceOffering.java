package com.barbershop.booking.domain.model;

import com.barbershop.booking.domain.value.ServiceId;

import java.time.Duration;

public record ServiceOffering(ServiceId id, String name, Duration duration) {
}
