package com.example.study.dto.response;

import com.example.study.entity.Payroll;

import java.time.LocalDate;

public record PayrollResponse(
        Long id,
        String empNo,
        String payYm,
        Long basePay,
        Long allowance,
        Long deduction,
        Long netPay,
        LocalDate payDate
) {
    public static PayrollResponse from(Payroll p) {
        return new PayrollResponse(
                p.getId(), p.getEmpNo(), p.getPayYm(),
                p.getBasePay(), p.getAllowance(), p.getDeduction(),
                p.getNetPay(), p.getPayDate()
        );
    }
}
