package com.example.demo.service;

import com.example.demo.dto.doctor.DoctorSummaryDTO;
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
public class DoctorClient {

    private final RestTemplate restTemplate;

    public DoctorSummaryDTO getDoctor(Long doctorId) {

        String url = "http://DOCTOR-SERVICE/api/v1/doctors/" + doctorId + "/summary";

        try {
            ResponseEntity<ApiResponse<DoctorSummaryDTO>> response =
                    restTemplate.exchange(
                            url,
                            HttpMethod.GET,
                            null,
                            new ParameterizedTypeReference<ApiResponse<DoctorSummaryDTO>>() {}
                    );

            return response.getBody().getData();

        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException("Doctor not found");
        } catch (ResourceAccessException ex) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "DOCTOR-SERVICE hiện không khả dụng",
                    ex
            );
        }
    }
}
