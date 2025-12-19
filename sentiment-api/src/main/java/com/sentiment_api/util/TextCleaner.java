package com.sentiment_api.sentiment_api.util;

import org.springframework.stereotype.Component;

@Component
public class TextCleaner {

    public String clean(String text) {
        if (text == null) return "";

        return text.trim()
                .toLowerCase()
                .replaceAll("[^a-záéíóúñü\\s]", "")  // Solo letras y espacios
                .replaceAll("\\s+", " ");            // Múltiples espacios a uno
    }

    public boolean isValid(String text) {
        if (text == null || text.trim().isEmpty()) return false;
        String cleaned = clean(text);
        return cleaned.length() >= 3 && cleaned.length() <= 1000;
    }
}