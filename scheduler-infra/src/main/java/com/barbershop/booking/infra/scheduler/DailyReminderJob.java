package com.barbershop.booking.infra.scheduler;

import com.barbershop.booking.application.usecase.SendDailyRemindersUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DailyReminderJob {

    private static final Logger LOGGER = LoggerFactory.getLogger(DailyReminderJob.class);
    private final SendDailyRemindersUseCase useCase;

    public DailyReminderJob(SendDailyRemindersUseCase useCase) {
        this.useCase = useCase;
    }

    @Scheduled(cron = "0 0 8 * * *")
    public void run() {
        LOGGER.info("Executing daily reminder job");
        useCase.execute();
    }
}
