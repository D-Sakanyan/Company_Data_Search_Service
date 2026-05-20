package com.david.companysearch.parser;

import com.david.companysearch.entity.CompanyType;

public class CompanyTypeParser {

    public static CompanyType parse(String name) {
        if (name == null) return CompanyType.OTHER;

        String upper = name.toUpperCase().trim();

        if (upper.endsWith(" LIMITED")) {
            return CompanyType.LIMITED;
        }

        if (upper.endsWith(" LTD")) {
            return CompanyType.LTD;
        }

        if (upper.endsWith(" LLP")) {
            return CompanyType.LLP;
        }

        return CompanyType.OTHER;
    }
}
