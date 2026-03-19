package com.hoya.multimodule.member.controller;

import com.hoya.multimodule.common.response.ApiResponse;
import com.hoya.multimodule.member.dto.request.CreateMemberRequest;
import com.hoya.multimodule.member.dto.response.MemberResponse;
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
    public ResponseEntity<ApiResponse<MemberResponse>> getMember(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(memberService.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<MemberResponse>> createMember(@RequestBody CreateMemberRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(memberService.create(request.name(), request.email())));
    }
}
