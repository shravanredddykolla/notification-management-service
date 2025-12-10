package co.shravan.notification_management_service.types.dto.request;

import jakarta.annotation.Nonnull;
import lombok.Data;

import java.util.Map;

@Data
public class Notification {
    @Nonnull
    private String recipient;
    private Map<String,String> placeHolders;
    @Nonnull
    private String ChannelType;
    @Nonnull
    private String notificationType;
    private Map<String ,String> additionalInfo;
}
