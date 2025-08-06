package com.bankmanagement.repository;

import com.bankmanagement.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    /**
     * Find customer by email
     * @param email the email to search for
     * @return Optional containing the customer if found
     */
    Optional<Customer> findByEmail(String email);
    
    /**
     * Check if customer exists by email
     * @param email the email to check
     * @return true if customer exists, false otherwise
     */
    boolean existsByEmail(String email);
    
    /**
     * Find customers by account type
     * @param accountType the account type to search for
     * @return List of customers with the specified account type
     */
    java.util.List<Customer> findByAccountType(String accountType);
} 