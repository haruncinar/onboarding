package com.abc.customer.onboarding.service.impl;

import com.abc.customer.onboarding.model.entity.Address;
import com.abc.customer.onboarding.repository.AddressRepository;
import com.abc.customer.onboarding.service.AddressService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;

    @Override
    public Address createAddressOrFindExisting(Integer doorNumber, String streetName, String postalCode, String city, String country) {
        Optional<Address> optionalAddress = addressRepository.findByDoorNumberAndStreetNameAndPostalCode(doorNumber, streetName, postalCode);
        if (optionalAddress.isEmpty()) {
            Address address = Address.builder()
                    .doorNumber(doorNumber)
                    .streetName(streetName)
                    .postalCode(postalCode)
                    .city(city)
                    .country(country).build();
            return addressRepository.save(address);
        }
        return optionalAddress.get();
    }
}
