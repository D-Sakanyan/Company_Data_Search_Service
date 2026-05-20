package com.david.companysearch.dto;

import com.david.companysearch.entity.CompanyStatus;
import com.david.companysearch.entity.CompanyType;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CompanyResponseDTO {
    private Long id;
    private String companyNumber;
    private String name;
    private CompanyType type;
    private CompanyStatus status;

    private LocalDate incorporationDate;
    private LocalDate dissolutionDate;

    private String address;

    private List<OfficerResponseDTO> officers;
    private List<PscResponseDTO> psc;
}
