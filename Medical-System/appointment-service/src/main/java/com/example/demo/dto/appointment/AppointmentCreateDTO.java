package com.example.demo.dto.appointment;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class AppointmentCreateDTO {

    @NotNull(message = "Mã bệnh nhân không được để trống")
    private Long patientId;

    @NotNull(message = "Mã bác sĩ không được để trống")
    private Long doctorId;

    @NotNull(message = "Thời gian khám không được để trống")
    @Future(message = "Thời gian khám phải ở tương lai")
    private LocalDateTime appointmentDate;

    private String reason;
}