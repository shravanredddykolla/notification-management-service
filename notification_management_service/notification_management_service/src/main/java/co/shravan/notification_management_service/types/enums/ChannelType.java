package co.shravan.notification_management_service.types.enums;

/**
 * @author shravan.k
 * @version v1.0.0
 * @implNote creating all the channel types impl
 */
public enum ChannelType {
    SMS("sms",1),
    VOICE("voice",2),
    WHATSAPP("whatsapp",3),
    EMAIL("email",4),
    PUSH("push",5),
    IN_APP("in_app",6);
    private final String code;
    private final int number;

    ChannelType(String code, int number) {
        this.code = code;
        this.number = number;
    }

    public String getCode() {
        return code;
    }

    public int getNumber() {
        return number;
    }

    public static int getNumberByCode(String code) {
        for (ChannelType type : ChannelType.values()) {
            if (type.getCode().equalsIgnoreCase(code)) {
                return type.getNumber();
            }
        }
        throw new IllegalArgumentException("Invalid channel code: " + code);
    }

}
