package com.david.companysearch.parser;

import com.david.companysearch.entity.CompanyStatus;

public class CompanyStatusParser {
    public static CompanyStatus parse(String text) {

        if (text == null) return CompanyStatus.UNKNOWN;

        text = text.toLowerCase().trim();

        if (text.contains("dissolved")) return CompanyStatus.DISSOLVED;
        if (text.contains("incorporated") ||
                (text.contains("active") && !text.contains("inactive"))) {
            return CompanyStatus.ACTIVE;
        }
        if (text.contains("liquidation")) return CompanyStatus.LIQUIDATION;

        return CompanyStatus.UNKNOWN;
    }
}
