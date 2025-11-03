package com.barbershop.shared.time;

import java.time.Clock;

public class SystemClockProvider implements ClockProvider {

    @Override
    public Clock clock() {
        return Clock.systemDefaultZone();
    }
}
