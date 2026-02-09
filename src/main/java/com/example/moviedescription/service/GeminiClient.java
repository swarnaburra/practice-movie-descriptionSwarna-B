package com.example.moviedescription.service;

import com.google.genai.Client;
import com.google.genai.types.Candidate;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Component
public class GeminiClient {
    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public String generateContent(String prompt) {
        Client client = Client.builder().apiKey(apiKey).build();

        // Specify the model name "gemini-2.5-flash"
        String modelName = "gemini-2.5-flash";

        GenerateContentResponse response = client.models.generateContent(modelName, prompt, null);
        Optional<List<Candidate>> candidates = response.candidates();

        return response.text();
    }
}


