package com.david.companysearch.scraper;

import com.david.companysearch.entity.Company;

import java.util.List;

public interface CompanyScraper {
    List<Company> scrapeSearch(String query);

    void scrapeDetails(List<Company> companies);
}
