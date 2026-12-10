package com.example.study.service;

import com.example.study.dto.request.LeaveRequest;
import com.example.study.dto.response.LeaveResponse;
import com.example.study.entity.Leave;
import com.example.study.repository.LeaveRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LeaveService {

    private final LeaveRepository leaveRepository;

    public LeaveService(LeaveRepository leaveRepository) {
        this.leaveRepository = leaveRepository;
    }

    // 조건에 따라 동적으로 쿼리 분기 (사번+상태 / 사번만 / 상태만 / 전체)
    public List<LeaveResponse> search(String empNo, String status) {
        List<Leave> result;

        if (StringUtils.hasText(empNo) && StringUtils.hasText(status)) {
            result = leaveRepository.findByEmpNoAndStatus(empNo, status);
        } else if (StringUtils.hasText(empNo)) {
            result = leaveRepository.findByEmpNo(empNo);
        } else if (StringUtils.hasText(status)) {
            result = leaveRepository.findByStatus(status);
        } else {
            result = leaveRepository.findAll();
        }

        return result.stream().map(LeaveResponse::from).toList();
    }

    // 신규 휴가 신청 - 초기 상태는 엔티티 기본값(신청)으로 설정됨
    @Transactional
    public LeaveResponse apply(LeaveRequest req) {
        Leave leave = new Leave();
        leave.setEmpNo(req.empNo());
        leave.setLeaveType(req.leaveType());
        leave.setStartDate(req.startDate());
        leave.setEndDate(req.endDate());
        leave.setUseDays(req.useDays());
        leave.setReason(req.reason());
        // save 후 반환된 엔티티(id 포함)를 DTO로 변환해서 반환
        return LeaveResponse.from(leaveRepository.save(leave));
    }

    // 휴가 승인 - 상태를 "승인"으로 변경하고 승인자/승인일시 기록
    @Transactional
    public LeaveResponse approve(Long id, String approverNo) {
        Leave leave = leaveRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 휴가 신청 ID: " + id));
        leave.setStatus("승인");
        leave.setApproverNo(approverNo);
        leave.setApprovedAt(LocalDateTime.now());
        return LeaveResponse.from(leaveRepository.save(leave));
    }

    // 휴가 반려 - 상태를 "반려"로 변경하고 반려자/처리일시 기록
    @Transactional
    public LeaveResponse reject(Long id, String approverNo) {
        Leave leave = leaveRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 휴가 신청 ID: " + id));
        leave.setStatus("반려");
        leave.setApproverNo(approverNo);
        leave.setApprovedAt(LocalDateTime.now());
        return LeaveResponse.from(leaveRepository.save(leave));
    }

    // 휴가 내용 수정 - 사번/상태는 변경하지 않고 신청 내용만 갱신
    @Transactional
    public LeaveResponse update(Long id, LeaveRequest req) {
        Leave leave = leaveRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 휴가 신청 ID: " + id));
        leave.setLeaveType(req.leaveType());
        leave.setStartDate(req.startDate());
        leave.setEndDate(req.endDate());
        leave.setUseDays(req.useDays());
        leave.setReason(req.reason());
        return LeaveResponse.from(leaveRepository.save(leave));
    }

    // 휴가 삭제 - 존재 여부 확인 후 삭제 (없으면 예외 발생)
    @Transactional
    public void delete(Long id) {
        leaveRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 휴가 신청 ID: " + id));
        leaveRepository.deleteById(id);
    }
}
