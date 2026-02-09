package com.pm.patientservice.controller;


import com.pm.patientservice.dto.PatientRequestDto;
import com.pm.patientservice.dto.PatientResponseDto;
import com.pm.patientservice.grpc.BillingServiceGrpcClient;
import com.pm.patientservice.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
@Tag(name = "Patient API", description = "Patient API")
public class PatientController {


    private final PatientService patientService;
    private final BillingServiceGrpcClient  billingServiceGrpcClient;

    @GetMapping("/")
    @Operation(summary = "Get All Patients")
    public ResponseEntity<List<PatientResponseDto>> getAllPatients() {
        return ResponseEntity.ok().body(patientService.getAllPatients());
    }

    @PostMapping("/patient")
    @Operation(summary = "Create Patient")
    public ResponseEntity<PatientResponseDto> createPatient(@Valid @RequestBody PatientRequestDto patientRequestDto) {
        PatientResponseDto patientResponseDto = patientService.createPatient(patientRequestDto);
        return ResponseEntity.ok().body(patientResponseDto);
    }

    @GetMapping("/billing")
    public ResponseEntity<?> getBilling() {
        System.out.println("we are here 1");
        return ResponseEntity.ok().body(billingServiceGrpcClient.createAccount().getStatus());
    }


}
