package com.abc.customer.onboarding.service.impl;

import com.abc.customer.onboarding.model.Constants;
import com.abc.customer.onboarding.model.entity.Account;
import com.abc.customer.onboarding.model.entity.Customer;
import com.abc.customer.onboarding.model.enums.CountryCode;
import com.abc.customer.onboarding.model.enums.Currency;
import com.abc.customer.onboarding.model.request.OnboardingRequest;
import com.abc.customer.onboarding.repository.AccountRepository;
import com.abc.customer.onboarding.service.AccountService;
import com.abc.customer.onboarding.service.CustomerService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.Random;


@Service
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    private final CustomerService customerService;

    @Override
    @Transactional
    public Account createAccount(OnboardingRequest onboardingRequest) {
        Account account = buildAccount(onboardingRequest.getCountry());
        Customer customer = customerService.createCustomer(onboardingRequest);
        account.setCustomer(customer);
        return accountRepository.save(account);
    }

    private String generateIban(String country, Long accountNumber) {
        return CountryCode.findCountryCode(country) + generateCheckDigits() + Constants.BANK_CODE + accountNumber;
    }

    private Long generateAccountNumber() {
        long min = 1000000000L;
        long max = 9999999999L;
        Random random = new Random();
        Long accountNumber = min + ((long) (random.nextDouble() * (max - min)));
        Optional<Account> accountOptional = accountRepository.findByAccountNumber(accountNumber);
        if (accountOptional.isPresent()) {
            generateAccountNumber();
        }
        return accountNumber;
    }

    private String generateCheckDigits() {
        Random random = new Random();
        int randomInt = random.nextInt(90) + 10;
        return String.valueOf(randomInt);
    }

    private Account buildAccount(String country) {
        Account account = new Account();
        account.setAccountBalance(BigDecimal.ZERO);
        account.setAccountNumber(generateAccountNumber());
        account.setIban(generateIban(country, account.getAccountNumber()));
        account.setCurrency(Currency.EUR);  // by default its EURO, later customer can create accounts with different currencies
        return account;
    }

}
