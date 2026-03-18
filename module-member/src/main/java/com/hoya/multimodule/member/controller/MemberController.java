package com.hoya.multimodule.member.controller;

import com.hoya.multimodule.common.response.ApiResponse;
import com.hoya.multimodule.member.domain.Member;
import com.hoya.multimodule.member.service.MemberService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Member>> getMember(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(memberService.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Member>> createMember(@RequestBody CreateMemberRequest request) {
        Member member = memberService.create(request.name(), request.email());
        return ResponseEntity.ok(ApiResponse.ok(member));
    }

    public record CreateMemberRequest(String name, String email) {}
}
