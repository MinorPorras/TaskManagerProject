package com.minor.taskmanagerproject.member;

import com.minor.taskmanagerproject.member.dto.MemberRequest;
import com.minor.taskmanagerproject.member.dto.MemberResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MemberMapper {
    public Member toEntity(MemberRequest dto){
        var entity = new Member(dto.name(), dto.lastName());
        entity.setSpeciality(dto.speciality());
        entity.setPhoneNumber(dto.phone());
        return entity;
    }

    public MemberResponse toResponse(Member entity){
        return new MemberResponse(
                entity.getId(),
                entity.getName(),
                entity.getLastName(),
                entity.getSpeciality(),
                entity.getPhoneNumber(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                entity.isActive());
    }

    public List<MemberResponse> toResponse(List<Member> entities){
        return entities.stream().map(this::toResponse).toList();
    }
}
