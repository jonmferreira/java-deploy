package com.barbershop.shared.domain;

public interface EventPublisher {
    void publish(DomainEvent event);
}
