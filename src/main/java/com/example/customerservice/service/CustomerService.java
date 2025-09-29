package com.example.customerservice.service;

import com.example.customerservice.dto.CustomerDtos;
import com.example.customerservice.exception.CustomerNotFoundException;
import com.example.customerservice.mapper.SimpleMapper;
import com.example.customerservice.model.Customer;
import com.example.customerservice.repository.CustomerRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @Transactional
public class CustomerService {
    private final CustomerRepository repo;
    public CustomerService(CustomerRepository repo) { this.repo = repo; }

    public CustomerDtos.Response create(CustomerDtos.CreateOrUpdate dto) {
        var entity = SimpleMapper.toEntity(dto, new Customer());
        return SimpleMapper.toDto(repo.save(entity));
    }

    public Page<CustomerDtos.Response> list(Pageable pageable, String nameLike) {
        var page = (nameLike == null || nameLike.isBlank())
                ? repo.findAll(pageable)
                : repo.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(nameLike, nameLike, pageable);
        return page.map(SimpleMapper::toDto);
    }

    public CustomerDtos.Response get(Long id) {
        var c = repo.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
        return SimpleMapper.toDto(c);
    }

    public CustomerDtos.Response update(Long id, CustomerDtos.CreateOrUpdate dto) {
        var c = repo.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
        SimpleMapper.toEntity(dto, c);
        return SimpleMapper.toDto(repo.save(c));
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) throw new CustomerNotFoundException(id);
        repo.deleteById(id);
    }

    public Customer loadEntity(Long id) {
        return repo.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public CustomerDtos.Response byEmail(String email) {
        var c = repo.findByEmail(email).orElseThrow(() -> new CustomerNotFoundException(-1L));
        return SimpleMapper.toDto(c);
    }
}
