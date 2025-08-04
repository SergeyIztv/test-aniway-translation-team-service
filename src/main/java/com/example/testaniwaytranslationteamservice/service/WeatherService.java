package com.example.testaniwaytranslationteamservice.service;

import com.example.testaniwaytranslationteamservice.client.WeatherApiClient;
import com.example.testaniwaytranslationteamservice.dto.weather.WeatherApiResponse;
import com.example.testaniwaytranslationteamservice.dto.weather.WeatherResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class WeatherService {
    private final WeatherApiClient weatherApiClient;

    public Mono<WeatherResponse> getWeather(String query) {
        return weatherApiClient.fetchWeather(query)
                .map(WeatherResponse::toDto);
    }
}
