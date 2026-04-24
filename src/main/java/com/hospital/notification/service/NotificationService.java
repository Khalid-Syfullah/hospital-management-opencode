package com.hospital.notification.service;

import com.hospital.exception.ResourceNotFoundException;
import com.hospital.notification.dto.NotificationRequest;
import com.hospital.notification.dto.NotificationResponse;
import com.hospital.notification.entity.Notification;
import com.hospital.notification.entity.NotificationOutbox;
import com.hospital.notification.mapper.NotificationMapper;
import com.hospital.notification.repository.NotificationOutboxRepository;
import com.hospital.notification.repository.NotificationRepository;
import com.hospital.user.entity.User;
import com.hospital.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationOutboxRepository notificationOutboxRepository;
    private final NotificationMapper notificationMapper;
    private final UserRepository userRepository;

    @Transactional
    public NotificationResponse createNotification(NotificationRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Notification notification = notificationMapper.toEntity(request);
        notification.setUser(user);
        notification.setIsRead(false);

        notification = notificationRepository.save(notification);
        log.info("Notification created for user: {}", user.getId());

        // Simulate async email sending
        sendNotificationEmailAsync(notification.getId(), user.getEmail(), notification.getTitle());

        return notificationMapper.toResponse(notification);
    }

    public Page<NotificationResponse> getNotificationsByUser(UUID userId, Pageable pageable) {
        Page<Notification> notifications = notificationRepository.findByUser_IdOrderByCreatedAtDesc(userId, pageable);
        return notifications.map(notificationMapper::toResponse);
    }

    public long getUnreadCount(UUID userId) {
        return notificationRepository.countByUser_IdAndIsReadFalse(userId);
    }

    @Transactional
    public NotificationResponse markAsRead(UUID notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found"));

        if (!notification.isRead()) {
            notification.setRead(true);
            notification.setReadAt(LocalDateTime.now());
            notification = notificationRepository.save(notification);
            log.info("Notification marked as read: {}", notificationId);
        }

        return notificationMapper.toResponse(notification);
    }

    @Transactional
    public void markAllAsRead(UUID userId) {
        Page<Notification> unreadNotifications = notificationRepository.findByUser_IdAndIsReadFalse(userId, Pageable.unpaged());
        unreadNotifications.forEach(notification -> {
            notification.setRead(true);
            notification.setReadAt(LocalDateTime.now());
            notificationRepository.save(notification);
        });
        log.info("All notifications marked as read for user: {}", userId);
    }

    @Transactional
    public void createOutboxEvent(String aggregateType, String aggregateId, String eventType, String payload) {
        NotificationOutbox outbox = NotificationOutbox.builder()
                .aggregateType(aggregateType)
                .aggregateId(aggregateId)
                .eventType(eventType)
                .payload(payload)
                .status(NotificationOutbox.Status.PENDING)
                .build();

        notificationOutboxRepository.save(outbox);
        log.info("Outbox event created: {} - {}", aggregateType, aggregateId);
    }

    @Async
    public void sendNotificationEmailAsync(UUID notificationId, String email, String title) {
        // Simulating email sending - in production, integrate with email service
        log.info("Sending email for notification {} to {}: Subject - {}", notificationId, email, title);
        try {
            Thread.sleep(100); // Simulate email sending delay
            log.info("Email sent successfully for notification {}", notificationId);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Failed to send email for notification {}", notificationId, e);
        }
    }
}
