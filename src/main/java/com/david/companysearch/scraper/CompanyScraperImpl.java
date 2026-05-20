package com.david.companysearch.scraper;

import com.david.companysearch.entity.Company;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class CompanyScraperImpl implements CompanyScraper {
    private final DetailsScraper detailsScraper;

    private static final String URL =
            "https://find-and-update.company-information.service.gov.uk/search/companies?q=";

    public CompanyScraperImpl(DetailsScraper detailsScraper) {
        this.detailsScraper = detailsScraper;
    }

    @Override
    public List<Company> scrapeSearch(String query) {
        List<Company> companies = new ArrayList<>();
        Set<String> seen = new HashSet<>();

        int limit = 100;
        int page = 1;

        try {
            while (companies.size() < limit) {

                Document doc = Jsoup.connect(URL + query + "&page=" + page)
                        .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64)")
                        .timeout(10000)
                        .get();

                Elements items = doc.select("#results li.type-company");

                if (items.isEmpty()) {
                    break;
                }

                int beforeSize = companies.size();

                for (Element item : items) {

                    if (companies.size() >= limit) {
                        break;
                    }

                    Element nameEl = item.selectFirst("h3 a.govuk-link");
                    if (nameEl == null) continue;

                    String href = nameEl.attr("href");
                    if (!href.contains("/company/")) continue;

                    String companyNumber = href
                            .replace("/company/", "")
                            .replace("/", "")
                            .trim();

                    if (!seen.add(companyNumber)) continue;

                    Company company = new Company();
                    company.setCompanyNumber(companyNumber);

                    companies.add(company);
                }

                if (companies.size() == beforeSize) {
                    break;
                }

                page++;

                Thread.sleep(500);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Scraping interrupted", e);
        } catch (Exception e) {
            throw new RuntimeException("Scraping failed", e);
        }

        return companies;
    }

    @Override
    public void scrapeDetails(List<Company> companies) {
        for (Company company : companies) {
            try {

                String baseUrl =
                        "https://find-and-update.company-information.service.gov.uk/company/"
                                + company.getCompanyNumber();

                String officersUrl = baseUrl + "/officers";

                String pscUrl = baseUrl + "/persons-with-significant-control";

                Document overviewDoc = Jsoup.connect(baseUrl)
                        .userAgent("Mozilla/5.0")
                        .timeout(10000)
                        .get();

                Document officersDoc = Jsoup.connect(officersUrl)
                        .userAgent("Mozilla/5.0")
                        .timeout(10000)
                        .get();

                Document pscDoc = Jsoup.connect(pscUrl)
                        .userAgent("Mozilla/5.0")
                        .timeout(10000)
                        .get();

                detailsScraper.scrapeOverview(company, overviewDoc);
                detailsScraper.scrapeOfficers(company, officersDoc);
                detailsScraper.scrapePsc(company, pscDoc);

                Thread.sleep(500);

            } catch (Exception e) {
                System.err.println("Failed to scrape company: " + company.getCompanyNumber());
            }
        }
    }
}
