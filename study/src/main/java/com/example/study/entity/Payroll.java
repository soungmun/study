package com.example.study.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "hr_payroll")
@Getter
@Setter
@NoArgsConstructor
public class Payroll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "emp_no", nullable = false, length = 20)
    private String empNo;

    // 급여연월 (YYYY-MM)
    @Column(name = "pay_ym", nullable = false, length = 7)
    private String payYm;

    @Column(name = "base_pay", nullable = false)
    private Long basePay;

    @Column(nullable = false)
    private Long allowance;

    @Column(nullable = false)
    private Long deduction;

    @Column(name = "net_pay", nullable = false)
    private Long netPay;

    @Column(name = "pay_date")
    private LocalDate payDate;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
