package com.barbershop.shared.domain;

import java.time.Instant;

public interface DomainEvent {
    Instant occurredOn();
    String type();
}
