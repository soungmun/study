package com.example.study.repository;

import com.example.study.entity.Leave;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRepository extends JpaRepository<Leave, Long> {

    // 사번으로 해당 직원의 휴가 신청 목록 조회
    List<Leave> findByEmpNo(String empNo);

    // 사번 + 상태(신청/승인/반려)두 조건으로 조회
    List<Leave> findByEmpNoAndStatus(String empNo, String status);

    // 상태(신청/승인/반려)로 전체 조회
    List<Leave> findByStatus(String status);
}
