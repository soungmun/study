package com.example.study.repository;

import com.example.study.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    List<Attendance> findByEmpNo(String empNo);

    List<Attendance> findByEmpNoAndWorkDateBetween(String empNo, LocalDate from, LocalDate to);

    List<Attendance> findByWorkDateBetween(LocalDate from, LocalDate to);

    Optional<Attendance> findByEmpNoAndWorkDate(String empNo, LocalDate workDate);
}
