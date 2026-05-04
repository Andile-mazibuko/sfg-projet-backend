package com.agilesync.AgileSync.services;

import com.agilesync.AgileSync.dto.AiSprintResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.aspectj.internal.lang.annotation.ajcITD;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class AiService {
    final String API_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent";

    public Object makeApiRequest(String brd) throws IOException, InterruptedException {

        HttpClient client = HttpClient.newHttpClient();
        String prompt = """
            You MUST return ONLY valid JSON. Do not include explanations, markdown, or extra text.
            
            Generate MORE THAN 4 sprints (at least 5 sprints).
            
            Return structure:
            
            {
              "project": "string",
              "sprints": [
                {
                  "order": number,
                  "priority": "HIGH | MEDIUM | LOW",
                  "name": "string",
                  "durationDays": number,
                  "stories": [
                    {
                      "role": "string",
                      "feature": "string",
                      "userStory": "string"
                    }
                  ]
                }
              ]
            }
            
            Rules:
            - You must generate at least 5 sprints (no less than 5)
            - order must start at 1 and increment sequentially
            - priority must be HIGH, MEDIUM, or LOW
            - HIGH = authentication, security, core system features
            - MEDIUM = main functional business features
            - LOW = enhancements or optional features
            - Each sprint must have 3–6 user stories
            - Do NOT repeat user stories across sprints
            - Distribute work logically across sprints (foundation → core → advanced → polish → extras)
            - Return ONLY JSON
            
            Context:
            Generate sprints for this project:
            """ + brd;
        String escapedPrompt = prompt
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n");
        String jsonBody = """
            {
              "contents": [{
                "parts": [{
                  "text": "%s"
                }]
              }]
            }
            """.formatted(escapedPrompt);

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
                .header("x-goog-api-key", System.getenv("GEMINI_API_KEY"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = client.send(request,HttpResponse.BodyHandlers.ofString());

        String stringJson = response.body();
        ObjectMapper mapper = new ObjectMapper();

        // make response a json
        JsonNode root = mapper.readTree(stringJson);

        JsonNode candidates = root.path("candidates");

        if (!candidates.isArray() || candidates.isEmpty()) {
            throw new RuntimeException("No candidates returned: " + root);
        }

        String outputText = candidates
                .get(0)
                .path("content")
                .path("parts")
                .get(0)
                .path("text")
                .asText()
                .replace("```json", "")
                .replace("```", "")
                .trim();

        AiSprintResponse resp = mapper.readValue(outputText, AiSprintResponse.class);

        return resp;
    }
}
