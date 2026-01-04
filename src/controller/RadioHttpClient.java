package controller;

import java.net.http.HttpClient;
import java.time.Duration;

public class RadioHttpClient {
    private final HttpClient client;

    public RadioHttpClient(HttpClient client) {
        this.client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
    }

    public String fetchXml(String urlString) throws Exception {

    }
}
