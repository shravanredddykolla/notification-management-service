package co.shravan.notification_management_service.service;

import co.shravan.notification_management_service.types.entity.Template;
import org.springframework.stereotype.Service;

@Service
public interface TemplateService {
    Template createTemplate(Template template);

    Template getTemplate(Integer templateId);
}
