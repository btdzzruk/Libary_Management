package com.example.library.service.impl;

import com.example.library.exception.NotFoundException;
import com.example.library.model.entity.Member;
import com.example.library.model.request.MemberRequest;
import com.example.library.model.response.APIResponse;
import com.example.library.model.response.PageData;
import com.example.library.model.response.Pagination;
import com.example.library.repository.MemberRepository;
import com.example.library.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;

    @Override
    public APIResponse<PageData<Member>> findAllMember(int page, int size) {
//        Page<Member> members = memberRepository.findAll(PageRequest.of(page - 1, size));
//
//        Pagination pagination = new Pagination();
//        pagination.setCurrentPage(page);
//        pagination.setPageSize(size);
//        pagination.setTotalPages(members.getTotalPages());
//        pagination.setTotalItems(members.getTotalElements());
//
//        PageData<Member> pageData = new PageData<>();
//        pageData.setItems(members.getContent());
//        pageData.setPagination(pagination);
//
//        return new APIResponse<>(true, "Lấy danh sách thành công !", pageData);
        return null;
    }

    @Override
    public APIResponse<Member> findMemberById(Long id) {
        Member member = memberRepository.findById(id).orElse(null);

        APIResponse<Member> response = new APIResponse<>();
        if (member == null) {
            response.setSuccess(false);
            response.setMessage("Không tìm thấy thành viên với id: " + id);
        }else {
            response.setSuccess(true);
            response.setMessage("Lấy thông tin thành viên thành công !");
            response.setData(member);
        }
        return response;
    }

    @Override
    public APIResponse<Member> addMember(MemberRequest request) {
        if (memberRepository.existsByCode(request.getCode())) {
            throw new NotFoundException("Mã thành viên đã tồn tại: " + request.getCode());
        }
        if (memberRepository.existsByCccd(request.getCccd())) {
            throw new NotFoundException("CCCD đã tồn tại: " + request.getCccd());
        }
        if (memberRepository.existsByEmail(request.getEmail())) {
            throw new NotFoundException("Email đã tồn tại: " + request.getEmail());
        }
        if (memberRepository.existsByPhone(request.getPhone())) {
            throw new NotFoundException("Số điện thoại đã tồn tại: " + request.getPhone());
        }

        Member member = new Member();
        member.setCode(request.getCode());
        member.setCccd(request.getCccd());
        member.setFullName(request.getFullName());
        member.setEmail(request.getEmail());
        member.setPhone(request.getPhone());
        Member save= memberRepository.save(member);

        APIResponse<Member> response = new APIResponse<>();
        response.setSuccess(true);
        response.setMessage("Thêm thành viên thành công !");
        response.setData(save);
        return response;
    }

    @Override
    public APIResponse<Member> updateMember(Long id, MemberRequest request) {
        if (memberRepository.existsByCode(request.getCode())) {
            throw new NotFoundException("Mã thành viên đã tồn tại ! ");
        }
        if (memberRepository.existsByCccd(request.getCccd())) {
            throw new NotFoundException("CCCD đã tồn tại !");
        }
        if (memberRepository.existsByEmail(request.getEmail())) {
            throw new NotFoundException("Email đã tồn tại !");
        }
        if (memberRepository.existsByPhone(request.getPhone())) {
            throw new NotFoundException("Số điện thoại đã tồn tại !");
        }

        Member member = memberRepository.findById(id).orElseThrow(()->
                new NotFoundException("Không tìm thấy thành viên với id: " + id));

        member.setCode(request.getCode());
        member.setCccd(request.getCccd());
        member.setFullName(request.getFullName());
        member.setEmail(request.getEmail());
        member.setPhone(request.getPhone());
        memberRepository.save(member);

        APIResponse<Member> response = new APIResponse<>();
        response.setSuccess(true);
        response.setMessage("Cập nhật thành viên thành công !");
        response.setData(member);
        return response;
    }

    @Override
    public APIResponse<String> deleteMemberById(Long id) {
        Member member = memberRepository.findById(id).orElseThrow(()->
                new NotFoundException("Không tìm thấy thành viên với id: " + id));
        memberRepository.delete(member);

        APIResponse<String> response = new APIResponse<>();
        response.setSuccess(true);
        response.setMessage("Xóa thành viên thành công !");
        return response;
    }
}
