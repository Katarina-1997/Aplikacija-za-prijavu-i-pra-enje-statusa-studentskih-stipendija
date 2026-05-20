package com.stipendije.app.validation;
 
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;
 
@Documented
@Constraint(validatedBy = JmbgValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidanJmbg {
    String message() default "JMBG nije validan";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}