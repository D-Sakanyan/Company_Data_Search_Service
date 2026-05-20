package com.david.companysearch.scraper;

import com.david.companysearch.entity.Company;
import com.david.companysearch.entity.Officer;
import com.david.companysearch.entity.PersonControl;
import com.david.companysearch.parser.CompanyStatusParser;
import com.david.companysearch.parser.CompanyTypeParser;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class DetailsScraperImpl implements DetailsScraper {

    @Override
    public void scrapeOverview(Company company, Document doc) {
        try {

            Element nameEl = doc.selectFirst(
                    "#content-container .company-header h1"
            );

            if (nameEl != null) {
                String currentName = nameEl.text().trim();
                company.setName(currentName);

                List<String> names = new ArrayList<>();
                names.add(currentName);
            }

            Element addressEl = doc.selectFirst(
                    "dd.text.data"
            );

            if (addressEl != null) {
                company.setAddress(addressEl.text().trim());
            }

            Element statusEl = doc.selectFirst("#company-status");

            if (statusEl != null) {
                company.setStatus(
                        CompanyStatusParser.parse(statusEl.text().trim())
                );
            }

            if (company.getName() != null) {
                company.setType(
                        CompanyTypeParser.parse(company.getName())
                );
            }

            Element incEl = doc.selectFirst("#company-creation-date");

            if (incEl != null && !incEl.text().isBlank()) {

                company.setIncorporationDate(
                        LocalDate.parse(
                                incEl.text().trim(),
                                DateTimeFormatter.ofPattern("d MMMM yyyy")
                        )
                );
            }

            Element disEl = doc.selectFirst("#cessation-date");

            if (disEl != null && !disEl.text().isBlank()) {

                company.setDissolutionDate(
                        LocalDate.parse(
                                disEl.text().trim(),
                                DateTimeFormatter.ofPattern("d MMMM yyyy")
                        )
                );

            }
        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed companies scrape: " + company.getCompanyNumber(), e
            );
        }
    }

    @Override
    public void scrapeOfficers(Company company, Document doc) {
        try {
            List<Officer> officers = new ArrayList<>();

            Elements blocks =
                    doc.select("div.appointments-list > div[class^=appointment-]");

            for (Element block : blocks) {
                Officer officer = new Officer();

                Element nameEl =
                        block.selectFirst("span[id^=officer-name] a");

                if (nameEl != null) {
                    officer.setName(nameEl.text().trim());
                }

                Element roleEl =
                        block.selectFirst("dd[id^=officer-role]");

                if (roleEl != null) {
                    officer.setRole(roleEl.text().trim());
                }

                Element dateEl =
                        block.selectFirst("dd[id^=officer-appointed-on]");

                if (dateEl != null && !dateEl.text().isBlank()) {

                    officer.setAppointedOn(
                            LocalDate.parse(
                                    dateEl.text().trim(),
                                    DateTimeFormatter.ofPattern("d MMMM yyyy")
                            )
                    );
                }

                officer.setCompany(company);
                officers.add(officer);
            }

            company.setOfficers(officers);

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed officers scrape: " + company.getCompanyNumber(), e
            );
        }
    }

    @Override
    public void scrapePsc(Company company, Document doc) {
        try {
            List<PersonControl> pscList = new ArrayList<>();

            Elements blocks = doc.select("span[id^=psc-name-]");

            for (Element nameEl : blocks) {

                String index = nameEl.id().replace("psc-name-", "");

                PersonControl psc = new PersonControl();
                psc.setName(nameEl.text().trim());

                Element nocEl = doc.selectFirst("dd[id^=psc-noc-" + index + "]");
                if (nocEl != null) {
                    psc.setNatureOfControl(nocEl.text().trim());
                }
                psc.setCompany(company);
                pscList.add(psc);
            }

            company.setPscList(pscList);

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed psc scrape: " + company.getCompanyNumber(), e
            );
        }
    }
}
