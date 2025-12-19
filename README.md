# Enigma

A web application and REST API for encrypting and decrypting messages using the Enigma machine cipher.

### Live Demo

- Application: [enigmapi.onrender.com](https://enigmapi.onrender.com)
- API Docs: [enigmapi.onrender.com/swagger](https://enigmapi.onrender.com/swagger)

## Quick Start

### Prerequisites

- Java 21 or higher

### Running the Application

Clone the repository and start the server:

```bash
git clone https://github.com/dijxt/enigma
cd enigma
./gradlew quarkusDev
```

## Web Interface

Open http://localhost:8080 in your browser to access the interactive interface.

## API Usage (Programmatic Access)

For developers who want to integrate Enigma cipher functionality into their applications, a REST API is available.

### Endpoint

```
POST /api/v1/enigma/cipher
```

### Example Request

```bash
curl -X POST http://localhost:8080/api/v1/enigma/cipher \
  -H "Content-Type: application/json" \
  -d '{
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
  }'
```

### Configuration Parameters

| Parameter              | Type   | Required | Description                                  |
|------------------------|--------|----------|----------------------------------------------|
| `message`              | string | Yes      | Message to cipher (letters and spaces only)  |
| `rotors`               | array  | Yes      | Exactly 3 rotors in order (right to left)    |
| `rotors[].type`        | string | Yes      | Rotor type: `I`, `II`, `III`, `IV`, or `V`   |
| `rotors[].position`    | string | Yes      | Initial position (A-Z)                       |
| `rotors[].ringSetting` | string | Yes      | Ring setting (A-Z)                           |
| `reflector`            | string | Yes      | Reflector type: `UKW_A`, `UKW_B`, or `UKW_C` |
| `plugboard`            | array  | No       | Plugboard pairs (e.g., `["AB", "CD"]`)       |

### Example Response

```json
{
  "cipheredMessage": "DTKPM IGHZA"
}
```

---
## Author
**Ilyes Abbassi**

**M2 MIAGE G2**, _Université Paris Cité_

Made for a university project, cryptography and blockchain course.
