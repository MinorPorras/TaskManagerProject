package com.minor.taskmanagerproject.member;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MemberRepository extends JpaRepository<Member, UUID> {
    List<Member> findByActiveTrue();
    List<Member> findByActiveFalse();
    List<Member> findByNameContainingIgnoreCaseAndActiveTrue(String name);
    List<Member> findByNameContainingIgnoreCaseAndActiveFalse(String name);
}
