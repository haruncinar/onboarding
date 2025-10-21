package com.abc.customer.onboarding.controller;

import com.abc.customer.onboarding.model.request.OnboardingRequest;
import com.abc.customer.onboarding.model.response.OnboardingResponse;
import com.abc.customer.onboarding.service.OnboardingService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@AllArgsConstructor
@Slf4j
@RequestMapping("/api")
public class OnboardingController {

    private OnboardingService onboardingService;

    @PostMapping(value = "/onboard", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<OnboardingResponse> onboardTheCustomer(@RequestBody OnboardingRequest onboardingRequest) {
        log.info("Received an oboarding request for postalCode: {}", onboardingRequest.getPostalCode()); //used postcode only in the logs, since rest of the data is too critical
        OnboardingResponse response = onboardingService.onboard(onboardingRequest);
        log.info("Account/customer created for postalCode: {}", onboardingRequest.getPostalCode()); //used postcode only in the logs, since rest of the data is too critical
        return new ResponseEntity<>(response, HttpStatus.OK);

    }


}
