package om.ollama.java;

import dev.langchain4j.agent.tool.Tool;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@ApplicationScoped
public class TripTools {
    private HttpClient httpClient;

    @ConfigProperty(name = "geocode_maps_api_key")
    String geoCodeApiKey;

    @PostConstruct
    public void init() {
        this.httpClient = HttpClient.newBuilder().build();
    }

    @Tool()
    public String coordinates(String city) throws IOException, InterruptedException {
        final String COORDINATE_API = "https://geocode.maps.co/search?q=%s&api_key=%s";
        final String coordinateApi = String.format(COORDINATE_API, URLEncoder.encode(city), geoCodeApiKey);
        HttpRequest coordinateRequest = HttpRequest.newBuilder().uri(URI.create(coordinateApi)).build();
        HttpResponse<String> send = this.httpClient.send(coordinateRequest, HttpResponse.BodyHandlers.ofString());
        String body = send.body();
        return CoordinateExtractor.parse(body);
    }


    @Tool
    public String weather(String location) {
        // Simulate a weather API call
        return switch (location.toLowerCase()) {
            case "paris" -> "Rainy";
            case "barcelona" -> "Sunny";
            default -> "Unknown";
        };
    }

    @Tool
    public String activity(String weather) {
        return switch (weather.toLowerCase()) {
            case "rainy" -> "Visit a museum";
            case "sunny" -> "Go to the beach";
            default -> "Stay indoors with a good book";
        };
    }
}