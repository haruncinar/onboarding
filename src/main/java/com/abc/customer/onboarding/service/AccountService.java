package com.abc.customer.onboarding.service;

import com.abc.customer.onboarding.model.entity.Account;
import com.abc.customer.onboarding.model.request.OnboardingRequest;

public interface AccountService {

    Account createAccount(OnboardingRequest onboardingRequest);
}
