package com.example.demo.service.impl;

import com.example.demo.dto.appointment.AppointmentCreateDTO;
import com.example.demo.dto.appointment.AppointmentResponseDTO;
import com.example.demo.dto.patient.PatientSummaryDTO;
import com.example.demo.entity.Appointment;
import com.example.demo.exception.exceptions.ResourceNotFoundException;
import com.example.demo.mapper.AppointmentMapper;
import com.example.demo.repository.AppointmentRepository;
import com.example.demo.service.DoctorClient;
import com.example.demo.service.IAppointmentService;
import com.example.demo.service.PatientClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements IAppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientClient patientClient;
    private final DoctorClient doctorClient;
    private final AppointmentMapper appointmentMapper;

    @Override
    public AppointmentResponseDTO create(AppointmentCreateDTO dto) {

        // Kiểm tra bệnh nhân tồn tại
        patientClient.getPatient(dto.getPatientId());

        // Kiểm tra bác sĩ tồn tại
        doctorClient.getDoctor(dto.getDoctorId());

        Appointment appointment = appointmentMapper.toEntity(dto);
        appointment.setStatus("PENDING");

        return appointmentMapper.toResponse(
                appointmentRepository.save(appointment)
        );
    }

    @Override
    public AppointmentResponseDTO getById(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));

        return appointmentMapper.toResponse(appointment);
    }
}
