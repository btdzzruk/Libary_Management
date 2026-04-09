package com.example.library.service;

import com.example.library.model.entity.Borrow;
import org.springframework.core.io.ByteArrayResource;

import java.util.List;

public interface BorrowService {

    ByteArrayResource exportBorrow(Long borrowId);

    void returnBook(Long borrowId);

    ByteArrayResource exportBorrowHistory(Long memberId);
}
