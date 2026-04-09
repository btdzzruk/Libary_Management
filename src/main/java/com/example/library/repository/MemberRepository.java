package com.example.library.repository;

import com.example.library.model.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {

    boolean existsByCode(String code);

    boolean existsByCccd(String cccd);

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);

    Optional<Member> findByCccd(String cccd);
}
