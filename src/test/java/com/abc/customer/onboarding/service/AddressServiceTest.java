package com.abc.customer.onboarding.service;

import com.abc.customer.onboarding.model.entity.Address;
import com.abc.customer.onboarding.repository.AddressRepository;
import com.abc.customer.onboarding.service.impl.AddressServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AddressServiceTest {

    @Mock
    private AddressRepository addressRepository;

    @InjectMocks
    private AddressServiceImpl addressService;

    @Test
    void testAddressExistence() {
        Address address = Address.builder().country("country").city("city").postalCode("1020AB").streetName("street").doorNumber(1).build();
        when(addressRepository.findByDoorNumberAndStreetNameAndPostalCode(1, "street", "1020AB")).thenReturn(Optional.of(address));

        Address address1 = addressService.createAddressOrFindExisting(1, "street", "1020AB", "city", "country");
        assertEquals(address1, address);
    }

}
