package com.abc.customer.onboarding.model.entity;

import com.abc.customer.onboarding.model.enums.Gender;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Builder;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "customer")
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private Long id;

    private String name;

    @Column(name = "last_name")
    private String lastName;

    @Enumerated
    private Gender gender;

    private LocalDate birthday;

    private String phone;

    @Column(name = "email_address")
    private String eMailAddress;

    private String nationality;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "address_id")
    private Address residentialAddress; // there might be more than one customer from same address/family

    private Long socialSecurityNumber; //chosen as String because some countries might have dashes or letter in it

    private String passportAddress; //decided to keep the id itself in file system, and keep its address in DB

    private String photoAddress; //decided to keep the photo itself in file system, and keep its address in DB

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "customer", cascade = CascadeType.ALL) // customer might have more than 1 account in the future
    private Set<Account> accounts = new HashSet<>();

    @Column(name = "stamp_created")
    private LocalDateTime stampCreated;

    @Column(name = "stamp_updated")
    private LocalDateTime stampUpdated;
}
