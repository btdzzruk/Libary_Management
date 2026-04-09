package com.example.library.controller;

import com.example.library.model.request.BorrowRequest;
import com.example.library.service.BorrowRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrow-requests")
@RequiredArgsConstructor
public class BorrowRequestController {

    private final BorrowRequestService borrowRequestService;

    @PostMapping("/create")
    public ResponseEntity<ByteArrayResource> createRequest(
            @Valid @RequestBody BorrowRequest request) {

        ByteArrayResource file = borrowRequestService.createRequest(request.getCccd(), request.getBookCode());

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=borrow-request.docx")
                .header("Content-Type", "application/vnd.openxmlformats-officedocument.wordprocessingml.document")
                .body(file);
    }

    @PutMapping("/approve/{id}")
    public ResponseEntity<String> approveRequest(@PathVariable Long id) {
        borrowRequestService.approve(id);
        return ResponseEntity.ok("Duyệt phiếu thành công !");
    }

    @PutMapping("/reject/{id}")
    public ResponseEntity<String> rejectRequest(@PathVariable Long id) {

        borrowRequestService.reject(id);

        return ResponseEntity.ok("Đã từ chối phiếu !");
    }
}
