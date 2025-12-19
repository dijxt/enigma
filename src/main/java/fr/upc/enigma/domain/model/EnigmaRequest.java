package fr.upc.enigma.domain.model;

import fr.upc.enigma.domain.validation.ValidPlugboard;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.List;

public record EnigmaRequest(
        @NotBlank(message = "Message is required")
        @Pattern(regexp = "^[A-Za-z\\s]+$", message = "Message can only contain letters and spaces")
        String message,

        @NotNull(message = "Rotors are required")
        @Size(min = 3, max = 3, message = "Exactly 3 rotors must be specified")
        List<@Valid RotorRequest> rotors,

        @NotBlank(message = "Reflector is required (UKW_A, UKW_B, UKW_C)")
        @Pattern(regexp = "^UKW_[ABC]$", message = "Reflector must be UKW_A, UKW_B, or UKW_C")
        String reflector,

        @ValidPlugboard
        List<@Pattern(regexp = "^[A-Za-z]{2}$", message = "Plugboard pairs must be 2 letters (e.g., AB)") String> plugboard
) {
}