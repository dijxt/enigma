package fr.upc.enigma.domain.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PlugboardValidator.class)
@Documented
public @interface ValidPlugboard {
    String message() default "Invalid plugboard configuration";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

