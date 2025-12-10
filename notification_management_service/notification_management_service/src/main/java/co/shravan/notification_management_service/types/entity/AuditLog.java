package co.shravan.notification_management_service.types.entity;

import jakarta.persistence.*;

import java.time.Instant;

/**
 * @author shravan.k
 * @version v1.0.0
 */
@Entity
@Table(name = "audit_log", schema = "notification_management")
public class AuditLog {
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "audit_seq_generator"
    )
    @SequenceGenerator(
            name = "audit_seq_generator",
            schema = "notification_management",
            sequenceName = "notification_management.audit_log_seq",
            initialValue = 1,
            allocationSize = 1
    )
    @Column(name = "audit_id")
    private Integer auditId;
    @Column(name = "notification_request")
    private String notificationRequest;
    @Column(name = "notification_response")
    private String notificationResponse;
    @Column(name = "service_provider")
    private String serviceProvider;
    @Column(name = "service_provider_status")
    private Integer serviceProviderStatus;
    @Column(name = "status")
    private Integer status;
    @Column(name = "created_at")
    private Instant createdAt;
    @Column(name = "updated_at")
    private Instant updatedAt;

}
