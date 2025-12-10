package co.shravan.notification_management_service.channel;

import co.shravan.notification_management_service.types.dto.request.Notification;
import co.shravan.notification_management_service.types.dto.response.NotificationResponseDto;
import co.shravan.notification_management_service.types.entity.Template;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface NotificationChannel {
    String getChannelType();

    NotificationResponseDto sendNotification(Template template, Notification notification);

}
