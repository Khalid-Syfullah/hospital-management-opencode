package com.hospital.user.entity;

import com.hospital.common.BaseEntity;
import com.hospital.common.AuditAction;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "users", indexes = {
        @Index(name = "idx_username", columnList = "username", unique = true),
        @Index(name = "idx_email", columnList = "email"),
        @Index(name = "idx_role", columnList = "role")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String email;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(nullable = false)
    private boolean enabled = true;

    private boolean locked = false;

    private int failedLoginAttempts = 0;

    private LocalDateTime lockedUntil;

    private String refreshToken;

    private LocalDateTime refreshTokenExpiry;

    @Getter
    @AllArgsConstructor
    public enum Role {
        ADMIN("ADMIN"),
        DOCTOR("DOCTOR"),
        NURSE("NURSE"),
        RECEPTIONIST("RECEPTIONIST"),
        PATIENT("PATIENT"),
        PHARMACIST("PHARMACIST"),
        LAB_TECHNICIAN("LAB_TECHNICIAN");

        private final String value;
    }

    public void incrementFailedLoginAttempts() {
        this.failedLoginAttempts++;
        if (this.failedLoginAttempts >= 5) {
            this.locked = true;
            this.lockedUntil = LocalDateTime.now().plusMinutes(30);
        }
    }

    public void resetFailedLoginAttempts() {
        this.failedLoginAttempts = 0;
        this.locked = false;
        this.lockedUntil = null;
    }

    public void unlockIfExpired() {
        if (locked && lockedUntil != null && LocalDateTime.now().isAfter(lockedUntil)) {
            this.locked = false;
            this.lockedUntil = null;
            this.failedLoginAttempts = 0;
        }
    }
}