package com.example.library.service.impl;

import com.example.library.exception.NotFoundException;
import com.example.library.model.entity.Book;
import com.example.library.model.entity.Borrow;
import com.example.library.model.entity.BorrowRequest;
import com.example.library.model.entity.Member;
import com.example.library.model.entity.enums.BorrowRequestStatus;
import com.example.library.model.entity.enums.BorrowStatus;
import com.example.library.repository.BookRepository;
import com.example.library.repository.BorrowRepository;
import com.example.library.repository.BorrowRequestRepository;
import com.example.library.repository.MemberRepository;
import com.example.library.service.BorrowRequestService;
import com.example.library.word.BorrowRequestWordExporter;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BorrowRequestServiceImpl implements BorrowRequestService {

    private final BorrowRequestRepository repository;
    private final BorrowRepository borrowRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BorrowRequestWordExporter exporter;

    @Override
    public ByteArrayResource createRequest(String cccd, String bookCode) {
        Book book = bookRepository.findByCode(bookCode)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy sách với mã: " + bookCode));
        Member member = memberRepository.findByCccd(cccd)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy member với CCCD: " + cccd));

        BorrowRequest request = new BorrowRequest();
        request.setCode(book.getCode());
        request.setCccd(cccd);
        request.setFullName(member.getFullName());
        request.setBookCode(bookCode);
        request.setStatus(BorrowRequestStatus.PENDING);

        BorrowRequest result = repository.save(request);
        return exporter.export(result);
    }

    @Transactional
    @Override
    public void approve(Long id) {
        BorrowRequest request = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy phiếu yêu cầu với id: " + id));
        if (request.getStatus().equals(BorrowRequestStatus.APPROVED)) {
            throw new RuntimeException("Phiếu đã được duyệt trước đó !");
        }

        Member member = memberRepository.findByCccd(request.getCccd())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy member với CCCD: " + request.getCccd()));
        Book book = bookRepository.findByCode(request.getBookCode())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy sách với mã: " + request.getBookCode()));

       long borowCount = borrowRepository.countByMemberIdAndStatus(member.getId(), BorrowStatus.BORROWED);
       if (book.getQuantity() <= 0) {
           throw new NotFoundException("Sách đã hết !");
       }
       if (borowCount >= 3) {
           throw new NotFoundException("Thành viên đã mượn 3 cuốn sách, không thể mượn thêm !");
       }

       Borrow borrow = new Borrow();
       borrow.setBorrowDate(LocalDateTime.now());
       borrow.setDueDate(LocalDateTime.now().plusDays(7));
       borrow.setStatus(BorrowStatus.BORROWED);
       borrow.setMember(member);
       borrow.setBook(book);
       borrow.setRequest(request);
       borrowRepository.save(borrow);

       book.setQuantity(book.getQuantity() - 1);
       bookRepository.save(book);

       request.setStatus(BorrowRequestStatus.APPROVED);
       repository.save(request);
    }

    @Override
    public void reject(Long id) {
        BorrowRequest request = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy phiếu yêu cầu với id: " + id));
        if (!request.getStatus().equals(BorrowRequestStatus.PENDING)) {
            throw new NotFoundException("Phiếu đã được từ xử lý trước đó !");
        }
        request.setStatus(BorrowRequestStatus.REJECTED);
        repository.save(request);
    }
}
