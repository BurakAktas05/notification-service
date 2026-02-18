# Notification Service (Spring Boot)
Bu proje, Spring Boot kullanarak geliştirilmiş bir bildirim yönetim sistemidir.

### Özellikler:
* **Dependency Injection & Interface:** Polimorfizm kullanılarak SMS ve Email servisleri yönetilir.
* **@ConditionalOnProperty:** Bildirim tipi `application.properties` üzerinden dinamik olarak değiştirilebilir.
* **PostgreSQL Integration:** Gönderilen tüm bildirimler veritabanına loglanır.
* **Security:** Veritabanı şifreleri Environment Variables ile korunur.

### Nasıl Çalıştırılır?
1. PostgreSQL'de `notification_db` adında bir veritabanı oluşturun.
2. `DB_USER` ve `DB_PASSWORD` ortam değişkenlerini tanımlayın.
3. Uygulamayı çalıştırın ve `/gonder` endpoint'ine POST isteği atın.