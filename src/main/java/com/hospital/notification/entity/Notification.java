package com.hospital.notification.entity;

import com.hospital.common.BaseEntity;
import com.hospital.user.entity.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications", indexes = {
        @Index(name = "idx_user", columnList = "user_id"),
        @Index(name = "idx_read", columnList = "is_read"),
        @Index(name = "idx_type", columnList = "type")
})
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Notification extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Type type;

    @Column(nullable = false)
    private boolean isRead = false;

    private LocalDateTime readAt;

    private String actionUrl;

    @Getter
    @AllArgsConstructor
    public enum Type {
        APPOINTMENT_REMINDER("Appointment Reminder"),
        LAB_RESULT("Lab Result"),
        PRESCRIPTION("Prescription"),
        BILLING("Billing"),
        GENERAL("General"),
        SYSTEM("System");

        private final String value;
    }
}