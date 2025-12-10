package co.shravan.notification_management_service.types.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationResponseDto {
    UUID notificationId;
    String status;
    Instant notificationDeliveredTime;
}
