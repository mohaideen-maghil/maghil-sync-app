package com.example.sync.config;

import org.apache.commons.beanutils.BeanUtils;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.springframework.util.ObjectUtils.isEmpty;

public class ConditionalValidator implements ConstraintValidator<Conditional, Object> {
    public static final Logger logger = LoggerFactory.getLogger(ConditionalValidator.class);
    private String whenPopulated;
    private String[] required;
    private String validationMessage;
    private String[] values;

    @Override
    public void initialize(Conditional requiredIfChecked) {
        whenPopulated = requiredIfChecked.whenPopulated();
        required = requiredIfChecked.required();
        validationMessage = requiredIfChecked.message();
        values = requiredIfChecked.values();
    }

    @Override
    public boolean isValid(Object objectToValidate, ConstraintValidatorContext context) {
        Boolean valid = true;
        try {
            Object actualValue = BeanUtils.getProperty(objectToValidate, whenPopulated);
            if (Arrays.asList(values).contains(actualValue)) {
                for (String propName : required) {
                    Object requiredValue = BeanUtils.getProperty(objectToValidate, propName);
                    valid = requiredValue != null && !isEmpty(requiredValue);
                    if (!valid) {
                        context.disableDefaultConstraintViolation();
                        context.buildConstraintViolationWithTemplate(propName + validationMessage).addPropertyNode(propName).addConstraintViolation();
                    }
                }
            }
        } catch (IllegalAccessException e) {
            logger.error("Accessor method is not available for class : {}, exception : {}", objectToValidate.getClass().getName(), e);
            return false;
        } catch (NoSuchMethodException e) {
            logger.error("Field or method is not present on class : {}, exception : {}", objectToValidate.getClass().getName(), e);
            return false;
        } catch (InvocationTargetException e) {
            logger.error("An exception occurred while accessing class : {}, exception : {}", objectToValidate.getClass().getName(), e);
            return false;
        }
        return valid;
    }
}
