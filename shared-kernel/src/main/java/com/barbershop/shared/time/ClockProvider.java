package com.barbershop.shared.time;

import java.time.Clock;

public interface ClockProvider {
    Clock clock();
}
