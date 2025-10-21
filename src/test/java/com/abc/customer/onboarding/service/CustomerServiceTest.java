package com.abc.customer.onboarding.service;

import com.abc.customer.onboarding.model.entity.Customer;
import com.abc.customer.onboarding.model.enums.Gender;
import com.abc.customer.onboarding.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertTrue;


@SpringBootTest
public class CustomerServiceTest {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private CustomerRepository customerRepository;


    @Test
    void testCustomerExistence() {
        Customer customer = Customer.builder().name("Name").lastName("LastName").gender(Gender.FEMALE).eMailAddress("test@gmail.com")
                .phone("0648001122").nationality("Dutch").socialSecurityNumber(12000000L)
                .passportAddress("/disk/c/repo/customer/name+lastname+social-security-number/passport")
                .photoAddress("/disk/c/repo/customer/name+lastname+social-security-number/photo").build();

        customerRepository.save(customer);
        Optional<Customer> insertedCustomerOptional = customerService.findCustomerBySocialSecurityNumber(12000000L);
        assertTrue(insertedCustomerOptional.isPresent());

    }

    @Test
    void testCustomerAbsence() {
        Optional<Customer> insertedCustomerOptional = customerService.findCustomerBySocialSecurityNumber(1234568L);
        assertTrue(insertedCustomerOptional.isEmpty());

    }

}
