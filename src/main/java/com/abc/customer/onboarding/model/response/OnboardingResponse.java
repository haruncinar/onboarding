package com.abc.customer.onboarding.model.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class OnboardingResponse {

    private String message;

    private String iban;

    private Long accountNumber;
}
