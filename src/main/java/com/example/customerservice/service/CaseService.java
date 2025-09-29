package com.example.customerservice.service;

import com.example.customerservice.dto.CaseDtos;
import com.example.customerservice.exception.CaseNotFoundException;
import com.example.customerservice.mapper.SimpleMapper;
import com.example.customerservice.model.CaseStatus;
import com.example.customerservice.model.CaseTicket;
import com.example.customerservice.model.Priority;
import com.example.customerservice.repository.CaseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service @Transactional
public class CaseService {
    private final CaseRepository repo;
    private final CustomerService customerService;

    public CaseService(CaseRepository repo, CustomerService customerService) {
        this.repo = repo; this.customerService = customerService;
    }

    public CaseDtos.Response create(Long customerId, CaseDtos.Create dto) {
        var customer = customerService.loadEntity(customerId);
        var entity = SimpleMapper.toEntity(dto, new CaseTicket());
        entity.setCustomer(customer);
        return SimpleMapper.toDto(repo.save(entity));
    }

    public List<CaseDtos.Response> list(Long customerId, CaseStatus status, Priority priority) {
        List<CaseTicket> list = switch ((status != null ? 1 : 0) + (priority != null ? 2 : 0)) {
            case 0 -> repo.findByCustomer_Id(customerId);
            case 1 -> repo.findByCustomer_IdAndStatus(customerId, status);
            case 2 -> repo.findByCustomer_IdAndPriority(customerId, priority);
            default -> repo.findByCustomer_IdAndStatusAndPriority(customerId, status, priority);
        };
        return list.stream().map(SimpleMapper::toDto).toList();
    }

    public CaseDtos.Response get(Long caseId) {
        var t = repo.findById(caseId).orElseThrow(() -> new CaseNotFoundException(caseId));
        return SimpleMapper.toDto(t);
    }

    public CaseDtos.Response update(Long caseId, CaseDtos.Update dto) {
        var t = repo.findById(caseId).orElseThrow(() -> new CaseNotFoundException(caseId));
        SimpleMapper.apply(dto, t);
        return SimpleMapper.toDto(repo.save(t));
    }

    public CaseDtos.Response patchStatus(Long caseId, CaseStatus newStatus) {
        var t = repo.findById(caseId).orElseThrow(() -> new CaseNotFoundException(caseId));
        // Optional: enforce OPEN → IN_PROGRESS → RESOLVED → CLOSED transitions
        t.setStatus(newStatus);
        return SimpleMapper.toDto(repo.save(t));
    }

    public void delete(Long caseId) {
        if (!repo.existsById(caseId)) throw new CaseNotFoundException(caseId);
        repo.deleteById(caseId);
    }
}
