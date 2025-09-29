package com.example.customerservice.exception;
public class CaseNotFoundException extends RuntimeException {
    public CaseNotFoundException(Long id) { super("Case not found: " + id); }
}
