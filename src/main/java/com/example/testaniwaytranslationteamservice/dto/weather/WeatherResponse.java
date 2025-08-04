package com.example.testaniwaytranslationteamservice.dto.weather;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WeatherResponse {
    private String city;
    private double temperature;
    private String condition;

    public static WeatherResponse toDto(WeatherApiResponse weatherApiResponse) {
        return WeatherResponse
                .builder()
                .city(weatherApiResponse.location.name)
                .temperature(weatherApiResponse.current.temp_c)
                .condition(weatherApiResponse.current.condition.text)
                .build();
    }
}
