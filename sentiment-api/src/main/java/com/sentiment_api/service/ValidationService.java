package com.sentiment_api.sentiment_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sentiment_api.sentiment_api.util.TextCleaner;

@Service
public class ValidationService {

    @Autowired
    private TextCleaner textCleaner;

    public String validateAndClean(String text) throws IllegalArgumentException {
        if (!textCleaner.isValid(text)) {
            throw new IllegalArgumentException(
                    "Texto inválido. Debe tener entre 3 y 1000 caracteres después de limpieza."
            );
        }
        return textCleaner.clean(text);
    }
}