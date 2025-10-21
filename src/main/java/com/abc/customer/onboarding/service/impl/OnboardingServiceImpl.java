package com.abc.customer.onboarding.service.impl;

import com.abc.customer.onboarding.model.entity.Account;
import com.abc.customer.onboarding.model.entity.Customer;
import com.abc.customer.onboarding.model.exception.CustomerExistException;
import com.abc.customer.onboarding.model.request.OnboardingRequest;
import com.abc.customer.onboarding.model.response.OnboardingResponse;
import com.abc.customer.onboarding.service.AccountService;
import com.abc.customer.onboarding.service.CustomerService;
import com.abc.customer.onboarding.service.OnboardingService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Optional;

import static com.abc.customer.onboarding.model.Constants.ACCOUNT_CREATION_SUCCESS;

@Service
@AllArgsConstructor
@Validated
public class OnboardingServiceImpl implements OnboardingService {

    private final CustomerService customerService;

    private final AccountService accountService;

    @Override
    public OnboardingResponse onboard(@Valid OnboardingRequest onboardingRequest) {
        validateCustomerNotExisting(onboardingRequest.getSocialSecurityNumber());
        Account account = accountService.createAccount(onboardingRequest);
        return OnboardingResponse.builder()
                .iban(account.getIban())
                .accountNumber(account.getAccountNumber())
                .message(ACCOUNT_CREATION_SUCCESS).build();
    }

    private void validateCustomerNotExisting(Long socialSecurityNumber) {
        Optional<Customer> customerOptional = customerService.findCustomerBySocialSecurityNumber(socialSecurityNumber);
        if(customerOptional.isPresent()) {
            throw new CustomerExistException();
        }
    }
}
