package co.shravan.notification_management_service.types.entity;

import jakarta.persistence.*;

import java.time.Instant;
/**
 * @author shravan.k
 * @version v1.0.0
 */
@Entity
@Table(name = "status", schema = "notification_management")
public class Status {
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "status_seq_generator"
    )
    @SequenceGenerator(
            name = "status_seq_generator",
            schema = "notification_management",
            allocationSize = 1,
            initialValue = 1,
            sequenceName = "notification_management.status_seq"
    )
    @Column(name = "status_id")
    private Integer statusId;
    @Column(name = "status_name")
    private String statusName;
    @Column(name = "created_by")
    private String createdBy;
    @Column(name = "updated_by")
    private String updatedBy;
    @Column(name = "created_at")
    private Instant createdAt;
    @Column(name = "updated_at")
    private Instant updatedAt;
}
