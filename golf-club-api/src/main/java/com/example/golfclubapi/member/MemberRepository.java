package com.example.golfclubapi.member;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository 
public interface MemberRepository extends JpaRepository<Member, Long> {

    Iterable<Member> findMemberByMemberName(String memberName);

    Iterable<Member> findMemberByMembershipType(String membershipType);

    Iterable<Member> findMemberByMemberPhone(String memberPhone);
}
