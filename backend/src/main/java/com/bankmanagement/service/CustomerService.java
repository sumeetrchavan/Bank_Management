package com.bankmanagement.service;

import com.bankmanagement.dto.CustomerDTO;
import com.bankmanagement.model.Customer;
import com.bankmanagement.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    /**
     * Get all customers
     * @return List of all customers
     */
    public List<CustomerDTO> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get customer by ID
     * @param id the customer ID
     * @return CustomerDTO if found
     * @throws EntityNotFoundException if customer not found
     */
    public CustomerDTO getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with id: " + id));
        return convertToDTO(customer);
    }

    /**
     * Create a new customer
     * @param customerDTO the customer data
     * @return the created customer
     * @throws IllegalArgumentException if email already exists
     */
    public CustomerDTO createCustomer(CustomerDTO customerDTO) {
        if (customerRepository.existsByEmail(customerDTO.getEmail())) {
            throw new IllegalArgumentException("Email already exists: " + customerDTO.getEmail());
        }

        Customer customer = convertToEntity(customerDTO);
        Customer savedCustomer = customerRepository.save(customer);
        return convertToDTO(savedCustomer);
    }

    /**
     * Update an existing customer
     * @param id the customer ID
     * @param customerDTO the updated customer data
     * @return the updated customer
     * @throws EntityNotFoundException if customer not found
     * @throws IllegalArgumentException if email already exists for another customer
     */
    public CustomerDTO updateCustomer(Long id, CustomerDTO customerDTO) {
        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with id: " + id));

        // Check if email is being changed and if it already exists
        if (!existingCustomer.getEmail().equals(customerDTO.getEmail()) &&
                customerRepository.existsByEmail(customerDTO.getEmail())) {
            throw new IllegalArgumentException("Email already exists: " + customerDTO.getEmail());
        }

        existingCustomer.setName(customerDTO.getName());
        existingCustomer.setEmail(customerDTO.getEmail());
        existingCustomer.setAccountType(customerDTO.getAccountType());
        existingCustomer.setBalance(customerDTO.getBalance());

        Customer updatedCustomer = customerRepository.save(existingCustomer);
        return convertToDTO(updatedCustomer);
    }

    /**
     * Delete a customer
     * @param id the customer ID
     * @throws EntityNotFoundException if customer not found
     */
    public void deleteCustomer(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new EntityNotFoundException("Customer not found with id: " + id);
        }
        customerRepository.deleteById(id);
    }

    /**
     * Get customers by account type
     * @param accountType the account type to filter by
     * @return List of customers with the specified account type
     */
    public List<CustomerDTO> getCustomersByAccountType(String accountType) {
        return customerRepository.findByAccountType(accountType)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Convert Customer entity to CustomerDTO
     * @param customer the customer entity
     * @return CustomerDTO
     */
    private CustomerDTO convertToDTO(Customer customer) {
        return new CustomerDTO(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getAccountType(),
                customer.getBalance(),
                customer.getCreatedAt()
        );
    }

    /**
     * Convert CustomerDTO to Customer entity
     * @param customerDTO the customer DTO
     * @return Customer entity
     */
    private Customer convertToEntity(CustomerDTO customerDTO) {
        Customer customer = new Customer();
        customer.setName(customerDTO.getName());
        customer.setEmail(customerDTO.getEmail());
        customer.setAccountType(customerDTO.getAccountType());
        customer.setBalance(customerDTO.getBalance());
        return customer;
    }
} 