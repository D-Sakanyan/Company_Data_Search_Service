package com.david.companysearch.mapper;

import com.david.companysearch.dto.OfficerResponseDTO;
import com.david.companysearch.entity.Officer;
import org.springframework.stereotype.Component;

@Component
public class OfficerMapper {

    public OfficerResponseDTO toDto(Officer officer) {
        OfficerResponseDTO dto = new OfficerResponseDTO();

        dto.setName(officer.getName());
        dto.setRole(officer.getRole());
        dto.setAppointmentDate(officer.getAppointedOn());

        return dto;
    }
}
