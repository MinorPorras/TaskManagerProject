package com.minor.taskmanagerproject.member.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

@Schema(description = "Response dto with all member information")
public record MemberResponse(
        @Schema(description = "Member id")
        UUID id,
        @Schema(description = "Member name")
        String name,
        @Schema(description = "Member last name")
        String lastName,
        @Schema(description = "Member speciality")
        String speciality,
        @Schema(description = "Normalized Member phone")
        String phone,
        @Schema(description = "Moment of the initial creation if the member")
        Instant createdAt,
        @Schema(description = "Last time this member was updated")
        Instant updatedAt,
        @Schema(description = "Member is active")
        boolean active
) {
}
