package com.abc.customer.onboarding.model.enums;

public enum Gender {
    MALE,
    FEMALE,
    NOT_DECLARED;

    public static Gender findGender(String gender) {
        if (gender.equalsIgnoreCase(MALE.name())) {
            return MALE;
        }
        else if (gender.equalsIgnoreCase(FEMALE.name())) {
            return FEMALE;
        }
        return NOT_DECLARED;
    }
}
