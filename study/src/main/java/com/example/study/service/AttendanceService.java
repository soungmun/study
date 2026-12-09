package com.example.study.service;

import com.example.study.dto.request.AttendanceRequest;
import com.example.study.dto.response.AttendanceResponse;
import com.example.study.entity.Attendance;
import com.example.study.repository.AttendanceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    public List<AttendanceResponse> search(String empNo, LocalDate from, LocalDate to) {
        List<Attendance> result;

        if (StringUtils.hasText(empNo) && from != null && to != null) {
            result = attendanceRepository.findByEmpNoAndWorkDateBetween(empNo, from, to);
        } else if (StringUtils.hasText(empNo)) {
            result = attendanceRepository.findByEmpNo(empNo);
        } else if (from != null && to != null) {
            result = attendanceRepository.findByWorkDateBetween(from, to);
        } else {
            result = attendanceRepository.findAll();
        }

        return result.stream().map(AttendanceResponse::from).toList();
    }

    @Transactional
    public AttendanceResponse save(AttendanceRequest req) {
        Attendance att = attendanceRepository
                .findByEmpNoAndWorkDate(req.empNo(), req.workDate())
                .orElseGet(Attendance::new);

        att.setEmpNo(req.empNo());
        att.setWorkDate(req.workDate());
        att.setInTime(req.inTime());
        att.setOutTime(req.outTime());
        att.setAttendType(StringUtils.hasText(req.attendType()) ? req.attendType() : "정상");
        att.setNote(req.note());

        return AttendanceResponse.from(attendanceRepository.save(att));
    }

    @Transactional
    public void delete(Long id) {
        attendanceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 근태 ID: " + id));
        attendanceRepository.deleteById(id);
    }
}
