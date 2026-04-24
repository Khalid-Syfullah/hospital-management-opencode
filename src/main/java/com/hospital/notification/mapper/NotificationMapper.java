package com.hospital.notification.mapper;

import com.hospital.notification.dto.NotificationRequest;
import com.hospital.notification.dto.NotificationResponse;
import com.hospital.notification.entity.Notification;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NotificationMapper {

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "isRead", ignore = true)
    @Mapping(target = "readAt", ignore = true)
    @Mapping(target = "type", expression = "java(Notification.Type.valueOf(request.getType()))")
    Notification toEntity(NotificationRequest request);

    @Mapping(target = "userId", expression = "java(notification.getUser().getId())")
    NotificationResponse toResponse(Notification notification);
}
