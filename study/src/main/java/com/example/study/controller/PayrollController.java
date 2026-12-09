package com.example.study.controller;

import com.example.study.dto.request.PayrollRequest;
import com.example.study.dto.response.PayrollResponse;
import com.example.study.service.PayrollService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hr/pay")
public class PayrollController {

    private final PayrollService payrollService;

    public PayrollController(PayrollService payrollService) {
        this.payrollService = payrollService;
    }

    @GetMapping("/list")
    public List<PayrollResponse> list(
            @RequestParam(required = false) String empNo,
            @RequestParam(required = false) String payYm) {
        return payrollService.search(empNo, payYm);
    }

    @PostMapping("/save")
    public PayrollResponse save(@Valid @RequestBody PayrollRequest request) {
        return payrollService.save(request);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        payrollService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
