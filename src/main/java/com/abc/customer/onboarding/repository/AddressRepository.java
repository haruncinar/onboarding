package com.abc.customer.onboarding.repository;

import com.abc.customer.onboarding.model.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

    Optional<Address> findByDoorNumberAndStreetNameAndPostalCode(Integer doorNumber, String streetName, String postalCode);

}
