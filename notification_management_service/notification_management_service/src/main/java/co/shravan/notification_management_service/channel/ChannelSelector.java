package co.shravan.notification_management_service.channel;

import co.shravan.notification_management_service.types.dto.request.Notification;
import org.springframework.stereotype.Service;

@Service
public interface ChannelSelector {
    NotificationChannel selectChannel(Notification notification);
}
