package com.example.testaniwaytranslationteamservice.client;

import com.example.testaniwaytranslationteamservice.dto.weather.WeatherApiResponse;
import reactor.core.publisher.Mono;

public interface WeatherApiClient {
    Mono<WeatherApiResponse> fetchWeather(String query);
}
