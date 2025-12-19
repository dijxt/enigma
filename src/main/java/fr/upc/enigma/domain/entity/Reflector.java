package fr.upc.enigma.domain.entity;

import java.util.HashMap;
import java.util.Map;

public class Reflector {
    private final Map<Character, Character> wiring;

    private Reflector(String name, String wiringString) {
        this.wiring = new HashMap<>();
        for (int i = 0; i < 26; i++) {
            char input = (char) ('A' + i);
            char output = wiringString.charAt(i);
            wiring.put(input, output);
        }
    }

    public static Reflector create(Type type) {
        return new Reflector(type.name(), type.wiring);
    }

    public char reflect(char input) {
        return wiring.get(Character.toUpperCase(input));
    }

    public enum Type {
        UKW_A("EJMZALYXVBWFCRQUONTSPIKHGD"),
        UKW_B("YRUHQSLDPXNGOKMIEBFZCWVJAT"),
        UKW_C("FVPJIAOYEDRZXWGCTKUQSBNMHL");

        private final String wiring;

        Type(String wiring) {
            this.wiring = wiring;
        }
    }
}