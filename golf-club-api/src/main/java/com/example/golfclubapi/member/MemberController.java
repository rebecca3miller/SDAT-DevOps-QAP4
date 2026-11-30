package com.example.golfclubapi.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @PostMapping()
    public ResponseEntity<String> saveNewMember(@RequestBody Member member) {
        return ResponseEntity.ok(memberService.saveMember(member));
    }

    @GetMapping("/getAllMembers")
    public ResponseEntity<Iterable<Member>> getAllMembers() {
        return ResponseEntity.ok(memberService.getAllMembers());
    }

    @GetMapping("/{memberId}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long memberId) {
        return ResponseEntity.of(memberService.getMemberById(memberId));
    }

    @GetMapping("/searchByName/{memberName}")
    public ResponseEntity<Iterable<Member>> findByName(@PathVariable String memberName) {
        return ResponseEntity.ok(memberService.findByName(memberName));
    }

    @GetMapping("/searchByMembershipType/{membershipType}")
    public ResponseEntity<Iterable<Member>> findByMembershipType(@PathVariable String membershipType) {
        return ResponseEntity.ok(memberService.findByMembershipType(membershipType));
    }

    @GetMapping("/searchByPhone/{memberPhone}")
    public ResponseEntity<Iterable<Member>> findByPhone(@PathVariable String memberPhone) {
        return ResponseEntity.ok(memberService.findByPhone(memberPhone));
    }
}
