package com.abc.customer.onboarding.model.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OnboardingRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotNull(message = "Door number is required")
    private Integer doorNumber;

    @NotBlank(message = "Street name is required")
    private String streetName;

    @NotBlank(message = "Postal code is required")
    private String postalCode;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "Country is required")
    private String country;

    private String gender;

    @NotBlank(message = "Phone is required")
    private String phone;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Nationality is required")
    private String nationality;

    @NotNull(message = "Social security number is required")
    private Long socialSecurityNumber;

    @NotBlank(message = "Passport is required")
    private String passportAddress; //decided to keep the id itself in file system, and keep its address in DB

    @NotBlank(message = "Photo is required")
    private String photoAddress; //decided to keep the photo itself in file system, and keep its address in DB
}
