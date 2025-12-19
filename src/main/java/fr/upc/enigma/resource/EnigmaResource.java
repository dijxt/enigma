package fr.upc.enigma.resource;

import fr.upc.enigma.domain.model.EnigmaRequest;
import fr.upc.enigma.domain.model.EnigmaResponse;
import fr.upc.enigma.service.EnigmaService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.ExampleObject;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("api/v1/enigma")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Enigma", description = "Enigma API")
public class EnigmaResource {

    @Inject
    EnigmaService enigmaService;

    @POST
    @Path("/cipher")
    @Operation(
            summary = "Cipher a message using the Enigma machine",
            description = "Encrypts or decrypts a message. The Enigma machine is reciprocal - using the same settings to cipher the output returns the original message."
    )
    @RequestBody(
            description = "Enigma machine configuration and message to cipher",
            required = true,
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON,
                    schema = @Schema(implementation = EnigmaRequest.class),
                    examples = @ExampleObject(
                            name = "Enigma Cipher Example",
                            summary = "Example with plugboard connections",
                            value = """
                                    {
                                      "message": "HELLO WORLD",
                                      "rotors": [
                                        {
                                          "type": "IV",
                                          "position": "Q",
                                          "ringSetting": "F"
                                        },
                                        {
                                          "type": "V",
                                          "position": "E",
                                          "ringSetting": "M"
                                        },
                                        {
                                          "type": "III",
                                          "position": "V",
                                          "ringSetting": "K"
                                        }
                                      ],
                                      "reflector": "UKW_C",
                                      "plugboard": ["AB", "CD", "EF", "GH", "IJ"]
                                    }
                                    """
                    )
            )
    )
    @APIResponse(
            responseCode = "200",
            description = "Message successfully ciphered",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON,
                    schema = @Schema(implementation = EnigmaResponse.class)
            )
    )
    @APIResponse(
            responseCode = "400",
            description = "Invalid request - check rotor configuration, positions, and message format"
    )
    @APIResponse(
            responseCode = "500",
            description = "Internal server error"
    )
    public Response cipher(@Valid EnigmaRequest request) {
        EnigmaResponse response = enigmaService.cipher(request);
        return Response.ok(response).build();
    }
}