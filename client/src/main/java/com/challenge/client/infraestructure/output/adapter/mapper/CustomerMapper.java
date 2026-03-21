package com.challenge.client.infraestructure.output.adapter.mapper;

import com.challenge.client.domain.model.Customer;
import com.challenge.client.infraestructure.output.adapter.repository.entity.CustomerEntity;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        builder = @Builder(disableBuilder = true)
)
public interface CustomerMapper {

    Customer toCustomer(CustomerEntity customerEntity);
    CustomerEntity toCustomerEntity(Customer customer);

}
