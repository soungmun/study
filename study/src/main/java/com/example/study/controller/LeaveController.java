package com.example.study.controller;

import com.example.study.dto.request.LeaveRequest;
import com.example.study.dto.response.LeaveResponse;
import com.example.study.service.LeaveService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hr/lev")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    // 휴가 목록 조회 - 사번/상태 조건은 선택적
    @GetMapping("/list")
    public List<LeaveResponse> list(
            @RequestParam(required = false) String empNo,
            @RequestParam(required = false) String status) {
        return leaveService.search(empNo, status);
    }

    // 휴가 신청 - 요청 본문을 JSON으로 받아 신규 등록
    @PostMapping("/apply")
    public LeaveResponse apply(@Valid @RequestBody LeaveRequest request) {
        return leaveService.apply(request);
    }

    // 휴가 수정 - ID로 대상 특정, 요청 본문으로 내용 갱신
    @PutMapping("/update/{id}")
    public LeaveResponse update(@PathVariable Long id,
                                @Valid @RequestBody LeaveRequest request) {
        return leaveService.update(id, request);
    }

    // 휴가 승인 - 승인자 사번을 쿼리 파라미터로 전달
    @PutMapping("/approve/{id}")
    public LeaveResponse approve(@PathVariable Long id,
                                 @RequestParam String approverNo) {
        return leaveService.approve(id, approverNo);
    }

    // 휴가 반려 - 반려자 사번을 쿼리 파라미터로 전달
    @PutMapping("/reject/{id}")
    public LeaveResponse reject(@PathVariable Long id,
                                @RequestParam String approverNo) {
        return leaveService.reject(id, approverNo);
    }

    // 휴가 삭제 - 성공 시 204 No Content 반환
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        leaveService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
