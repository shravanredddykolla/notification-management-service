package co.shravan.notification_management_service.channel;

import co.shravan.notification_management_service.patterns.NotificationChannelFactory;
import co.shravan.notification_management_service.patterns.NotificationChannelStrategy;
import co.shravan.notification_management_service.platformservice.TataTelecomService;
import co.shravan.notification_management_service.types.dto.request.Notification;
import co.shravan.notification_management_service.types.dto.response.NotificationResponseDto;
import co.shravan.notification_management_service.types.entity.Template;
import co.shravan.notification_management_service.types.enums.ChannelType;
import org.springframework.beans.factory.annotation.Value;

import java.time.Instant;
import java.util.UUID;

public class SMSChannel implements  NotificationChannel {

    @Value("${service.provider}")
    private String serviceProvider;

    private final TataTelecomService tataTelecomService;
    private final NotificationChannelFactory factory;


    public SMSChannel(TataTelecomService tataTelecomService,NotificationChannelFactory factory){
        this.tataTelecomService=tataTelecomService;
        this.factory=factory;
    }

    @Override
    public String getChannelType() {
        return ChannelType.SMS.getCode();
    }

    @Override
    public NotificationResponseDto sendNotification(Template template,Notification notification) {
        if (serviceProvider.equalsIgnoreCase("TataTelecom")){
            return tataTelecomService.sendNotification(template,notification);
        }
        NotificationChannelStrategy strategy = factory.getStrategy(serviceProvider);
        if (strategy == null) {
            return new NotificationResponseDto(
                    UUID.randomUUID(),
                    "NO Service provider Available",
                    Instant.now()
            );
        }

        return strategy.sendNotification(template, notification);
        /*return new NotificationResponseDto(UUID.randomUUID(),"NO Service provider Avaiable", Instant.now());*/
    }


}
