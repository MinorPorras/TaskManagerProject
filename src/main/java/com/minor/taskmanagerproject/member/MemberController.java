package com.minor.taskmanagerproject.member;

import com.minor.taskmanagerproject.common.exception.ErrorResponse;
import com.minor.taskmanagerproject.member.dto.MemberRequest;
import com.minor.taskmanagerproject.member.dto.MemberResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@Tag(name = "Members", description = "API endpoints for managing members")
@RestController
@RequestMapping("/members")
public class MemberController {
    private final MemberService memberService;
    private final MemberMapper memberMapper;

    public MemberController(MemberService memberService, MemberMapper memberMapper) {
        this.memberService = memberService;
        this.memberMapper = memberMapper;
    }

    @Operation(
            operationId = "getAllActiveMembers",
            summary = "Get all active members",
            description = "Returns a list of all active members"
    )
    @ApiResponse(
            responseCode = "200",
            description = "List of active members",
            content = @Content(
                    mediaType = "application/json",
                    array = @ArraySchema(schema = @Schema(implementation = MemberResponse.class))
            )
    )
    @GetMapping
    public ResponseEntity<List<MemberResponse>> getAllMembers() {
        return ResponseEntity.ok(memberMapper.toResponse(memberService.getAllActiveMembers()));
    }

    @Operation(
            operationId = "searchActiveMembersByName",
            summary = "Search active members by name",
            description = "Returns a list of active members whose name contains the given string"
    )
    @ApiResponse(
            responseCode = "200",
            description = "List of active members",
            content = @Content(
                    mediaType = "application/json",
                    array = @ArraySchema(schema = @Schema(implementation = MemberResponse.class))
            )
    )
    @GetMapping("/search")
    public ResponseEntity<List<MemberResponse>> searchMemberByName(
            @Parameter(
                    description = "The name to search for",
                    required = true,
                    example = "John"
            )
            @RequestParam String name) {
        return ResponseEntity.ok(memberMapper.toResponse(memberService.searchActiveByName(name)));
    }

    @Operation(
            operationId = "getAllMembersInTrash",
            summary = "Get all members in trash",
            description = "Returns a list of inactive members"
    )
    @ApiResponse(
            responseCode = "200",
            description = "List of inactive members",
            content = @Content(
                    mediaType = "application/json",
                    array = @ArraySchema(schema = @Schema(implementation = MemberResponse.class))
            )
    )
    @GetMapping("/trash")
    public ResponseEntity<List<MemberResponse>> getAllMembersInTrash() {
        return ResponseEntity.ok(memberMapper.toResponse(memberService.getAllInactiveMembers()));
    }

    @Operation(
            operationId = "searchInactiveMembersByName",
            summary = "Search inactive members by name",
            description = "Returns a list of inactive members whose name contains the given string"
    )
    @ApiResponse(
            responseCode = "200",
            description = "List of inactive members that contains the given string",
            content = @Content(
                    mediaType = "application/json",
                    array = @ArraySchema(schema = @Schema(implementation = MemberResponse.class))
            )
    )
    @GetMapping("/trash/search")
    public ResponseEntity<List<MemberResponse>> searchTrashByName(
            @Parameter(
                    description = "The name to search for",
                    required = true,
                    example = "John")
            @RequestParam String name) {
        return ResponseEntity.ok(memberMapper.toResponse(memberService.searchInactiveByName(name)));
    }

    @Operation(
            operationId = "getMemberById",
            summary = "Get member by ID",
            description = "Returns a member with the given ID"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Member with the given ID",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = MemberResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Member not found",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @GetMapping("/{id}")
    public ResponseEntity<MemberResponse> getMemberById(
            @Parameter(
                    description = "The ID of the member to retrieve",
                    required = true,
                    example = "123e4567-e89b-12d3-a456-426614174000"
            )
            @PathVariable UUID id) {
        return ResponseEntity.ok(memberMapper.toResponse(memberService.getById(id)));
    }


    @Operation(
            operationId = "createMember",
            summary = "Create a new member",
            description = "Creates a new member with the provided details"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Member created successfully",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = MemberResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid request",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @PostMapping
    public ResponseEntity<MemberResponse> createMember(
            @Parameter(
                    description = "The details of the member to create",
                    required = true,
                    schema = @Schema(implementation = MemberRequest.class)
            )
            @RequestBody @Valid MemberRequest dto){
        var response = memberMapper.toResponse(memberService.create(dto));
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @Operation(
            operationId = "updateMember",
            summary = "Update an existing member",
            description = "Updates an existing member with the provided details"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Member updated successfully",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = MemberResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid request",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Member not found",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @PutMapping("/{id}")
    public ResponseEntity<MemberResponse> updateMember(
            @Parameter(
                    description = "The ID of the member to update",
                    required = true,
                    example = "123e4567-e89b-12d3-a456-426614174000"
            )
            @PathVariable UUID id,
            @Parameter(
                    description = "The details of the member to update",
                    required = true,
                    schema = @Schema(implementation = MemberRequest.class)
            )
            @RequestBody @Valid MemberRequest dto){
        return ResponseEntity.ok(memberMapper.toResponse(memberService.update(id, dto)));
    }


    @Operation(
            operationId = "deactivateMember",
            summary = "Deactivate a member",
            description = "Deactivates a member by setting their status to inactive"
    )
    @ApiResponse(
            responseCode = "204",
            description = "Member deactivated successfully",
            content = @Content
    )
    @ApiResponse(
            responseCode = "409",
            description = "Member is already inactive",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Member not found",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivate(
            @Parameter(
                    description = "The ID of the member to deactivate",
                    required = true,
                    example = "123e4567-e89b-12d3-a456-426614174000"
            )
            @PathVariable UUID id){
        memberService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            operationId = "restoreMember",
            summary = "Restore a member",
            description = "Restores a member by setting their status to active"
    )
    @ApiResponse(
            responseCode = "204",
            description = "Member restored successfully",
            content = @Content
    )
    @ApiResponse(
            responseCode = "409",
            description = "Member is already active",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Member not found",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @PatchMapping("/{id}/restore")
    public ResponseEntity<MemberResponse> restore(
            @Parameter(
                    description = "The ID of the member to restore",
                    required = true,
                    example = "123e4567-e89b-12d3-a456-426614174000"
            )
            @PathVariable UUID id){
        Member restoredMember = memberService.restore(id);
        MemberResponse response = memberMapper.toResponse(restoredMember);
        return ResponseEntity.ok(response);
    }
}
