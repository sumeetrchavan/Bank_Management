package com.bankmanagement.controller;

import com.bankmanagement.dto.CustomerDTO;
import com.bankmanagement.service.CustomerService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
@Api(tags = "Customer Management", description = "APIs for managing bank customers")
@CrossOrigin(origins = "http://localhost:3000")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    /**
     * Get all customers
     */
    @GetMapping
    @ApiOperation(value = "Get all customers", notes = "Retrieve a list of all bank customers")
    public ResponseEntity<List<CustomerDTO>> getAllCustomers() {
        List<CustomerDTO> customers = customerService.getAllCustomers();
        return ResponseEntity.ok(customers);
    }

    /**
     * Get customer by ID
     */
    @GetMapping("/{id}")
    @ApiOperation(value = "Get customer by ID", notes = "Retrieve a specific customer by their ID")
    public ResponseEntity<CustomerDTO> getCustomerById(
            @ApiParam(value = "Customer ID", required = true) @PathVariable Long id) {
        CustomerDTO customer = customerService.getCustomerById(id);
        return ResponseEntity.ok(customer);
    }

    /**
     * Create a new customer
     */
    @PostMapping
    @ApiOperation(value = "Create a new customer", notes = "Create a new bank customer account")
    public ResponseEntity<CustomerDTO> createCustomer(
            @ApiParam(value = "Customer data", required = true) @Valid @RequestBody CustomerDTO customerDTO) {
        CustomerDTO createdCustomer = customerService.createCustomer(customerDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCustomer);
    }

    /**
     * Update an existing customer
     */
    @PutMapping("/{id}")
    @ApiOperation(value = "Update customer", notes = "Update an existing customer's information")
    public ResponseEntity<CustomerDTO> updateCustomer(
            @ApiParam(value = "Customer ID", required = true) @PathVariable Long id,
            @ApiParam(value = "Updated customer data", required = true) @Valid @RequestBody CustomerDTO customerDTO) {
        CustomerDTO updatedCustomer = customerService.updateCustomer(id, customerDTO);
        return ResponseEntity.ok(updatedCustomer);
    }

    /**
     * Delete a customer
     */
    @DeleteMapping("/{id}")
    @ApiOperation(value = "Delete customer", notes = "Delete a customer account")
    public ResponseEntity<Void> deleteCustomer(
            @ApiParam(value = "Customer ID", required = true) @PathVariable Long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get customers by account type
     */
    @GetMapping("/account-type/{accountType}")
    @ApiOperation(value = "Get customers by account type", notes = "Retrieve customers filtered by account type")
    public ResponseEntity<List<CustomerDTO>> getCustomersByAccountType(
            @ApiParam(value = "Account type (SAVINGS, CHECKING, BUSINESS)", required = true) 
            @PathVariable String accountType) {
        List<CustomerDTO> customers = customerService.getCustomersByAccountType(accountType);
        return ResponseEntity.ok(customers);
    }
} 