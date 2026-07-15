package com.example.demo.service;

import com.example.demo.dto.patient.PatientSummaryDTO;
import com.example.demo.dto.response.ApiResponse;
import com.example.demo.exception.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class PatientClient {

    private final RestTemplate restTemplate;

    public PatientSummaryDTO getPatient(Long patientId) {

        String url = "http://PATIENT-SERVICE/api/v1/patients/" + patientId + "/summary";

        try {
            ResponseEntity<ApiResponse<PatientSummaryDTO>> response =
                    restTemplate.exchange(
                            url,
                            HttpMethod.GET,
                            null,
                            new ParameterizedTypeReference<ApiResponse<PatientSummaryDTO>>() {}
                    );

            return response.getBody().getData();

        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException("Doctor not found");
        } catch (ResourceAccessException ex) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "PATIENT-SERVICE hiện không khả dụng",
                    ex
            );
        }
    }
}