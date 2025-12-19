package fr.upc.enigma.service.impl;

import fr.upc.enigma.domain.entity.EnigmaMachine;
import fr.upc.enigma.domain.entity.Plugboard;
import fr.upc.enigma.domain.entity.Reflector;
import fr.upc.enigma.domain.entity.Rotor;
import fr.upc.enigma.domain.model.EnigmaRequest;
import fr.upc.enigma.domain.model.EnigmaResponse;
import fr.upc.enigma.service.EnigmaService;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.HashMap;
import java.util.Map;

@ApplicationScoped
public class EnigmaServiceImpl implements EnigmaService {

    @Override
    public EnigmaResponse cipher(EnigmaRequest request) {
        var rotors = request.rotors().stream()
                .map(r -> Rotor.create(
                        Rotor.Type.valueOf(r.type().toUpperCase()),
                        r.position().toUpperCase().charAt(0) - 'A',
                        r.ringSetting().toUpperCase().charAt(0) - 'A'))
                .toList();

        var reflector = Reflector.create(Reflector.Type.valueOf(request.reflector().toUpperCase()));

        Map<Character, Character> connections = new HashMap<>();
        if (request.plugboard() != null) {
            request.plugboard().forEach(pair -> {
                String upper = pair.toUpperCase();
                connections.put(upper.charAt(0), upper.charAt(1));
            });
        }

        var machine = new EnigmaMachine(rotors, reflector, new Plugboard(connections));
        return new EnigmaResponse(machine.process(request.message().toUpperCase()));
    }
}
