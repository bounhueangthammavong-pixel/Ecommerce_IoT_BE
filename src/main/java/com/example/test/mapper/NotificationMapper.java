package com.example.test.mapper;

import com.example.test.dto.request.NotificationRequest;
import com.example.test.model.Notification;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NotificationMapper {
    Notification toNotification(NotificationRequest request);
}
