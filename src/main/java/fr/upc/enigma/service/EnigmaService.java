package fr.upc.enigma.service;

import fr.upc.enigma.domain.model.EnigmaRequest;
import fr.upc.enigma.domain.model.EnigmaResponse;

public interface EnigmaService {
    EnigmaResponse cipher(EnigmaRequest enigmaRequest);
}
