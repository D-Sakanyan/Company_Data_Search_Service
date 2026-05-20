package com.david.companysearch.controller;

import com.david.companysearch.dto.CompanyResponseDTO;
import com.david.companysearch.service.CompanyServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
public class CompanyController {
    private final CompanyServiceImpl companyService;

    @GetMapping("/search")
    public List<CompanyResponseDTO> search(@RequestParam String query) {
        return companyService.search(query);
    }
}
