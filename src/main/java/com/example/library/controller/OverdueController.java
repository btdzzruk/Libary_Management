package com.example.library.controller;

import com.example.library.service.OverdueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/overdue")
@RequiredArgsConstructor
public class OverdueController {

    private final OverdueService overdueService;

    @PostMapping("/send-all")
    public ResponseEntity<String> sendAll() {
        overdueService.sendAllOverdue();
        return ResponseEntity.ok("Đã gửi thông báo quá hạn cho tất cả người dùng !");
    }

    @PostMapping("/send-by-cccd")
    public ResponseEntity<String> sendByCccd(@RequestParam String cccd) {

        overdueService.sendOverdueByCccd(cccd);

        return ResponseEntity.ok("Đã gửi mail quá hạn cho người dùng !");
    }
}
