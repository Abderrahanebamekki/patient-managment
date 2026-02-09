package com.pm.patientservice.mapper;

import com.pm.patientservice.dto.PatientRequestDto;
import com.pm.patientservice.dto.PatientResponseDto;
import com.pm.patientservice.model.Patient;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

public class PatientMapper {

    public static PatientResponseDto toDto(Patient patient) {
        return PatientResponseDto.builder()
                .id(patient.getId().toString())
                .name(patient.getName())
                .email(patient.getEmail())
                .address(patient.getAddress())
                .dateOfBirth(patient.getDateOfBirth().toString())
        .build();
    }

    public static Patient toModel(PatientRequestDto patientRequestDto) {
        return Patient.builder()
                .name(patientRequestDto.getName())
                .address(patientRequestDto.getAddress())
                .email(patientRequestDto.getEmail())
                .dateOfBirth(LocalDate.parse(patientRequestDto.getDateOfBirth()))
                .registrationDate(LocalDate.parse(patientRequestDto.getRegisteredDate()))
                .build();
    }
}
