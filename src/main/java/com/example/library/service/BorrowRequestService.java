package com.example.library.service;

import org.springframework.core.io.ByteArrayResource;

public interface BorrowRequestService {

    ByteArrayResource createRequest(String cccd, String bookCode);

    void approve(Long id);

    void reject(Long id);
}
