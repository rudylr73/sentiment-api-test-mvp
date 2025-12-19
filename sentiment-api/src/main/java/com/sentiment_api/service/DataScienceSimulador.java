package com.sentiment_api.sentiment_api.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

@Service
class DataScienceSimulator {
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * SIMULA lo que hará Data Science:
     * 1. Recibe JSON: {"text": "texto limpio"}
     * 2. Procesa (aquí con lógica simple)
     * 3. Devuelve JSON: {"sentiment": "positivo", "probability": 0.95}
     */
    public String simulateDataScience(String requestJson) throws JsonProcessingException {

        // 1. Parsear el JSON entrante (lo que DS recibiría)
        JsonNode requestNode = objectMapper.readTree(requestJson);
        String text = requestNode.get("text").asText();

        // 2. "Análisis" simple (DS usaría modelo real aquí)
        String sentiment;
        double probability;

        if (text.contains("excelente") || text.contains("bueno") || text.contains("genial")) {
            sentiment = "positivo";
            probability = 0.92 + Math.random() * 0.06; // 0.92-0.98
        } else if (text.contains("malo") || text.contains("horrible") || text.contains("pésimo")) {
            sentiment = "negativo";
            probability = 0.88 + Math.random() * 0.07; // 0.88-0.95
        } else {
            sentiment = "neutro";
            probability = 0.50 + Math.random() * 0.30; // 0.50-0.80
        }

        // 3. Crear JSON de respuesta (lo que DS devolvería)
        ResponseJson response = new ResponseJson(sentiment, probability);
        return objectMapper.writeValueAsString(response);
    }

    // estructura de respuesta
    private static class ResponseJson {
        public String sentiment;
        public double probability;
        public ResponseJson(String sentiment, double probability) {
            this.sentiment = sentiment;
            this.probability = probability;
        }
    }
}
