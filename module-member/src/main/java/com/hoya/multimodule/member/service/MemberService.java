package com.hoya.multimodule.member.service;

import com.hoya.multimodule.common.exception.BusinessException;
import com.hoya.multimodule.common.exception.ErrorCode;
import com.hoya.multimodule.member.domain.Member;
import com.hoya.multimodule.member.dto.response.MemberResponse;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class MemberService {

    private final ConcurrentHashMap<Long, Member> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public MemberResponse findById(Long id) {
        Member member = store.get(id);
        if (member == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        return new MemberResponse(member.getId(), member.getName(), member.getEmail());
    }

    public MemberResponse create(String name, String email) {
        Long id = idGenerator.getAndIncrement();
        Member member = new Member(id, name, email);
        store.put(id, member);
        return new MemberResponse(member.getId(), member.getName(), member.getEmail());
    }
}
