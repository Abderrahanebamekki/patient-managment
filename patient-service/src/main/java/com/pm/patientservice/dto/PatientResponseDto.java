package com.pm.patientservice.dto;


import lombok.*;

@Getter // ⬅️ THIS IS THE CRITICAL FIX
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PatientResponseDto {
    private String  id;
    private String name;
    private String email;
    private String address;
    private String dateOfBirth;
}
