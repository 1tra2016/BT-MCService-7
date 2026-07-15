package com.example.demo.mapper;

import com.example.demo.dto.appointment.AppointmentCreateDTO;
import com.example.demo.dto.appointment.AppointmentResponseDTO;
import com.example.demo.entity.Appointment;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface AppointmentMapper {
    Appointment toEntity(AppointmentCreateDTO dto);
    AppointmentResponseDTO toResponse(Appointment appointment);
}