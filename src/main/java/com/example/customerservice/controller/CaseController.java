package com.example.customerservice.controller;

import com.example.customerservice.dto.CaseDtos;
import com.example.customerservice.model.CaseStatus;
import com.example.customerservice.model.Priority;
import com.example.customerservice.service.CaseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CaseController {
    private final CaseService service;
    public CaseController(CaseService service) { this.service = service; }

    @PostMapping("/customers/{customerId}/cases")
    public CaseDtos.Response create(@PathVariable Long customerId, @Valid @RequestBody CaseDtos.Create req) {
        return service.create(customerId, req);
    }

    @GetMapping("/customers/{customerId}/cases")
    public List<CaseDtos.Response> list(
            @PathVariable Long customerId,
            @RequestParam(required = false) CaseStatus status,
            @RequestParam(required = false) Priority priority) {
        return service.list(customerId, status, priority);
    }

    @GetMapping("/cases/{caseId}")
    public CaseDtos.Response get(@PathVariable Long caseId) { return service.get(caseId); }

    @PutMapping("/cases/{caseId}")
    public CaseDtos.Response update(@PathVariable Long caseId, @Valid @RequestBody CaseDtos.Update req) {
        return service.update(caseId, req);
    }

    @PatchMapping("/cases/{caseId}/status")
    public CaseDtos.Response patchStatus(@PathVariable Long caseId, @RequestBody CaseDtos.StatusPatch patch) {
        return service.patchStatus(caseId, patch.status());
    }

    @DeleteMapping("/cases/{caseId}")
    public void delete(@PathVariable Long caseId) { service.delete(caseId); }
}
