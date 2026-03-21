package com.challenge.client.application.input.port;

import com.challenge.client.domain.model.Customer;
import reactor.core.publisher.Mono;

import java.util.List;

public interface CustomerService {

    /**
     * Save a customer.
     *
     * @param customer
     * @return a customer.
     */
    Mono<Customer> saveCustomer(Customer customer);

    /**
     * Update a customer.
     *
     * @param customer
     * @return an updated customer.
     */
    Mono<Customer> updateCustomer(Customer customer);

    /**
     * Get all customers.
     *
     * @return a list of customers.
     */
    Mono<List<Customer>> getAllCustomers();

    /**
     * Search a customer by customerId.
     *
     * @param customerId
     * @return a customer.
     */
    Mono<Customer> getCustomerByCustomerId(Long customerId);

    /**
     * Delete a customer.
     *
     * @param customerId
     * @return Boolean value.
     */
    Mono<Boolean> deleteCustomerByCustomerId(Long customerId);
}
