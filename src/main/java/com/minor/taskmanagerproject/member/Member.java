package com.minor.taskmanagerproject.member;

import com.minor.taskmanagerproject.common.persistence.AuditableEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.UUID;

@Entity
@Table(name = "members")
public class Member extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank
    @Size(min = 1, max = 30)
    @Column(nullable = false, length = 30)
    private String name;

    @NotBlank
    @Size(max = 60)
    @Column(name = "last_name", nullable = false, length = 60)
    private String lastName;

    @Size(max = 50)
    @Column(length = 50)
    private String speciality;

    @Size(max = 16)
    @Pattern(
            regexp = "^\\+[1-9][0-9]{0,14}$",
            message = "Phone must use international format"
    )
    @Column(name = "phone", length = 16)
    private String phoneNumber;

    @Column(nullable = false)
    private boolean active = true;

    public Member(String name, String lastName) {
        this.name = name;
        this.lastName = lastName;
    }

    public Member() {

    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (!(o instanceof Member other)) return false;

        return getId() != null && getId().equals(other.getId());
    }

    @Override
    public int hashCode() {
        return Member.class.hashCode();
    }
}
