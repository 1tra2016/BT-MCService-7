package com.example.user.service;

import com.example.user.dto.patient.PatientCreateDTO;
import com.example.user.dto.patient.PatientResponseDTO;
import com.example.user.dto.patient.PatientResponseSummaryDTO;

import java.util.List;

public interface IPatientService {
    List<PatientResponseDTO> getPatients();
    PatientResponseDTO createPatient(PatientCreateDTO request);
    PatientResponseDTO getPatientById(Long id);
    PatientResponseSummaryDTO getPatientSummaryById(Long id);
}
