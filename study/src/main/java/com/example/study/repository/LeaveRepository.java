package com.example.study.repository;

import com.example.study.entity.Leave;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRepository extends JpaRepository<Leave, Long> {

    List<Leave> findByEmpNo(String empNo);

    List<Leave> findByEmpNoAndStatus(String empNo, String status);

    List<Leave> findByStatus(String status);
}
