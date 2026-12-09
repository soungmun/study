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

    @Transactional
    public LeaveResponse apply(LeaveRequest req) {
        Leave leave = new Leave();
        leave.setEmpNo(req.empNo());
        leave.setLeaveType(req.leaveType());
        leave.setStartDate(req.startDate());
        leave.setEndDate(req.endDate());
        leave.setUseDays(req.useDays());
        leave.setReason(req.reason());
        return LeaveResponse.from(leaveRepository.save(leave));
    }

    @Transactional
    public LeaveResponse approve(Long id, String approverNo) {
        Leave leave = leaveRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 휴가 신청 ID: " + id));
        leave.setStatus("승인");
        leave.setApproverNo(approverNo);
        leave.setApprovedAt(LocalDateTime.now());
        return LeaveResponse.from(leaveRepository.save(leave));
    }

    @Transactional
    public LeaveResponse reject(Long id, String approverNo) {
        Leave leave = leaveRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 휴가 신청 ID: " + id));
        leave.setStatus("반려");
        leave.setApproverNo(approverNo);
        leave.setApprovedAt(LocalDateTime.now());
        return LeaveResponse.from(leaveRepository.save(leave));
    }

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

    @Transactional
    public void delete(Long id) {
        leaveRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 휴가 신청 ID: " + id));
        leaveRepository.deleteById(id);
    }
}
