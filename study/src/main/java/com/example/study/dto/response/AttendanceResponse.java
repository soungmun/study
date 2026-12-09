package com.example.study.dto.response;

import com.example.study.entity.Attendance;

import java.time.LocalDate;
import java.time.LocalTime;

public record AttendanceResponse(
        Long id,
        String empNo,
        LocalDate workDate,
        LocalTime inTime,
        LocalTime outTime,
        String attendType,
        String note
) {
    public static AttendanceResponse from(Attendance a) {
        return new AttendanceResponse(
                a.getId(), a.getEmpNo(), a.getWorkDate(),
                a.getInTime(), a.getOutTime(),
                a.getAttendType(), a.getNote()
        );
    }
}
