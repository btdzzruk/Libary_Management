package com.example.library.controller;

import com.example.library.service.BorrowService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrows")
@RequiredArgsConstructor
public class BorrowController {

    private final BorrowService borrowService;

    @GetMapping("/export/{id}")
    public ResponseEntity<ByteArrayResource> export(@PathVariable Long id) {

        ByteArrayResource file = borrowService.exportBorrow(id);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=borrow.docx")
                .header("Content-Type", "application/vnd.openxmlformats-officedocument.wordprocessingml.document")
                .body(file);
    }

    @PutMapping("/return/{id}")
    public ResponseEntity<String> returnBook(@PathVariable Long id) {
        borrowService.returnBook(id);
        return ResponseEntity.ok("Trả sách thành công !");
    }

    @GetMapping("/history/export/{memberId}")
    public ResponseEntity<ByteArrayResource> exportHistory(@PathVariable Long memberId) {

        ByteArrayResource file = borrowService.exportBorrowHistory(memberId);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=history-" + memberId + ".docx")
                .header("Content-Type", "application/vnd.openxmlformats-officedocument.wordprocessingml.document")
                .body(file);
    }
}