package co.shravan.notification_management_service.controller;

import co.shravan.notification_management_service.service.TemplateService;
import co.shravan.notification_management_service.types.dto.request.Notification;
import co.shravan.notification_management_service.types.entity.Template;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * @author shravan.k
 * @version v1.0.0
 * @implNote template creation
 */
@Slf4j
@RestController
@RequestMapping("/template")
public class TemplateController {
    private final TemplateService templateService;

    public TemplateController(TemplateService templateService){
        this.templateService=templateService;
    }

    /**
     *
     * @param template
     * @return
     */
    @PostMapping("/create")
    public ResponseEntity<?> createTemplate(@Valid @RequestBody Template template){
        Template savedTemplate = templateService.createTemplate(template);
        return ResponseEntity.ok(savedTemplate);
    }

    /**
     *
     * @param templateId
     * @return
     */
    @GetMapping("/get")
    public ResponseEntity<?> getTemplate(@Valid Integer templateId){
        Template template = templateService.getTemplate(templateId);
        return  ResponseEntity.ok(template);
    }

}
