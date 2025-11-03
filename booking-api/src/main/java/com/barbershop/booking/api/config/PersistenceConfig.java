package com.barbershop.booking.api.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EntityScan("com.barbershop.booking.infra.persistence.entity")
@EnableJpaRepositories(basePackages = "com.barbershop.booking.infra.persistence.repository")
public class PersistenceConfig {
}
