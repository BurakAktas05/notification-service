package com.burak.notification_service.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bildirim_loglari")
public class BildirimLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String kime;

    @Column(columnDefinition = "TEXT")
    private String mesaj;

    private String gonderimTipi;

    private LocalDateTime gonderimTarihi;

    public BildirimLog() {

    }

    public BildirimLog(String kime, String mesaj, String gonderimTipi) {
        this.kime = kime;
        this.mesaj = mesaj;
        this.gonderimTipi = gonderimTipi;
        this.gonderimTarihi = LocalDateTime.now();
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getKime() {
        return kime;
    }

    public void setKime(String kime) {
        this.kime = kime;
    }

    public String getMesaj() {
        return mesaj;
    }

    public void setMesaj(String mesaj) {
        this.mesaj = mesaj;
    }

    public String getGonderimTipi() {
        return gonderimTipi;
    }

    public void setGonderimTipi(String gonderimTipi) {
        this.gonderimTipi = gonderimTipi;
    }

    public LocalDateTime getGonderimTarihi() {
        return gonderimTarihi;
    }

    public void setGonderimTarihi(LocalDateTime gonderimTarihi) {
        this.gonderimTarihi = gonderimTarihi;
    }
}
