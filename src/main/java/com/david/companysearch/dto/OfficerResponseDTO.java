package com.david.companysearch.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OfficerResponseDTO {
    private String name;
    private String role;
    private LocalDate appointmentDate;
}
