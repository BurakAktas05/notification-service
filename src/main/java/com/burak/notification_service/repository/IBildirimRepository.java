package com.burak.notification_service.repository;

import com.burak.notification_service.entity.BildirimLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IBildirimRepository extends JpaRepository<BildirimLog, Long> {
}
