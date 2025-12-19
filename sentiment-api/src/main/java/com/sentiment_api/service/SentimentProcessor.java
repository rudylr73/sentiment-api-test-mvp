package com.sentiment_api.sentiment_api.service;

import com.sentiment_api.sentiment_api.model.SentimentResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SentimentProcessor {

    @Autowired private ValidationService validationService;
    @Autowired private JsonService jsonService;
    @Autowired private DataScienceSimulator dataScienceSimulator;

    public SentimentResponse processText(String originalText) throws JsonProcessingException {

        System.out.println("🔄 PASO 1: Validación y limpieza");
        String cleanedText = validationService.validateAndClean(originalText);
        System.out.println("   Texto limpio: \"" + cleanedText + "\"");

        System.out.println("📤 PASO 2: Crear JSON para Data Science");
        String jsonToDS = jsonService.createRequestJson(cleanedText);
        System.out.println("   JSON enviado: " + jsonToDS);

        System.out.println("🤖 PASO 3: Simular Data Science (recibe JSON, procesa, devuelve JSON)");
        String jsonFromDS = dataScienceSimulator.simulateDataScience(jsonToDS);
        System.out.println("   JSON recibido: " + jsonFromDS);

        System.out.println("📊 PASO 4: Procesar respuesta de Data Science");
        // Parsear respuesta JSON
        String sentiment = extractSentimentFromJson(jsonFromDS);
        Double confidence = extractConfidenceFromJson(jsonFromDS);

        System.out.println("✅ PROCESO COMPLETADO");
        System.out.println("   Sentimiento: " + sentiment);
        System.out.println("   Confianza: " + confidence);

        return new SentimentResponse(
                originalText,
                cleanedText,
                sentiment.toUpperCase(),
                confidence,
                jsonToDS,
                jsonFromDS
        );
    }

    private String extractSentimentFromJson(String json) throws JsonProcessingException {
        com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        return mapper.readTree(json).get("sentiment").asText();
    }

    private Double extractConfidenceFromJson(String json) throws JsonProcessingException {
        com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        return mapper.readTree(json).get("probability").asDouble();
    }
}