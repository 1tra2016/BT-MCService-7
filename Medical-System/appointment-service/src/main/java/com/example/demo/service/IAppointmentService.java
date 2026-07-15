package com.example.demo.service;

import com.example.demo.dto.appointment.AppointmentCreateDTO;
import com.example.demo.dto.appointment.AppointmentResponseDTO;
import org.springframework.stereotype.Service;

@Service
public interface IAppointmentService {

    AppointmentResponseDTO create(AppointmentCreateDTO request);

    AppointmentResponseDTO getById(Long id);
}