package com.abc.customer.onboarding.controller;

import com.abc.customer.onboarding.model.request.OnboardingRequest;
import com.abc.customer.onboarding.model.response.OnboardingResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ExtendWith(MockitoExtension.class)
@ActiveProfiles({"test"})
@AutoConfigureMockMvc
public class OnboardingIntegrationTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private RestTemplate restTemplate;

    @LocalServerPort
    int port;

    private final TestRestTemplate testRestTemplate = new TestRestTemplate();

    private String onboardingUrl;

    @BeforeEach
    public void init() {
        this.onboardingUrl = "http://localhost:" + port + "/api/onboard";
    }

    @Test
    void testSuccessfulOnboarding() {
        OnboardingRequest onboardingRequest = buildOnboardingRequest();
        HttpEntity httpEntity = new HttpEntity<>(onboardingRequest);
        ResponseEntity<OnboardingResponse> onboardResponce = testRestTemplate.exchange(
                onboardingUrl, HttpMethod.POST, httpEntity, OnboardingResponse.class);

        OnboardingResponse response = onboardResponce.getBody();

        assertNotNull(response);
        assertEquals("Account created successfully. Please head to login page and use account number to login.", response.getMessage());
        assertNotNull(response.getIban());
        assertNotNull(response.getAccountNumber());
    }

    @Test
    void testValidationFailOnboarding() {
        OnboardingRequest onboardingRequest = buildOnboardingRequest();
        onboardingRequest.setName("");
        HttpEntity httpEntity = new HttpEntity<>(onboardingRequest);
        ResponseEntity<OnboardingResponse> onboardResponce = testRestTemplate.exchange(
                onboardingUrl, HttpMethod.POST, httpEntity, OnboardingResponse.class);

        OnboardingResponse response = onboardResponce.getBody();

        assertNotNull(response);
        assertNull(response.getIban());
        assertNull(response.getAccountNumber());
        assertEquals("Name is required", response.getMessage());
    }


    private OnboardingRequest buildOnboardingRequest() {
        OnboardingRequest onboardingRequest = new OnboardingRequest();
        onboardingRequest.setName("Name");
        onboardingRequest.setLastName("LastNam");
        onboardingRequest.setDoorNumber(1);
        onboardingRequest.setStreetName("StreetTes");
        onboardingRequest.setPostalCode("1000AB");
        onboardingRequest.setCity("City");
        onboardingRequest.setCountry("Netherlands");
        onboardingRequest.setGender("Female");
        onboardingRequest.setEmail("test@gmail.com");
        onboardingRequest.setPhone("0648001122");
        onboardingRequest.setNationality("Dutch");
        onboardingRequest.setSocialSecurityNumber(1234577L);
        onboardingRequest.setPassportAddress("/disk/c/repo/customer/name+lastname+social-security-number/passport");
        onboardingRequest.setPhotoAddress("/disk/c/repo/customer/name+lastname+social-security-number/photo");
        return onboardingRequest;
    }

}
