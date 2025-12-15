package io.image.agent.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class LLMService {

    @Value("${openai.apiKey:}")
    private String apiKey;

    public boolean enabled() {
        return apiKey != null && !apiKey.isBlank();
    }

    public String generateStructuredOutput(String scene, String infoJson) throws Exception {
        if (!enabled()) return null;

        String prompt = "Produce a compact JSON object with fields 'scene' and 'info' (info should be the provided JSON). Return only JSON.";
        String userContent = String.format("%s\n\nScene: %s\nInfo: %s", prompt, scene, infoJson == null ? "null" : infoJson);

        String body = "{\"model\":\"gpt-4o-mini\",\"messages\":[{\"role\":\"user\",\"content\":\"" + escape(userContent) + "\"}]}";

        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create("https://api.openai.com/v1/chat/completions"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + apiKey)
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> resp = client.send(req, HttpResponse.BodyHandlers.ofString());
        if (resp.statusCode() / 100 != 2) {
            throw new RuntimeException("OpenAI request failed: " + resp.statusCode() + " " + resp.body());
        }

        // crude extraction: find first occurrence of "content"
        String text = resp.body();
        int idx = text.indexOf("\"content\":");
        if (idx >= 0) {
            int start = text.indexOf('\"', idx + 10);
            start = text.indexOf('\"', start + 1) + 1;
            int end = text.indexOf('\"', start);
            if (start > 0 && end > start) {
                String extracted = text.substring(start, end);
                return unescape(extracted);
            }
        }
        return resp.body();
    }

    private static String escape(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
    }

    private static String unescape(String s) {
        return s.replace("\\n", "\n").replace("\\\"", "\"").replace("\\\\", "\\");
    }
}
