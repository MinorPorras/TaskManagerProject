package com.minor.taskmanagerproject.member.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Necessary information to create or update a member")
public record MemberRequest(
        @Schema(description = "Member's name")
        @NotBlank(message = "Name is required")
        @Size(min = 1, max = 30, message = "Name must be between 2 and 30 characters")
        String name,
        @Schema(description = "Member's last name")
        @NotBlank(message = "Last name is required")
        @Size(min = 1, max = 60, message = "Last name must be between 2 and 60 characters")
        String lastName,
        @Schema(description = "Member's speciality")
        @Size(max = 50, message = "Speciality must be less than 50 characters")
        String speciality,
        @Schema(description = "Member's phone number")
        @Pattern(
                regexp = "^\\+[1-9][0-9]{0,14}$",
                message = "Phone must use international format"
        )
        @Size(max = 16, message = "Phone number must not exceed 16 characters")
        String phone
) {
}
