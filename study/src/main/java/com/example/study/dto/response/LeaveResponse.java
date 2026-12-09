package com.example.study.dto.response;

import com.example.study.entity.Leave;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record LeaveResponse(
        Long id,
        String empNo,
        String leaveType,
        LocalDate startDate,
        LocalDate endDate,
        Double useDays,
        String reason,
        String status,
        String approverNo,
        LocalDateTime approvedAt
) {
    public static LeaveResponse from(Leave l) {
        return new LeaveResponse(
                l.getId(), l.getEmpNo(), l.getLeaveType(),
                l.getStartDate(), l.getEndDate(), l.getUseDays(),
                l.getReason(), l.getStatus(),
                l.getApproverNo(), l.getApprovedAt()
        );
    }
}
