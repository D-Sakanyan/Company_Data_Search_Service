package com.david.companysearch.mapper;

import com.david.companysearch.dto.CompanyResponseDTO;
import com.david.companysearch.dto.OfficerResponseDTO;
import com.david.companysearch.dto.PscResponseDTO;
import com.david.companysearch.entity.Company;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CompanyMapper {
    private final OfficerMapper officerMapper;
    private final PscMapper pscMapper;

    public CompanyResponseDTO toDto(Company company) {
        CompanyResponseDTO dto = new CompanyResponseDTO();

        dto.setId(company.getId());
        dto.setName(company.getName());
        dto.setCompanyNumber(company.getCompanyNumber());
        dto.setType(company.getType());
        dto.setStatus(company.getStatus());
        dto.setIncorporationDate(company.getIncorporationDate());
        dto.setDissolutionDate(company.getDissolutionDate());
        dto.setAddress(company.getAddress());

        if (company.getOfficers() != null) {
            List<OfficerResponseDTO> officers =
                    company.getOfficers()
                            .stream()
                            .map(officerMapper::toDto)
                            .toList();

            dto.setOfficers(officers);
        }

        if (company.getPscList() != null) {
            List<PscResponseDTO> persons =
                    company.getPscList()
                            .stream()
                            .map(pscMapper::toDto)
                            .toList();
            dto.setPsc(persons);
        }
        return dto;
    }
}
