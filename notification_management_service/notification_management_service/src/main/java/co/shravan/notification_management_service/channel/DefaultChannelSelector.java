package co.shravan.notification_management_service.channel;

import co.shravan.notification_management_service.types.dto.request.Notification;
import co.shravan.notification_management_service.types.exceptions.ChannelNotFoundException;
import org.aspectj.weaver.ast.Not;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DefaultChannelSelector implements  ChannelSelector{

    private final Map<String,NotificationChannel> channelMap;

    public DefaultChannelSelector(Map<String ,NotificationChannel> channelMap){
        this.channelMap= channelMap;
    }

    @Autowired
    public DefaultChannelSelector(List<NotificationChannel> notificationChannels){
        channelMap = notificationChannels.stream().
                collect(Collectors.toMap(NotificationChannel::getChannelType, Function.identity()));
    }

    @Override
    public NotificationChannel selectChannel(Notification notification) {
        return channelMap.get(notification.getChannelType());
        /*if (channel==null){
            throw  new ChannelNotFoundException("no channel defined");
        }
        return channel;*/
    }
}
