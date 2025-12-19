package com.sentiment_api.sentiment_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
class SentimentApplication {
	public static void main(String[] args) {
		SpringApplication.run(SentimentApplication.class, args);
		System.out.println("\n🚀 MVP de Análisis de Sentimientos iniciado");
		System.out.println("📡 Endpoint: POST http://localhost:8080/api/analyze");
		System.out.println("🎮 Demo: GET http://localhost:8080/api/demo");
	}
}