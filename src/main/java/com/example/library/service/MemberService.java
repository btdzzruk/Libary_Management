package com.example.library.service;

import com.example.library.model.entity.Member;
import com.example.library.model.request.MemberRequest;
import com.example.library.model.response.APIResponse;
import com.example.library.model.response.PageData;

public interface MemberService {

    APIResponse<PageData<Member>> findAllMember(int page, int size);

    APIResponse<Member> findMemberById(Long id);

    APIResponse<Member> addMember(MemberRequest request);

    APIResponse<Member> updateMember(Long id, MemberRequest request);

    APIResponse<String> deleteMemberById(Long id);
}
