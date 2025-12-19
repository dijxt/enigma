package fr.upc.enigma.domain.entity;

import java.util.Map;

public class Plugboard {
    private final Map<Character, Character> connections;

    public Plugboard(Map<Character, Character> connections) {
        this.connections = connections;
    }

    public Character get(Character character) {
        for (Map.Entry<Character, Character> entry : connections.entrySet()) {
            if (entry.getKey().equals(character)) {
                return entry.getValue();
            } else if (entry.getValue().equals(character)) {
                return entry.getKey();
            }
        }
        return character;
    }
}
