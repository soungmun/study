package com.example.study.controller;

import com.example.study.dto.request.EmployeeRequest;
import com.example.study.dto.response.EmployeeResponse;
import com.example.study.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hr/emp")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/list")
    public List<EmployeeResponse> list(
            @RequestParam(required = false) String empNm,
            @RequestParam(required = false) String deptCd,
            @RequestParam(required = false) String status) {
        return employeeService.search(empNm, deptCd, status);
    }

    @GetMapping("/detail")
    public EmployeeResponse detail(@RequestParam String empNo) {
        return employeeService.findByEmpNo(empNo);
    }

    @PostMapping("/save")
    public EmployeeResponse save(@Valid @RequestBody EmployeeRequest request) {
        return employeeService.save(request);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Void> delete(@RequestParam String empNo) {
        employeeService.delete(empNo);
        return ResponseEntity.noContent().build();
    }
}
