package fr.upc.enigma.domain.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record RotorRequest(
        @NotBlank(message = "Rotor type is required (I, II, III, IV, V)")
        @Pattern(regexp = "^(I|II|III|IV|V)$", message = "Rotor type must be I, II, III, IV, or V")
        String type,

        @NotBlank(message = "Position is required")
        @Pattern(regexp = "^[A-Za-z]$", message = "Position must be a single letter A-Z")
        String position,

        @NotBlank(message = "Ring setting is required")
        @Pattern(regexp = "^[A-Za-z]$", message = "Ring setting must be a single letter A-Z")
        String ringSetting
) {
}
