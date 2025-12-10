package co.shravan.notification_management_service.patterns;

import co.shravan.notification_management_service.types.dto.request.Notification;
import co.shravan.notification_management_service.types.dto.response.NotificationResponseDto;
import co.shravan.notification_management_service.types.entity.Template;

public interface NotificationChannelStrategy {
    NotificationResponseDto sendNotification(Template template, Notification notification);
    String getProviderName();
}
