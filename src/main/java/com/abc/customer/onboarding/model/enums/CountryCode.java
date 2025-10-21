package com.abc.customer.onboarding.model.enums;

import static com.abc.customer.onboarding.model.Constants.BELGIUM;
import static com.abc.customer.onboarding.model.Constants.DEUTSCHLAND;

public enum CountryCode {
    // only these 3 country added for now, later it can be extended depends on the business-request
    BE,
    NL,
    DE;

    /**
     * If country specified as Belgium or Deutschland, we will set it
     * By default(for Netherlands and any other country than Belgium, Deutschland); it will be NL
     */
    public static CountryCode findCountryCode(String country) {
        if (country.equalsIgnoreCase(DEUTSCHLAND)) {
            return DE;
        }
        else if (country.equalsIgnoreCase(BELGIUM)) {
            return BE;
        }
        return NL;
    }
}
