package fr.upc.enigma.domain.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PlugboardValidator implements ConstraintValidator<ValidPlugboard, List<String>> {

    @Override
    public boolean isValid(List<String> plugboard, ConstraintValidatorContext context) {
        if (plugboard == null || plugboard.isEmpty()) {
            return true;
        }

        if (plugboard.size() > 10) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Maximum 10 plugboard pairs allowed")
                    .addConstraintViolation();
            return false;
        }

        Set<Character> usedLetters = new HashSet<>();
        for (String pair : plugboard) {
            if (pair == null || pair.length() != 2) {
                continue;
            }

            char first = Character.toUpperCase(pair.charAt(0));
            char second = Character.toUpperCase(pair.charAt(1));

            if (first == second) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("A letter cannot be paired with itself")
                        .addConstraintViolation();
                return false;
            }

            if (usedLetters.contains(first) || usedLetters.contains(second)) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Each letter can only appear once in plugboard pairs")
                        .addConstraintViolation();
                return false;
            }

            usedLetters.add(first);
            usedLetters.add(second);
        }

        return true;
    }
}

