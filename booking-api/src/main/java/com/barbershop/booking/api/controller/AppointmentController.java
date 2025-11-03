package com.barbershop.booking.api.controller;

import com.barbershop.booking.application.dto.AppointmentView;
import com.barbershop.booking.application.dto.ConfirmAttendanceCommand;
import com.barbershop.booking.application.dto.CreateAppointmentCommand;
import com.barbershop.booking.application.usecase.ConfirmAttendanceUseCase;
import com.barbershop.booking.application.usecase.CreateAppointmentUseCase;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final CreateAppointmentUseCase createAppointmentUseCase;
    private final ConfirmAttendanceUseCase confirmAttendanceUseCase;

    public AppointmentController(CreateAppointmentUseCase createAppointmentUseCase,
                                 ConfirmAttendanceUseCase confirmAttendanceUseCase) {
        this.createAppointmentUseCase = createAppointmentUseCase;
        this.confirmAttendanceUseCase = confirmAttendanceUseCase;
    }

    @PostMapping
    public ResponseEntity<AppointmentView> create(@Valid @RequestBody CreateAppointmentRequest request) {
        CreateAppointmentCommand command = new CreateAppointmentCommand(
                request.customerId(),
                request.barberId(),
                request.serviceId(),
                request.start(),
                request.end(),
                request.location()
        );
        AppointmentView view = createAppointmentUseCase.execute(command);
        return ResponseEntity.ok(view);
    }

    @PostMapping("/{id}/confirm")
    public ResponseEntity<AppointmentView> confirm(@PathVariable("id") UUID id,
                                                   @RequestParam("token") String token) {
        AppointmentView view = confirmAttendanceUseCase.execute(new ConfirmAttendanceCommand(id, token));
        return ResponseEntity.ok(view);
    }

    public record CreateAppointmentRequest(@NotNull UUID customerId,
                                           @NotNull UUID barberId,
                                           @NotNull UUID serviceId,
                                           @NotNull LocalDateTime start,
                                           @NotNull LocalDateTime end,
                                           @NotBlank String location) {
    }
}
