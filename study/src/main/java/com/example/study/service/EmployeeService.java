package com.example.study.service;

import com.example.study.dto.request.EmployeeRequest;
import com.example.study.dto.response.EmployeeResponse;
import com.example.study.entity.Employee;
import com.example.study.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<EmployeeResponse> search(String empNm, String deptCd, String status) {
        List<Employee> result;

        boolean hasName = StringUtils.hasText(empNm);
        boolean hasDept = StringUtils.hasText(deptCd);
        boolean hasStatus = StringUtils.hasText(status);

        if (hasName && hasStatus) {
            result = employeeRepository.findByEmpNmContainingAndStatus(empNm, status);
        } else if (hasName) {
            result = employeeRepository.findByEmpNmContaining(empNm);
        } else if (hasDept && hasStatus) {
            result = employeeRepository.findByDeptCdAndStatus(deptCd, status);
        } else if (hasDept) {
            result = employeeRepository.findByDeptCd(deptCd);
        } else if (hasStatus) {
            result = employeeRepository.findByStatus(status);
        } else {
            result = employeeRepository.findAll();
        }

        return result.stream().map(EmployeeResponse::from).toList();

    }

    public EmployeeResponse findByEmpNo(String empNo) {
        return employeeRepository.findByEmpNo(empNo)
                .map(EmployeeResponse::from)

                        .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사번입니다: " + empNo));
    }

    @Transactional
    public EmployeeResponse save(EmployeeRequest req) {
        Employee emp = employeeRepository.findByEmpNo(req.empNo())
                .orElseGet(Employee::new);

        emp.setEmpNo(req.empNo());
        emp.setEmpNm(req.empNm());
        emp.setDeptCd(req.deptCd());
        emp.setDeptNm(req.deptNm());
        emp.setPosCd(req.posCd());
        emp.setPosNm(req.posNm());
        emp.setEmail(req.email());
        emp.setPhone(req.phone());
        emp.setHireDate(req.hireDate());
        if (StringUtils.hasText(req.status())) emp.setStatus(req.status());

        return EmployeeResponse.from(employeeRepository.save(emp));
    }

    @Transactional
    public void delete(String empNo) {
        Employee emp = employeeRepository.findByEmpNo(empNo)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사번입니다: " + empNo));
        employeeRepository.delete(emp);
    }
}
