package co.shravan.notification_management_service.types.entity;

import co.shravan.notification_management_service.types.customannotation.TrialTemplateRequiredForSMSChannel;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

/**
 * @author shravan.k
 * @version v1.0.0
 */
@TrialTemplateRequiredForSMSChannel
@Data
@Entity
@Table(name = "template",schema = "notification_management")
public class Template {
    @Id
    @SequenceGenerator(
            name = "template_seq_generator",
            schema = "notification_management",
            sequenceName = "notification_template_seq",
            initialValue = 1,
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "template_seq_generator"
    )
    @Column(name = "template_id")
    private Integer templateId;
    @Column(name = "notification_type")
    private String notificationType;
    @Column(name = "trail_template_id")
    private String trailTemplateId;
    @Column(name = "language")
    private String language;
    @Column(name = "is_active")
    private Boolean isActive;
    @OneToMany
    @JoinColumn(name = "template_id")
    private List<PlaceHolders> placeHolders;
    @OneToOne
    @JoinColumn(name = "content_id")
    private Content content;
    @OneToOne
    @JoinColumn(name = "channel_id")
    private Channel channel;
}
