package co.shravan.notification_management_service.types.entity;

import jakarta.persistence.*;

import java.time.Instant;
/**
 * @author shravan.k
 * @version v1.0.0
 */
@Entity
@Table(name = "content", schema = "notification_management")
public class Content {
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "generator_content_seq"
    )
    @SequenceGenerator(
            name = "generator_content_seq",
            schema = "notification_management",
            sequenceName = "notification_management.content_seq",
            initialValue = 1,
            allocationSize = 1
    )
    @Column(name = "content_id")
    private Integer contentId;
    @Column(name = "content_name")
    private String contentName;
    @Column(name = "created_by")
    private String createdBy;
    @Column(name = "updated_by")
    private String updatedBy;
    @Column(name = "created_at")
    private Instant createdAt;
    @Column(name = "updated_at")
    private Instant updatedAt;

}
