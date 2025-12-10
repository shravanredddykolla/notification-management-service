package co.shravan.notification_management_service.service.impl;

import co.shravan.notification_management_service.channel.ChannelSelector;
import co.shravan.notification_management_service.channel.NotificationChannel;
import co.shravan.notification_management_service.repository.TemplateRepository;
import co.shravan.notification_management_service.service.NotificationService;
import co.shravan.notification_management_service.types.dto.request.Notification;
import co.shravan.notification_management_service.types.dto.response.NotificationResponseDto;
import co.shravan.notification_management_service.types.entity.Template;
import co.shravan.notification_management_service.types.exceptions.ChannelNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Slf4j
@Component
public class NotificationServiceImpl implements NotificationService {
    private final TemplateRepository templateRepository;
    private final ChannelSelector channelSelector;

    public NotificationServiceImpl(TemplateRepository templateRepository,ChannelSelector channelSelector){
        this.templateRepository=templateRepository;
        this.channelSelector = channelSelector;
    }

    @Override
    public List<NotificationResponseDto> sendNotification(List<Notification> notifications) {
        ExecutorService executorService = Executors.newFixedThreadPool(10); // 10 threads

        List<CompletableFuture<NotificationResponseDto>> futures =
                notifications.stream()
                        .map(notification ->
                                CompletableFuture.supplyAsync(() -> {

                                    try {
                                        NotificationChannel channel =
                                                channelSelector.selectChannel(notification);

                                        if (channel == null) {
                                            return new NotificationResponseDto(
                                                    UUID.randomUUID(),     // response UUID
                                                    "FAILED",
                                                    Instant.now()
                                            );
                                        }

                                        Template template =
                                                templateRepository.findByNotificationType(
                                                        notification.getNotificationType()
                                                );

                                        return channel.sendNotification(template, notification);

                                    } catch (Exception e) {
                                        return new NotificationResponseDto(
                                                UUID.randomUUID(),        // response UUID
                                                "FAILED",
                                                Instant.now()
                                        );
                                    }

                                }, executorService)
                        )
                        .toList();

        // Wait for all tasks to finish and collect results
        List<NotificationResponseDto> results =
                futures.stream()
                        .map(CompletableFuture::join)
                        .toList();

        executorService.shutdown();

        return results;
    }
}
