package com.sentiment_api.sentiment_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SentimentResponse {
    private String originalText;
    private String cleanedText;
    private String sentiment;
    private Double confidence;
    private String jsonSentToDS;     // Para mostrar el JSON enviado
    private String jsonReceivedFromDS; // Para mostrar el JSON recibido
}