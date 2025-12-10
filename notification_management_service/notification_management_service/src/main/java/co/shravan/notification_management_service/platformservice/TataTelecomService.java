package co.shravan.notification_management_service.platformservice;

import co.shravan.notification_management_service.patterns.NotificationChannelStrategy;
import co.shravan.notification_management_service.types.dto.request.Notification;
import co.shravan.notification_management_service.types.dto.response.NotificationResponseDto;
import co.shravan.notification_management_service.types.entity.Template;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Instant;
import java.util.UUID;

public class TataTelecomService implements NotificationChannelStrategy {

    @Value("${tata.telecom.endpoint.url}")
    String tataTelecomUrl;

    private final WebClient tatatelecomWebClient;

    public TataTelecomService(@Qualifier("tatatelecom") WebClient tatatelecomWebClient){
        this.tatatelecomWebClient=tatatelecomWebClient;
    }


    public NotificationResponseDto sendNotification(Template template, Notification notification) {
        try {
            return  tatatelecomWebClient.post()
                    .uri(uriBuilder -> uriBuilder
                    .path(tataTelecomUrl)
                    .build(notification))
                    .retrieve()
                    .bodyToMono(NotificationResponseDto.class)
                    .block();
        }catch (Exception e){
            return  new NotificationResponseDto(UUID.randomUUID(),"failed"+e.getMessage(), Instant.now());
        }
    }

    @Override
    public String getProviderName() {
        return "TataTelecom";
    }


}
