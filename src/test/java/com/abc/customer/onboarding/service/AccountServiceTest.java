package com.abc.customer.onboarding.service;

import com.abc.customer.onboarding.model.entity.Account;
import com.abc.customer.onboarding.model.entity.Address;
import com.abc.customer.onboarding.model.entity.Customer;
import com.abc.customer.onboarding.model.request.OnboardingRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class AccountServiceTest {

    @Autowired
    private AccountService accountService;

    @Test
    void testAccountCreation() {
        OnboardingRequest onboardingRequest = buildOnboardingRequest();

        Account account = accountService.createAccount(onboardingRequest);
        assertTrue(account.getIban().contains(account.getAccountNumber().toString()));
        assertEquals(BigDecimal.ZERO, account.getAccountBalance());
        Customer customer = account.getCustomer();
        assertNotNull(customer);
        assertEquals("Name", customer.getName());
        assertEquals("LastName", customer.getLastName());
        assertEquals("test@gmail.com", customer.getEMailAddress());
        assertEquals("FEMALE", customer.getGender().name());
        assertEquals("/disk/c/repo/customer/name+lastname+social-security-number/passport", customer.getPassportAddress());
        Address address = customer.getResidentialAddress();
        assertNotNull(address);
        assertEquals(1, address.getDoorNumber());
        assertEquals("1010AB", address.getPostalCode());
        assertEquals("City", address.getCity());
    }

    private OnboardingRequest buildOnboardingRequest() {
        OnboardingRequest onboardingRequest = new OnboardingRequest();
        onboardingRequest.setName("Name");
        onboardingRequest.setLastName("LastName");
        onboardingRequest.setDoorNumber(1);
        onboardingRequest.setStreetName("StreetTest");
        onboardingRequest.setPostalCode("1010AB");
        onboardingRequest.setCity("City");
        onboardingRequest.setCountry("Netherlands");
        onboardingRequest.setGender("Female");
        onboardingRequest.setEmail("test@gmail.com");
        onboardingRequest.setPhone("0648001122");
        onboardingRequest.setNationality("Dutch");
        onboardingRequest.setSocialSecurityNumber(1234567L);
        onboardingRequest.setPassportAddress("/disk/c/repo/customer/name+lastname+social-security-number/passport");
        onboardingRequest.setPhotoAddress("/disk/c/repo/customer/name+lastname+social-security-number/photo");
        return onboardingRequest;
    }
}
