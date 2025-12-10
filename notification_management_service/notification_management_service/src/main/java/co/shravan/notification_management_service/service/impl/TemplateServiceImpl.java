package co.shravan.notification_management_service.service.impl;

import co.shravan.notification_management_service.repository.TemplateRepository;
import co.shravan.notification_management_service.service.TemplateService;
import co.shravan.notification_management_service.types.entity.Template;
import co.shravan.notification_management_service.types.exceptions.TemplateCreationException;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class TemplateServiceImpl implements TemplateService {

    private final TemplateRepository templateRepository;

    public  TemplateServiceImpl(TemplateRepository templateRepository){
        this.templateRepository=templateRepository;
    }
    @Override
    public Template createTemplate(Template template) {
        try {
          return   templateRepository.save(template);
        }catch (RuntimeException e){
            throw  new TemplateCreationException(e.getMessage());
        }
    }

    @Override
    public Template getTemplate(Integer templateId) {
       try{
           Optional<Template> template =  templateRepository.findById(templateId);
           if (template.isPresent()){
               return template.get();
           }
           throw  new TemplateCreationException("no data found");
       }catch (Exception ex){
           throw  new TemplateCreationException(ex.getMessage());
       }
    }
}
