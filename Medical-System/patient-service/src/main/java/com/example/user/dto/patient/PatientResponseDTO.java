package com.example.user.dto.patient;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class PatientResponseDTO {
    private Long id;
    private String fullName;
    private String address;
    private LocalDate dateOfBirth ;
    private String gender;
    private String phoneNumber;
    private String medicalHistory;
}