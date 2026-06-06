package com.medicology.notification.repository.notification;

import com.medicology.notification.entity.NotificationDelivery;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationDeliveryRepository extends JpaRepository<NotificationDelivery, UUID> {
    Optional<NotificationDelivery> findFirstByNotification_IdOrderBySentAtDesc(UUID notificationId);
}
