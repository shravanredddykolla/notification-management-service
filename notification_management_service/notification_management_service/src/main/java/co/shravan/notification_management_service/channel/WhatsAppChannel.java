package co.shravan.notification_management_service.channel;

import co.shravan.notification_management_service.types.dto.request.Notification;
import co.shravan.notification_management_service.types.dto.response.NotificationResponseDto;
import co.shravan.notification_management_service.types.entity.Template;
import co.shravan.notification_management_service.types.enums.ChannelType;

public class WhatsAppChannel implements NotificationChannel{
    @Override
    public String getChannelType() {
        return ChannelType.WHATSAPP.getCode();
    }

    @Override
    public NotificationResponseDto sendNotification(Template template,Notification notification) {

        return null;
    }
}
