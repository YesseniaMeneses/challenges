package com.challenge.client.infraestructure.input.adapter.rest.impl;

import com.challenge.client.application.input.port.CustomerService;
import com.challenge.client.domain.model.Customer;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("v1/customers")
@AllArgsConstructor
public class CustomerController {
    
    private CustomerService customerService;

    /** *
     * Insert a customer into db
     *
     * @param customer
     * @return HttpStatus.CREATED and body with object customer
     */
    @PostMapping
    public ResponseEntity<Mono<Customer>> saveCustomer(@RequestBody Customer customer){
        return new ResponseEntity<>(customerService.saveCustomer(customer), HttpStatus.CREATED);
    }

    /** *
     * Update an existing customer into db
     *
     * @param customer
     * @return HttpStatus.OK and body with updated customer
     */
    @PutMapping
    public ResponseEntity<Mono<Customer>> updateCustomer(@RequestBody Customer customer){
        return ResponseEntity.ok(customerService.updateCustomer(customer));
    }

    /**
     * Get all customers inserted in db
     *
     * @return HttpStatus.OK and body with a list of customers
     */
    @GetMapping
    public ResponseEntity<Mono<List<Customer>>> getAllCustomers(){
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    /**
     * Search a customer by customerId
     *
     * @param customerId
     * @return HttpStatus.OK and body with customer object
     */
    @GetMapping("{customerId}")
    public ResponseEntity<Mono<Customer>> getCustomerBycustomerId(@PathVariable("customerId") Long customerId){
        return ResponseEntity.ok(customerService.getCustomerByCustomerId(customerId));
    }

    /**
     * Delete a customer from db
     *
     * @param customerId
     * @return HttpStatus.OK and Boolean
     */
    @DeleteMapping("{customerId}")
    public ResponseEntity<Mono<Boolean>> deleteCustomerByCustomerId(@PathVariable("customerId") Long customerId){
        return ResponseEntity.ok(customerService.deleteCustomerByCustomerId(customerId));
    }
}
