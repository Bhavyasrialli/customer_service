package com.example.customerservice.mapper;

import com.example.customerservice.dto.CaseDtos;
import com.example.customerservice.dto.CustomerDtos;
import com.example.customerservice.model.CaseTicket;
import com.example.customerservice.model.Priority;
import com.example.customerservice.model.Customer;

public class SimpleMapper {
    public static Customer toEntity(CustomerDtos.CreateOrUpdate dto, Customer target) {
        target.setFirstName(dto.firstName());
        target.setLastName(dto.lastName());
        target.setEmail(dto.email());
        target.setPhoneNumber(dto.phoneNumber());
        return target;
    }
    public static CustomerDtos.Response toDto(Customer c) {
        return new CustomerDtos.Response(c.getId(), c.getFirstName(), c.getLastName(),
                c.getEmail(), c.getPhoneNumber(), c.getCreatedAt());
    }

    public static CaseTicket toEntity(CaseDtos.Create dto, CaseTicket target) {
        target.setTitle(dto.title());
        target.setDescription(dto.description());
        target.setPriority(dto.priority() != null ? dto.priority() : Priority.MEDIUM);
        return target;
    }
    public static void apply(CaseDtos.Update dto, CaseTicket target) {
        target.setTitle(dto.title());
        target.setDescription(dto.description());
        target.setPriority(dto.priority());
    }
    public static CaseDtos.Response toDto(CaseTicket t) {
        return new CaseDtos.Response(
                t.getId(), t.getTitle(), t.getDescription(), t.getStatus(), t.getPriority(),
                t.getCreatedAt(), t.getUpdatedAt(), t.getCustomer().getId()
        );
    }
}
