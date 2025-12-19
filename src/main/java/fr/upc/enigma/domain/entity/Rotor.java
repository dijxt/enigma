package fr.upc.enigma.domain.entity;

public class Rotor {

    private final String wiring;
    private final char notch;
    private final int ringSetting;
    private int position;
    private Rotor(String wiring, char notch, int position, int ringSetting) {
        this.wiring = wiring.toUpperCase();
        this.notch = Character.toUpperCase(notch);
        this.position = position;
        this.ringSetting = ringSetting;
    }

    public static Rotor create(Type type, int position, int ringSetting) {
        return new Rotor(type.wiring, type.notch, position, ringSetting);
    }

    public char encodeForward(char input) {
        int shift = position - ringSetting;
        int charIndex = input - 'A';
        int shiftedIndex = (charIndex + shift + 26) % 26;
        char mappedChar = wiring.charAt(shiftedIndex);
        return (char) ('A' + (mappedChar - 'A' - shift + 26) % 26);
    }

    public char encodeBackward(char input) {
        int shift = position - ringSetting;
        int charIndex = (input - 'A' + shift + 26) % 26;
        int wiringIndex = wiring.indexOf((char) ('A' + charIndex));
        return (char) ('A' + (wiringIndex - shift + 26) % 26);
    }

    public void step() {
        position = (position + 1) % 26;
    }

    public boolean isAtNotch() {
        return (char) ('A' + position) == notch;
    }

    public enum Type {
        I("EKMFLGDQVZNTOWYHXUSPAIBRCJ", 'Q'),
        II("AJDKSIRUXBLHWTMCQGZNPYFVOE", 'E'),
        III("BDFHJLCPRTXVZNYEIWGAKMUSQO", 'V'),
        IV("ESOVPZJAYQUIRHXLNFTGKDCMWB", 'J'),
        V("VZBRGITYUPSDNHLXAWMJQOFECK", 'Z');

        private final String wiring;
        private final char notch;

        Type(String wiring, char notch) {
            this.wiring = wiring;
            this.notch = notch;
        }
    }
}

