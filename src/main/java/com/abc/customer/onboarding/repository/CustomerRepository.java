package com.abc.customer.onboarding.repository;

import com.abc.customer.onboarding.model.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findCustomerBySocialSecurityNumber(Long socialSecurityNumber);
}
