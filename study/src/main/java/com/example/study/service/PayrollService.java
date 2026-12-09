package com.example.study.service;

import com.example.study.dto.request.PayrollRequest;
import com.example.study.dto.response.PayrollResponse;
import com.example.study.entity.Payroll;
import com.example.study.repository.PayrollRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class PayrollService {

    private final PayrollRepository payrollRepository;

    public PayrollService(PayrollRepository payrollRepository) {
        this.payrollRepository = payrollRepository;
    }

    public List<PayrollResponse> search(String empNo, String payYm) {
        List<Payroll> result;

        if (StringUtils.hasText(empNo) && StringUtils.hasText(payYm)) {
            return payrollRepository.findByEmpNoAndPayYm(empNo, payYm)
                    .map(p -> List.of(PayrollResponse.from(p)))
                    .orElse(List.of());
        } else if (StringUtils.hasText(empNo)) {
            result = payrollRepository.findByEmpNo(empNo);
        } else if (StringUtils.hasText(payYm)) {
            result = payrollRepository.findByPayYm(payYm);
        } else {
            result = payrollRepository.findAll();
        }

        return result.stream().map(PayrollResponse::from).toList();
    }

    @Transactional
    public PayrollResponse save(PayrollRequest req) {
        Payroll payroll = payrollRepository
                .findByEmpNoAndPayYm(req.empNo(), req.payYm())
                .orElseGet(Payroll::new);

        payroll.setEmpNo(req.empNo());
        payroll.setPayYm(req.payYm());
        payroll.setBasePay(req.basePay());
        payroll.setAllowance(req.allowance());
        payroll.setDeduction(req.deduction());
        payroll.setNetPay(req.basePay() + req.allowance() - req.deduction());
        payroll.setPayDate(req.payDate());

        return PayrollResponse.from(payrollRepository.save(payroll));
    }

    @Transactional
    public void delete(Long id) {
        payrollRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 급여 ID: " + id));
        payrollRepository.deleteById(id);
    }
}
