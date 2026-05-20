package com.david.companysearch.mapper;

import com.david.companysearch.dto.PscResponseDTO;
import com.david.companysearch.entity.PersonControl;
import org.springframework.stereotype.Component;

@Component
public class PscMapper {
    public PscResponseDTO toDto(PersonControl psc) {

        PscResponseDTO dto = new PscResponseDTO();

        dto.setName(psc.getName());
        dto.setNatureOfControl(psc.getNatureOfControl());

        return dto;
    }
}
