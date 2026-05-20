package com.david.companysearch.service;

import com.david.companysearch.dto.CompanyResponseDTO;

import java.util.List;

public interface CompanyService {
    List<CompanyResponseDTO> search(String query);
}
