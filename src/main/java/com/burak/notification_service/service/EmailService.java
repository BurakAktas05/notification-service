    package com.burak.notification_service.service;

    import com.burak.notification_service.dto.NotificationRequest;
    import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
    import org.springframework.stereotype.Service;


    @Service
    @ConditionalOnProperty(name = "bildirim.tipi", havingValue = "email")
    public class EmailService extends BaseNotificationService{
        @Override
        public void sendNotification(NotificationRequest request) {
            System.out.println("Email Gidiyor -> Kime: " +
                    request.getKime() + " | Mesaj: " + request.getMesaj());

            loguVeritabaninaKaydet(request.getKime(),request.getMesaj(),"EMAİL");

        }
    }
