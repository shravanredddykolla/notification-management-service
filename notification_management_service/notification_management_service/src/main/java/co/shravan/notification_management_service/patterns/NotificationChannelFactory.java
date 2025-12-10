package co.shravan.notification_management_service.patterns;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class NotificationChannelFactory {

    private final Map<String, NotificationChannelStrategy> strategyMap = new HashMap<>();

    public NotificationChannelFactory(List<NotificationChannelStrategy> strategies) {
        for (NotificationChannelStrategy strategy : strategies) {
            strategyMap.put(strategy.getProviderName(), strategy);
        }
    }

    public NotificationChannelStrategy getStrategy(String provider) {
        return strategyMap.get(provider);
    }
}
