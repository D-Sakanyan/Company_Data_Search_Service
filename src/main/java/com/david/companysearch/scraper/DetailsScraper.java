package com.david.companysearch.scraper;

import com.david.companysearch.entity.Company;
import org.jsoup.nodes.Document;

public interface DetailsScraper {
    void scrapeOverview(Company company, Document doc);
    void scrapeOfficers(Company company, Document doc);
    void scrapePsc(Company company, Document doc);
}
