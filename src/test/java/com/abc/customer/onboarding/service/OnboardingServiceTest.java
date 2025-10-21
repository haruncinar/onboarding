package com.abc.customer.onboarding.service;

import com.abc.customer.onboarding.model.request.OnboardingRequest;
import com.abc.customer.onboarding.model.response.OnboardingResponse;
import com.abc.customer.onboarding.service.impl.OnboardingServiceImpl;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;


@SpringBootTest
public class OnboardingServiceTest {

    @Autowired
    private OnboardingServiceImpl onboardingService;

    @Test
    void testNameValidation() {
        OnboardingRequest onboardingRequest = buildOnboardingRequest();
        onboardingRequest.setName("");
        Exception exception = assertThrows(
                RuntimeException.class,
                () -> onboardingService.onboard(onboardingRequest)
        );

        assertEquals("onboard.onboardingRequest.name: Name is required", exception.getMessage());
    }

    @Test
    void testEmailFormatValidation() {
        OnboardingRequest onboardingRequest = buildOnboardingRequest();
        onboardingRequest.setEmail("test.com");
        Exception exception = assertThrows(
                RuntimeException.class,
                () -> onboardingService.onboard(onboardingRequest)
        );

        assertEquals("onboard.onboardingRequest.email: Invalid email format", exception.getMessage());
    }

    @Test
    void testSuccessfulOnboarding() {
        OnboardingRequest onboardingRequest = buildOnboardingRequest();
        OnboardingResponse onboardingResponse = onboardingService.onboard(onboardingRequest);
        assertNotNull(onboardingResponse.getAccountNumber());
        assertNotNull(onboardingResponse.getIban());
        assertTrue(onboardingResponse.getIban().contains(onboardingResponse.getAccountNumber().toString()));
    }


    private OnboardingRequest buildOnboardingRequest() {
        OnboardingRequest onboardingRequest = new OnboardingRequest();
        onboardingRequest.setName("Name");
        onboardingRequest.setLastName("LastName2");
        onboardingRequest.setDoorNumber(1);
        onboardingRequest.setStreetName("StreetTest2");
        onboardingRequest.setPostalCode("1000AB");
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
