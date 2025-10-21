package com.abc.customer.onboarding.service;

import com.abc.customer.onboarding.model.request.OnboardingRequest;
import com.abc.customer.onboarding.model.response.OnboardingResponse;
import jakarta.validation.Valid;

public interface OnboardingService {

    OnboardingResponse onboard(@Valid OnboardingRequest onboardingRequest);
}
