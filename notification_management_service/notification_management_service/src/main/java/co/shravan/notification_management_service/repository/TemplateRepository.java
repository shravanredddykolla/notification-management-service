package co.shravan.notification_management_service.repository;

import co.shravan.notification_management_service.types.entity.Template;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TemplateRepository extends JpaRepository<Template,Integer> {
    Template findByNotificationType(String notificationType);
}
