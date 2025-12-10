package co.shravan.notification_management_service.types.exceptions;

public class ChannelNotFoundException extends RuntimeException{
    public ChannelNotFoundException(String message){
        super(message);
    }
}
