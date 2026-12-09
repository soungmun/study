package com.example.study.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public record AttendanceRequest(
        @NotBlank String empNo,
        @NotNull LocalDate workDate,
        LocalTime inTime,
        LocalTime outTime,
        String attendType,
        String note
) {}
