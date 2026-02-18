package com.burak.notification_service.service;

import com.burak.notification_service.dto.NotificationRequest;

public interface INotificationService {
     void sendNotification(NotificationRequest request);
}
