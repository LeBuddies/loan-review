package com.lebuddies.loanreview.controller;

import com.lebuddies.loanreview.domain.Member;
import com.lebuddies.loanreview.dto.MemberCreateRequest;
import com.lebuddies.loanreview.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class MemberController {
    private final MemberRepository memberRepository;

    @PostMapping("/members")
    public Long createMember(@RequestBody MemberCreateRequest memberCreateRequest) {
        Member member = new Member(memberCreateRequest.getLoginId(), memberCreateRequest.getPassword(), memberCreateRequest.getName(), memberCreateRequest.getRole());
        memberRepository.save(member);
        return member.getId();
    }
}
