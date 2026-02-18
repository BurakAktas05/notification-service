package com.burak.notification_service.service;

import org.springframework.beans.factory.annotation.Value;
import com.burak.notification_service.entity.BildirimLog;
import com.burak.notification_service.repository.IBildirimRepository;
import org.springframework.beans.factory.annotation.Autowired;

public abstract class BaseNotificationService implements INotificationService {
    @Value("${bildirim.sirket-adi}")
    protected String sirketAdi;

    @Autowired
    private IBildirimRepository bildirimRepository;

    protected void loguVeritabaninaKaydet(String kime, String mesaj, String tip) {
        BildirimLog log = new BildirimLog(kime, mesaj, tip);
        bildirimRepository.save(log);
        System.out.println("Sistem: Bildirim DB'ye kaydedildi. ID: " + log.getId());
    }

}