package com.sentiment_api.sentiment_api.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

@Service
public class JsonService {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public String createRequestJson(String cleanedText) throws JsonProcessingException {
        // Crea el JSON que enviaríamos a Data Science
        RequestToDS request = new RequestToDS(cleanedText);
        return objectMapper.writeValueAsString(request);
    }

    public String createMockResponseJson() throws JsonProcessingException {
        // Simula la respuesta que vendría de Data Science
        ResponseFromDS response = new ResponseFromDS("positivo", 0.95);
        return objectMapper.writeValueAsString(response);
    }

    // Clases internas para estructura JSON
    private static class RequestToDS {
        public String text;
        public RequestToDS(String text) { this.text = text; }
    }

    private static class ResponseFromDS {
        public String sentiment;
        public double probability;
        public ResponseFromDS(String sentiment, double probability) {
            this.sentiment = sentiment;
            this.probability = probability;
        }
    }
}