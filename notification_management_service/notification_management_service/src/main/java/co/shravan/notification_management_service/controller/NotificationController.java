package co.shravan.notification_management_service.controller;

import co.shravan.notification_management_service.service.NotificationService;
import co.shravan.notification_management_service.types.dto.request.Notification;
import co.shravan.notification_management_service.types.dto.response.NotificationResponseDto;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author shravan.k
 * @implNote  notification controller will handle the entire notification system in our organization
 * @since 2025
 * @version v1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/notification")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService){
        this.notificationService=notificationService;
    }

    @PostMapping("/send")
    public ResponseEntity<?> sendNotification(@Valid List<Notification> notifications){
        List<NotificationResponseDto> notificationResponseDto = notificationService.sendNotification(notifications);
        return ResponseEntity.ok(notificationResponseDto);
    }
}
