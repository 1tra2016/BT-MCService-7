package com.example.user.controller;

import com.example.user.dto.apiresponse.ApiResponse;
import com.example.user.dto.patient.PatientCreateDTO;
import com.example.user.dto.patient.PatientResponseDTO;
import com.example.user.dto.patient.PatientResponseSummaryDTO;
import com.example.user.service.IPatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {
    private final IPatientService patientService;
    @PostMapping()
    public ResponseEntity<ApiResponse<PatientResponseDTO>> createPatient(
            @Valid @RequestBody PatientCreateDTO request
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                201,
                patientService.createPatient(request),
                "Register successfully"
        ));
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<List<PatientResponseDTO>>> getPatients() {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                patientService.getPatients(),
                "8081 Success"
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientResponseDTO>> getPatient(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                patientService.getPatientById(id),
                "8081 Success"
        ));
    }

    @GetMapping("/{id}/summary")
    public ResponseEntity<ApiResponse<PatientResponseSummaryDTO>> getPatientSummary(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                patientService.getPatientSummaryById(id),
                "8081 Success"
        ));
    }

}
