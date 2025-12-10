package co.shravan.notification_management_service.types.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
/**
 * @author shravan.k
 * @version v1.0.0
 */
@Entity
@Table(name = "channel", schema = "notification_management")
@Data
public class Channel {
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "channel_type_generator"
    )
    @SequenceGenerator(
            name = "channel_type_generator",
            schema = "notification_management",
            sequenceName = "notification_management.channel_seq",
            initialValue = 1,
            allocationSize = 1
    )
    @Column(name = "channel_id")
    private Integer channelId;
    @Column(name = "channel_name")
    private String channelName;
    @Column(name = "created_by")
    private String createdBy;
    @Column(name = "updated_by")
    private String updatedBy;
    @Column(name = "created_at")
    private Instant createdAt;
    @Column(name = "updated_at")
    private Instant updatedAt;
}
