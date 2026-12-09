package com.example.study.dto.request;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record EmployeeRequest(
        @NotBlank String empNo,
        @NotBlank String empNm,
        String deptCd,
        String deptNm,
        String posCd,
        String posNm,
        String email,
        String phone,
        LocalDate hireDate,
        String status
) {}
