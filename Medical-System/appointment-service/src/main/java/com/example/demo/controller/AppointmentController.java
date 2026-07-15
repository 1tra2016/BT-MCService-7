package com.example.demo.controller;

import com.example.demo.dto.appointment.AppointmentCreateDTO;
import com.example.demo.dto.appointment.AppointmentResponseDTO;
import com.example.demo.dto.response.ApiResponse;
import com.example.demo.service.IAppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/appointments")
@RequiredArgsConstructor
public class AppointmentController {
    private final IAppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<AppointmentResponseDTO>> create(
            @Valid @RequestBody AppointmentCreateDTO request
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                appointmentService.create(request),
                "Success"
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AppointmentResponseDTO>> getById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                appointmentService.getById(id),
                "Success"
        ));
    }
}