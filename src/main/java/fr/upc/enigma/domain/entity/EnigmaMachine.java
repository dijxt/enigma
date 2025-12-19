package fr.upc.enigma.domain.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EnigmaMachine {

    private final List<Rotor> rotors;
    private final Reflector reflector;
    private final Plugboard plugboard;

    public EnigmaMachine(List<Rotor> rotors, Reflector reflector, Plugboard plugboard) {

        this.rotors = new ArrayList<>(rotors);
        this.reflector = reflector;
        this.plugboard = plugboard != null ? plugboard : new Plugboard(Collections.emptyMap());
    }

    public String process(String text) {
        if (text == null || text.isEmpty()) return text;

        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            result.append(processChar(c));
        }
        return result.toString();
    }

    private char processChar(char input) {
        if (!Character.isLetter(input)) return input;

        stepRotors();
        char c = Character.toUpperCase(input);

        c = plugboard.get(c);
        for (int i = rotors.size() - 1; i >= 0; i--) c = rotors.get(i).encodeForward(c);
        c = reflector.reflect(c);
        for (int i = 0; i < rotors.size(); i++) c = rotors.get(i).encodeBackward(c);
        c = plugboard.get(c);

        return c;
    }

    private void stepRotors() {
        if (rotors.isEmpty()) return;

        boolean[] shouldStep = new boolean[rotors.size()];

        shouldStep[rotors.size() - 1] = true;

        for (int i = rotors.size() - 1; i > 0; i--) {
            if (rotors.get(i).isAtNotch()) {
                shouldStep[i] = true;
                shouldStep[i - 1] = true;
            }
        }

        // Execute all steps
        for (int i = 0; i < rotors.size(); i++) {
            if (shouldStep[i]) rotors.get(i).step();
        }
    }
}
