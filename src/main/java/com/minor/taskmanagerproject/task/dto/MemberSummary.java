package com.minor.taskmanagerproject.task.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

public record MemberSummary(
        @Schema(description = "The unique identifier of the member")
        UUID id,
        @Schema(description = "The complete name of the member, including first and last name")
        String completeName,
        @Schema(description = "The speciality of the member")
        String speciality,
        @Schema(description = "The phone number of the member")
        String phone
) {
}
