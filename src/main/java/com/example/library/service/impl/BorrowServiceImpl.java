package com.example.library.service.impl;

import com.example.library.exception.NotFoundException;
import com.example.library.model.entity.Book;
import com.example.library.model.entity.Borrow;
import com.example.library.model.entity.enums.BorrowStatus;
import com.example.library.repository.BookRepository;
import com.example.library.repository.BorrowRepository;
import com.example.library.service.BorrowService;
import com.example.library.word.BorrowHistoryWordExporter;
import com.example.library.word.BorrowWordExporter;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BorrowServiceImpl implements BorrowService {

    private final BorrowRepository borrowRepository;
    private final BookRepository bookRepository;
    private final BorrowWordExporter exporter;
    private final BorrowHistoryWordExporter historyExporter;

    @Override
    public ByteArrayResource exportBorrow(Long borrowId) {
        Borrow borrow = borrowRepository.findById(borrowId)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy phiếu mượn với ID: " +  borrowId));
        return exporter.export(borrow);
    }

    @Override
    public void returnBook(Long borrowId) {
        Borrow borrow = borrowRepository.findById(borrowId)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy phiếu mượn với ID: " +  borrowId));
        if (borrow.getStatus() == BorrowStatus.RETURNED) {
            throw new NotFoundException("Sách đã được trả trước đó!");
        }
        borrow.setReturnDate(LocalDateTime.now());
        borrow.setStatus(BorrowStatus.RETURNED);
        borrowRepository.save(borrow);

        Book book = borrow.getBook();
        book.setQuantity(book.getQuantity() + 1);
        bookRepository.save(book);
    }

    @Override
    public ByteArrayResource exportBorrowHistory(Long memberId) {
        List<Borrow> borrows = borrowRepository.findByMemberId(memberId);

        if (borrows.isEmpty()) {
            throw new NotFoundException("Không tìm thấy lịch sử mượn cho thành viên với ID: " + memberId);
        }
        return historyExporter.export(borrows);
    }
}
