package com.credit.creditscoringservice.mapper;

import com.credit.creditscoringservice.dto.CustomerDTO;
import com.credit.creditscoringservice.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public CustomerDTO toDTO(Customer customer) {
        if (customer == null) return null;
        CustomerDTO dto = new CustomerDTO();
        dto.setId(customer.getId());
        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());
        dto.setPhone(customer.getPhone());
        dto.setCreditScore(customer.getCreditScore());
        dto.setAiPredictedScore(customer.getAiPredictedScore());
        dto.setTenantId(customer.getTenantId());
        return dto;
    }

    public Customer toEntity(CustomerDTO dto) {
        if (dto == null) return null;
        Customer customer = new Customer();
        customer.setId(dto.getId());
        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setPhone(dto.getPhone());
        customer.setCreditScore(dto.getCreditScore());
        customer.setAiPredictedScore(dto.getAiPredictedScore());
        customer.setTenantId(dto.getTenantId() != null ? dto.getTenantId() : "default");
        return customer;
    }
}
