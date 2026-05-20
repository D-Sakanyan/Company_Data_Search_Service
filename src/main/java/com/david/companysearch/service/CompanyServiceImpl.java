package com.david.companysearch.service;

import com.david.companysearch.dto.CompanyResponseDTO;
import com.david.companysearch.entity.Company;
import com.david.companysearch.mapper.CompanyMapper;
import com.david.companysearch.repository.CompanyRepository;
import com.david.companysearch.scraper.CompanyScraperImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {
    private final CompanyRepository companyRepository;
    private final CompanyScraperImpl companyScraper;
    private final CompanyMapper companyMapper;

    @Override
    public List<CompanyResponseDTO> search(String query) {

        List<Company> cached = companyRepository.findByNameContainingIgnoreCase(query);

        LocalDateTime cutOff = LocalDateTime.now().minusHours(24);

        boolean fresh = !cached.isEmpty() &&
                cached.stream().allMatch(c ->
                        c.getLastUpdated() != null &&
                                c.getLastUpdated().isAfter(cutOff)
                );

        if (fresh) {
            return cached.stream()
                    .map(companyMapper::toDto)
                    .toList();
        }

        List<Company> companies = companyScraper.scrapeSearch(query);

        companyScraper.scrapeDetails(companies);

        companies.forEach(company -> {
            company.setLastUpdated(LocalDateTime.now());
        });

        companyRepository.saveAll(companies);

        return companies.stream()
                .map(companyMapper::toDto)
                .toList();
    }
}
