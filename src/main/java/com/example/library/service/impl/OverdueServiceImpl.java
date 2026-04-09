package com.example.library.service.impl;

import com.example.library.exception.NotFoundException;
import com.example.library.mail.MailService;
import com.example.library.model.entity.Borrow;
import com.example.library.model.entity.enums.BorrowStatus;
import com.example.library.repository.BorrowRepository;
import com.example.library.service.OverdueService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OverdueServiceImpl implements OverdueService {

    private final BorrowRepository borrowRepository;
    private final MailService mailService;

    @Override
    public void sendAllOverdue() {

        List<Borrow> borrows = borrowRepository.findByStatus(BorrowStatus.BORROWED);

        if (borrows.isEmpty()) {
            throw new NotFoundException("Không có sách đang mượn !");
        }

        for (Borrow borrow : borrows) {

            LocalDateTime now = LocalDateTime.now();
            LocalDateTime dueDate = borrow.getDueDate();

            long daysLeft = java.time.Duration.between(now, dueDate).toDays();

            String email = "hantho1107@gmail.com";
            String name = borrow.getMember().getFullName();
            String bookName = borrow.getBook().getTitle();

            String message;

            if (daysLeft > 0) {
                message = "Bạn còn " + daysLeft + " ngày để trả sách: " + bookName;
            } else if (daysLeft == 0) {
                message = "Hôm nay là hạn cuối trả sách: " + bookName;
            } else {
                message = "Bạn đã quá hạn " + Math.abs(daysLeft) + " ngày cho sách: " + bookName;
            }

            try {
                System.out.println("Gửi email tới: " + email);

                mailService.sendCustomEmail(email, name, message);

                System.out.println("Gửi thành công !");
            } catch (Exception e) {
                System.out.println("Gửi thất bại !");
                e.printStackTrace();
            }
        }
    }

    @Override
    @Transactional
    public void sendOverdueByCccd(String cccd) {

        List<Borrow> borrows = borrowRepository.findByMemberCccd(cccd);

        if (borrows.isEmpty()) {
            throw new RuntimeException("Không có phiếu mượn nào!");
        }

        boolean hasOverdue = false;

        for (Borrow borrow : borrows) {

            // chỉ xử lý BORROWED
            if (borrow.getStatus() != BorrowStatus.BORROWED) {
                continue;
            }

            // check quá hạn
            if (borrow.getDueDate().isBefore(LocalDateTime.now())) {

                hasOverdue = true;

                // update trạng thái
                borrow.setStatus(BorrowStatus.OVERDUE);

                String email = borrow.getMember().getEmail();
                String name = borrow.getMember().getFullName();
                String bookName = borrow.getBook().getTitle();

                mailService.sendOverdueEmail(email, name, bookName);
            }
        }

        if (!hasOverdue) {
            throw new NotFoundException("Không có sách nào quá hạn !");
        }

        borrowRepository.saveAll(borrows);
    }
}
