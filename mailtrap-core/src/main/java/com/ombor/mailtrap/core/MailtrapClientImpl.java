package com.ombor.mailtrap.core;

import com.ombor.mailtrap.api.EmailRequest;
import com.ombor.mailtrap.api.MailtrapClient;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Pure Java implementation of MailtrapClient.
 * Can be used in any standard Java application without Spring.
 */
public class MailtrapClientImpl implements MailtrapClient {

    private final String apiToken;
    private final String inboxId;
    private final String fromEmail;
    private final HttpClient httpClient;

    public MailtrapClientImpl(String apiToken, String inboxId, String fromEmail) {
        this.apiToken = apiToken;
        this.inboxId = inboxId;
        this.fromEmail = fromEmail;
        this.httpClient = HttpClient.newHttpClient();
    }

    @Override
    public boolean sendEmail(EmailRequest request) {
        try {
            // Mailtrap Sandbox API URL
            String url = "https://sandbox.api.mailtrap.io/api/send/" + inboxId;

            // Build JSON payload manually to keep core dependency-free
            String jsonPayload = String.format(
                    "{" +
                    "\"from\": {\"email\": \"%s\", \"name\": \"Ombor System\"}," +
                    "\"to\": [{\"email\": \"%s\"}]," +
                    "\"subject\": \"%s\"," +
                    "\"text\": \"%s\"" +
                    "}",
                    fromEmail,
                    escapeJson(request.getTo()),
                    escapeJson(request.getSubject()),
                    escapeJson(request.getText())
            );

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Api-Token", apiToken)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                    .build();

            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            // 200 OK means successful submission to Mailtrap API
            return response.statusCode() == 200;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Simple JSON escape to prevent format breaks
    private String escapeJson(String text) {
        if (text == null) return "";
        return text.replace("\"", "\\\"").replace("\n", "\\n");
    }
}
