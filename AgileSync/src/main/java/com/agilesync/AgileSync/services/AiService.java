package com.agilesync.AgileSync.services;

import com.agilesync.AgileSync.dto.AiProjectResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class AiService {
    final String API_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent";

    public Object generateProjectPlan(String brd) throws IOException, InterruptedException {

        HttpClient client = HttpClient.newHttpClient();
        String prompt = """
            You are a system that generates Agile sprint planning data.
            
            Return ONLY valid strict JSON (no markdown, no explanations, no extra text).
            
            JSON STRUCTURE:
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
                      "userStory": "string",
                      "testCases": [
                        {
                          "testId": "string",
                          "description": "string",
                          "expectedResults": "string",
                          "status": "string",
                          "steps": [
                            {
                              "testOrder": number,
                              "description": "string"
                            }
                          ]
                        }
                      ]
                    }
                  ]
                }
              ]
            }
            
        STRICT RULES:
        - Generate at least 5 sprints
        - order must start at 1 and increment by 1
        - Each sprint must have 3–6 user stories
        - Do NOT repeat user stories across sprints
        - Do NOT repeat features across ANY sprint (each feature must be unique in the entire output)
        - Do NOT reuse, rephrase, or slightly modify an existing feature in another sprint
        - Ensure feature uniqueness is global across all sprints, not just within a sprint
        - Do NOT generate the same number of user stories for every sprint
        - Vary the number of user stories per sprint naturally (3–6 based on complexity)
        - priority must only be: HIGH, MEDIUM, LOW
        - HIGH = authentication, security, core system features
        - MEDIUM = main business features
        - LOW = enhancements or optional features
        - NO extra fields allowed (no id, no sprint inside stories, no null values)
        - ALL objects must be valid JSON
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

        AiProjectResponse resp = mapper.readValue(outputText, AiProjectResponse.class);

        return resp;
    }

}
