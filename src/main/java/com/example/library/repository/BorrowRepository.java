package com.example.library.repository;

import com.example.library.model.entity.Borrow;
import com.example.library.model.entity.enums.BorrowStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BorrowRepository extends JpaRepository<Borrow, Long> {

    long countByMemberIdAndStatus(Long memberId, BorrowStatus status);

    List<Borrow> findByStatus(BorrowStatus status);

    List<Borrow> findByMemberCccd(String cccd);

    List<Borrow> findByMemberId(Long memberId);
}
