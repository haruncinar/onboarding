package com.abc.customer.onboarding.service;

import com.abc.customer.onboarding.model.entity.Address;

public interface AddressService {

    Address createAddressOrFindExisting(Integer doorNumber, String streetName, String postalCode, String city, String country);

}
