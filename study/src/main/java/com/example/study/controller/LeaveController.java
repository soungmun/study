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

    @GetMapping("/list")
    public List<LeaveResponse> list(
            @RequestParam(required = false) String empNo,
            @RequestParam(required = false) String status) {
        return leaveService.search(empNo, status);
    }

    @PostMapping("/apply")
    public LeaveResponse apply(@Valid @RequestBody LeaveRequest request) {
        return leaveService.apply(request);
    }

    @PutMapping("/update/{id}")
    public LeaveResponse update(@PathVariable Long id,
                                @Valid @RequestBody LeaveRequest request) {
        return leaveService.update(id, request);
    }

    @PutMapping("/approve/{id}")
    public LeaveResponse approve(@PathVariable Long id,
                                 @RequestParam String approverNo) {
        return leaveService.approve(id, approverNo);
    }

    @PutMapping("/reject/{id}")
    public LeaveResponse reject(@PathVariable Long id,
                                @RequestParam String approverNo) {
        return leaveService.reject(id, approverNo);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        leaveService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
