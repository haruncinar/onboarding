package com.abc.customer.onboarding.service.impl;

import com.abc.customer.onboarding.model.entity.Address;
import com.abc.customer.onboarding.model.entity.Customer;
import com.abc.customer.onboarding.model.enums.Gender;
import com.abc.customer.onboarding.model.request.OnboardingRequest;
import com.abc.customer.onboarding.repository.CustomerRepository;
import com.abc.customer.onboarding.service.AddressService;
import com.abc.customer.onboarding.service.CustomerService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    private final AddressService addressService;

    @Override
    public Optional<Customer> findCustomerBySocialSecurityNumber(Long socialSecurityNumber) {
        return customerRepository.findCustomerBySocialSecurityNumber(socialSecurityNumber);
    }

    @Override
    public Customer createCustomer(OnboardingRequest onboardingRequest) {
        Customer customer = buildCustomer(onboardingRequest);
        return customerRepository.save(customer);
    }

    private Customer buildCustomer(OnboardingRequest onboardingRequest) {
        Address address = addressService.createAddressOrFindExisting(onboardingRequest.getDoorNumber(), onboardingRequest.getStreetName(),
                onboardingRequest.getPostalCode(), onboardingRequest.getCity(), onboardingRequest.getCountry());

        return Customer.builder()
                .name(onboardingRequest.getName())
                .lastName(onboardingRequest.getLastName())
                .gender(Gender.findGender(onboardingRequest.getGender()))
                .phone(onboardingRequest.getPhone())
                .eMailAddress(onboardingRequest.getEmail())
                .nationality(onboardingRequest.getNationality())
                .residentialAddress(address)
                .socialSecurityNumber(onboardingRequest.getSocialSecurityNumber())
                .passportAddress(onboardingRequest.getPassportAddress())
                .photoAddress(onboardingRequest.getPhotoAddress()).build();
    }

}
