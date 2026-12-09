package com.example.study.repository;

import com.example.study.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmpNo(String empNo);

    boolean existsByEmpNo(String empNo);

    List<Employee> findByEmpNmContainingAndStatus(String empNm, String status);

    List<Employee> findByEmpNmContaining(String empNm);

    List<Employee> findByDeptCdAndStatus(String deptCd, String status);

    List<Employee> findByDeptCd(String deptCd);

    List<Employee> findByStatus(String status);
}
