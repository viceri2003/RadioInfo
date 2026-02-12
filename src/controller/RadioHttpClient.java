package controller;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class RadioHttpClient {
    private final HttpClient client;

    public RadioHttpClient() {
        this.client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
    }

    public String fetchXml(String urlString) throws Exception {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlString.trim()))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new Exception("Serverfel: " + response.statusCode());
            }
            return response.body();
        } catch (java.io.IOException e) {
            throw new Exception("Ingen internetanslutning.");
        }
    }
}

