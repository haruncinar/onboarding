package com.abc.customer.onboarding.service;

import com.abc.customer.onboarding.model.entity.Customer;
import com.abc.customer.onboarding.model.request.OnboardingRequest;

import java.util.Optional;

public interface CustomerService {

    Optional<Customer> findCustomerBySocialSecurityNumber(Long socialSecurityNumber);

    Customer createCustomer(OnboardingRequest onboardingRequest);
}
