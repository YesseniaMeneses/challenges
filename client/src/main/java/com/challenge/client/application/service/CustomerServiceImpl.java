package com.challenge.client.application.service;

import com.challenge.client.application.input.port.CustomerService;
import com.challenge.client.domain.model.Customer;
import com.challenge.client.infraestructure.output.adapter.mapper.CustomerMapper;
import com.challenge.client.infraestructure.output.adapter.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private CustomerRepository customerRepository;
    private CustomerMapper customerMapper;

    @Override
    public Mono<Customer> saveCustomer(Customer customer) {
        return customerRepository.save(customerMapper.toCustomerEntity(customer))
                .map(customerMapper::toCustomer);
    }

    @Override
    public Mono<Customer> updateCustomer(Customer customer) {
        return null;
    }

    @Override
    public Mono<List<Customer>> getAllCustomers() {
        return null;
    }

    @Override
    public Mono<Customer> getCustomerByCustomerId(Long customerId) {
        return null;
    }

    @Override
    public Mono<Boolean> deleteCustomerByCustomerId(Long customerId) {
        return null;
    }
}
