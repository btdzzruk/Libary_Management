package com.example.library.controller;

import com.example.library.model.entity.Member;
import com.example.library.model.request.MemberRequest;
import com.example.library.model.response.APIResponse;
import com.example.library.model.response.PageData;
import com.example.library.model.response.Pagination;
import com.example.library.repository.MemberRepository;
import com.example.library.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;
    private final MemberRepository memberRepository;

    @GetMapping
    public ResponseEntity<APIResponse<PageData<Member>>> getAllMembers(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size
    ) {
        Page<Member> members = memberRepository.findAll(PageRequest.of(page - 1, size));

        Pagination pagination = new Pagination();
        pagination.setCurrentPage(page);
        pagination.setPageSize(size);
        pagination.setTotalPages(members.getTotalPages());
        pagination.setTotalItems(members.getTotalElements());

        PageData<Member> pageData = new PageData<>();
        pageData.setItems(members.getContent());
        pageData.setPagination(pagination);

        APIResponse<PageData<Member>> response = new APIResponse<>();
        response.setSuccess(true);
        response.setMessage("Lấy danh sách thành viên thành công !");
        response.setData(pageData);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<Member>> getMemberById(@PathVariable Long id) {
        return new ResponseEntity<>(memberService.findMemberById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<APIResponse<Member>> createMember(@Valid @RequestBody MemberRequest dto) {
        return new ResponseEntity<>(memberService.addMember(dto), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<Member>> updateMember(@PathVariable Long id, @RequestBody MemberRequest dto) {
        return new ResponseEntity<>(memberService.updateMember(id, dto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<String>> deleteMember(@PathVariable Long id) {
        return new ResponseEntity<>(memberService.deleteMemberById(id), HttpStatus.OK);
    }
}
