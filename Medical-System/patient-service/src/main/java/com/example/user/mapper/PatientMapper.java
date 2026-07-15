package com.example.user.mapper;

import com.example.user.dto.patient.PatientCreateDTO;
import com.example.user.dto.patient.PatientResponseDTO;
import com.example.user.dto.patient.PatientResponseSummaryDTO;
import com.example.user.entity.Patient;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PatientMapper {
    Patient toEntity(PatientCreateDTO dto);
    PatientResponseDTO toResponse(Patient patient);
    PatientResponseSummaryDTO toResponseSummary(Patient patient);
}