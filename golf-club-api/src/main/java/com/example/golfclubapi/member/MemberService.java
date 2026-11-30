package com.example.golfclubapi.member;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MemberService {

    @Autowired
    private MemberRepository memberRepository;

    public String saveMember(Member member) {
        memberRepository.save(member);
        return "Member saved successfully";
    }

    public Optional<Member> getMemberById(Long memberId) {
        return memberRepository.findById(memberId);
    }

    public Iterable<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public Iterable<Member> findByName(String memberName) {
        return memberRepository.findMemberByMemberName(memberName);
    }

    public Iterable<Member> findByMembershipType(String membershipType) {
        return memberRepository.findMemberByMembershipType(membershipType);
    }

    public Iterable<Member> findByPhone(String memberPhone) {
        return memberRepository.findMemberByMemberPhone(memberPhone);
    }
}
