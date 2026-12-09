package com.example.study.dto.response;

import com.example.study.entity.Employee;

import java.time.LocalDate;

public record EmployeeResponse(
        Long id,
        String empNo,
        String empNm,
        String deptCd,
        String deptNm,
        String posCd,
        String posNm,
        String email,
        String phone,
        LocalDate hireDate,
        String status
) {
    public static EmployeeResponse from(Employee e) {
        return new EmployeeResponse(
                e.getId(), e.getEmpNo(), e.getEmpNm(),
                e.getDeptCd(), e.getDeptNm(),
                e.getPosCd(), e.getPosNm(),
                e.getEmail(), e.getPhone(),
                e.getHireDate(), e.getStatus()
        );
    }
}
