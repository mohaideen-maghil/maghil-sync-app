package com.example.sync.config;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {ConditionalValidator.class})
public @interface Conditional {

    //Message to be displayed upon validation failure
    String message() default " is required";

    //groups parameter
    Class<?>[] groups() default {};

    //The payload
    Class<? extends Payload>[] payload() default {};

    //Name of a particular field when populated
    String whenPopulated();

    //When a particular field is populated with a specific value, validation should kick in
    String[] values();

    //Field(s) that is/are mandatory
    String[] required();

}
