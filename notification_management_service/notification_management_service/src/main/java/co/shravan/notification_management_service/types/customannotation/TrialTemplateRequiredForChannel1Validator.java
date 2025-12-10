package co.shravan.notification_management_service.types.customannotation;

import co.shravan.notification_management_service.types.entity.Template;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class TrialTemplateRequiredForChannel1Validator
        implements ConstraintValidator<TrialTemplateRequiredForSMSChannel, Template> {

    @Override
    public boolean isValid(Template template, ConstraintValidatorContext context) {

        if (template == null) {
            return true; // handled by @NotNull if needed
        }

        if (template.getChannel() != null &&
                template.getChannel().getChannelId() == 1) {

            return template.getTrailTemplateId() != null &&
                    !template.getTrailTemplateId().trim().isEmpty();
        }

        return true;
    }
}

