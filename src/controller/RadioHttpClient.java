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

        String cleanUrl = urlString.trim();

        System.out.println("DEBUG: Hämtar URL: [" + cleanUrl + "]");

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(cleanUrl))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            System.out.println("DEBUG: Serverfel! Kod: " + response.statusCode());
            throw new Exception("Servern svarade med felkod: " + response.statusCode());
        }

        return response.body();
    }
}

