package com.example.customerservice.repository;

import com.example.customerservice.model.CaseStatus;
import com.example.customerservice.model.CaseTicket;
import com.example.customerservice.model.Priority;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CaseRepository extends JpaRepository<CaseTicket, Long> {
    List<CaseTicket> findByCustomer_Id(Long customerId);
    List<CaseTicket> findByCustomer_IdAndStatus(Long customerId, CaseStatus status);
    List<CaseTicket> findByCustomer_IdAndPriority(Long customerId, Priority priority);
    List<CaseTicket> findByCustomer_IdAndStatusAndPriority(Long customerId, CaseStatus status, Priority priority);
}
