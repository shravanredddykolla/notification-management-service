package co.shravan.notification_management_service.repository;

import co.shravan.notification_management_service.types.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditRepository extends JpaRepository<AuditLog,Integer> {
}
