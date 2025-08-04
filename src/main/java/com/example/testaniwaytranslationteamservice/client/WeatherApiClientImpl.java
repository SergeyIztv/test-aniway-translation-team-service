package com.example.testaniwaytranslationteamservice.client;

import com.example.testaniwaytranslationteamservice.dto.weather.WeatherApiResponse;
import com.example.testaniwaytranslationteamservice.dto.weather.WeatherResponse;
import com.example.testaniwaytranslationteamservice.exception.WeatherApiException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class WeatherApiClientImpl implements WeatherApiClient {
    private final WebClient webClient;
    public String currentWeatherApiPath = "/current.json";

    @Override
    public Mono<WeatherApiResponse> fetchWeather(String query) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(currentWeatherApiPath)
                        .queryParam("q", query)
                        .build())
                .retrieve()
                .onStatus(HttpStatusCode::isError, response ->
                        response.bodyToMono(String.class)
                                .flatMap(error -> Mono.error(new WeatherApiException(
                                        "API error: " + response.statusCode() + ", Body: " + error
                                )))
                )
                .bodyToMono(WeatherApiResponse.class);
    }
}
