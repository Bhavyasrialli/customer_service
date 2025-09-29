package com.example.customerservice.controller;

import com.example.customerservice.dto.CustomerDtos;
import com.example.customerservice.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService service;
    public CustomerController(CustomerService service) { this.service = service; }

    @PostMapping
    public CustomerDtos.Response create(@Valid @RequestBody CustomerDtos.CreateOrUpdate req) {
        return service.create(req);
    }

    @GetMapping
    public Page<CustomerDtos.Response> list(
            @PageableDefault(size = 10, sort = "createdAt") Pageable pageable,
            @RequestParam(required = false) String name) {
        return service.list(pageable, name);
    }

    @GetMapping("/{id}")
    public CustomerDtos.Response get(@PathVariable Long id) { return service.get(id); }

    @PutMapping("/{id}")
    public CustomerDtos.Response update(@PathVariable Long id, @Valid @RequestBody CustomerDtos.CreateOrUpdate req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }

    // Bonus search by email
    @GetMapping("/search")
    public CustomerDtos.Response byEmail(@RequestParam String email) {
        return service.byEmail(email);
    }
}
