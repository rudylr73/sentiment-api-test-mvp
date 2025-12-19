package com.sentiment_api.sentiment_api.controller;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.sentiment_api.sentiment_api.model.SentimentRequest;
import com.sentiment_api.sentiment_api.model.SentimentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.sentiment_api.sentiment_api.service.SentimentProcessor;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class SentimentController {

    @Autowired
    private SentimentProcessor sentimentProcessor;

    @PostMapping("/analyze")
    public ResponseEntity<?> analyze(@RequestBody SentimentRequest request) {
        try {
            System.out.println("\n=== NUEVA PETICIÓN ===");
            System.out.println("Texto original: \"" + request.getText() + "\"");

            SentimentResponse response = sentimentProcessor.processText(request.getText());

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(
                    "{\"error\": \"" + e.getMessage() + "\"}"
            );
        } catch (JsonProcessingException e) {
            return ResponseEntity.internalServerError().body(
                    "{\"error\": \"Error procesando JSON: " + e.getMessage() + "\"}"
            );
        }
    }

    @GetMapping("/demo")
    public SentimentResponse demo() throws JsonProcessingException {
        // Para mostrar en la presentación
        return sentimentProcessor.processText("El servicio fue EXCELENTE! Muy recomendado.");
    }

    @GetMapping("/health")
    public String health() {
        return "✅ MVP funcionando - Puerto 8080";
    }
}