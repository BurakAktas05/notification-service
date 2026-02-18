package com.burak.notification_service.controller;

import com.burak.notification_service.dto.NotificationRequest;
import com.burak.notification_service.service.INotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {
    private final INotificationService notificationService;

    public NotificationController(INotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/gonder")
    public String bildirimGonder(@RequestBody NotificationRequest request){
        notificationService.sendNotification(request);
        return "Bildirim başarıyla tetiklendi. Giden kişi: " + request.getKime();
    }
}
