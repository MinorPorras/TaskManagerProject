package com.minor.taskmanagerproject.member;

import com.minor.taskmanagerproject.member.dto.MemberRequest;
import com.minor.taskmanagerproject.member.exception.MemberAlreadyActiveException;
import com.minor.taskmanagerproject.member.exception.MemberAlreadyInactiveException;
import com.minor.taskmanagerproject.member.exception.MemberNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class MemberService {
    private final MemberRepository memberRepository;
    private final MemberMapper memberMapper;

    public MemberService(MemberRepository memberRepository, MemberMapper memberMapper) {
        this.memberRepository = memberRepository;
        this.memberMapper = memberMapper;
    }

    @Transactional(readOnly = true)
    public Member getById(UUID id){
        return memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public List<Member> getAllActiveMembers(){
        return memberRepository.findByActiveTrue();
    }

    @Transactional(readOnly = true)
    public List<Member> searchActiveByName(String name){
        return memberRepository.findByNameContainingIgnoreCaseAndActiveTrue(name);
    }

    @Transactional(readOnly = true)
    public List<Member> getAllInactiveMembers(){
        return memberRepository.findByActiveFalse();
    }

    @Transactional(readOnly = true)
    public List<Member> searchInactiveByName(String name){
        return memberRepository.findByNameContainingIgnoreCaseAndActiveFalse(name);
    }

    @Transactional
    public Member create(MemberRequest dto){
        return memberRepository.save(memberMapper.toEntity(dto));
    }

    @Transactional
    public Member update(UUID id, MemberRequest dto){
        var entity = getById(id);
        entity.setName(dto.name());
        entity.setLastName(dto.lastName());
        entity.setSpeciality(dto.speciality());
        entity.setPhoneNumber(dto.phone());
        return memberRepository.save(entity);
    }

    @Transactional
    public void delete(UUID id){
        var entity = getById(id);
        if (!entity.isActive()) throw new MemberAlreadyInactiveException();
        entity.setActive(false);
    }

    @Transactional
    public Member restore(UUID id){
        var entity = getById(id);
        if (entity.isActive()) throw new MemberAlreadyActiveException();
        entity.setActive(true);
        return entity;
    }
}