package com.example.user.service.impl;

import com.example.user.dto.patient.PatientCreateDTO;
import com.example.user.dto.patient.PatientResponseDTO;
import com.example.user.dto.patient.PatientResponseSummaryDTO;
import com.example.user.entity.Patient;
import com.example.user.exception.exceptions.ResourceNotFoundException;
import com.example.user.mapper.PatientMapper;
import com.example.user.repository.PatientRepository;
import com.example.user.service.IPatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PatientServiceImpl implements IPatientService {
    private final PatientMapper patientMapper;
    private final PatientRepository patientRepository;

    @Override
    public List<PatientResponseDTO> getPatients(){
        return patientRepository.findAll()
                .stream()
                .map(patientMapper::toResponse)
                .toList();
    }

    @Override
    public PatientResponseDTO createPatient(PatientCreateDTO request) {
        Patient patient = patientMapper.toEntity(request);
        patient = patientRepository.save(patient);
        return patientMapper.toResponse(patient);
    }

    @Override
    public PatientResponseDTO getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
        return patientMapper.toResponse(patient);
    }

    @Override
    public PatientResponseSummaryDTO getPatientSummaryById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
        return patientMapper.toResponseSummary(patient);
    }


}
