package com.example.study.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record PayrollRequest(
        @NotBlank String empNo,
        @NotBlank String payYm,
        @NotNull Long basePay,
        @NotNull Long allowance,
        @NotNull Long deduction,
        LocalDate payDate
) {}
