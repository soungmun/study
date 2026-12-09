package com.example.study.repository;

import com.example.study.entity.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PayrollRepository extends JpaRepository<Payroll, Long> {

    List<Payroll> findByEmpNo(String empNo);

    List<Payroll> findByPayYm(String payYm);

    Optional<Payroll> findByEmpNoAndPayYm(String empNo, String payYm);
}
