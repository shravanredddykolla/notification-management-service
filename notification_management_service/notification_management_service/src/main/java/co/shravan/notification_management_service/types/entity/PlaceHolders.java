package co.shravan.notification_management_service.types.entity;

import jakarta.persistence.*;

import java.time.Instant;
/**
 * @author shravan.k
 * @version v1.0.0
 */
@Entity
@Table(name = "place_holder",schema = "notification_management")
public class PlaceHolders {
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "place_holder_seq_generator"
    )
    @SequenceGenerator(
            name ="place_holder_seq_generator",
            schema = "notification_management",
            sequenceName = "notification_management.place_holder_seq",
            initialValue = 1,
            allocationSize = 1,
            catalog ="postgres"
    )
    @Column(name = "place_holder_id")
    private Integer placeHolderId;
    @Column(name = "place_holder_name")
    private Integer placeHolderName;
    @Column(name = "created_at")
    private Instant createdAt;
    @Column(name = "updated_at")
    private Instant updatedAt;

    @ManyToOne
    private Template template;
}
