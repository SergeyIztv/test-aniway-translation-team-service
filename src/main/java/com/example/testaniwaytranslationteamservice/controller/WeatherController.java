package com.example.testaniwaytranslationteamservice.controller;

import com.example.testaniwaytranslationteamservice.dto.weather.WeatherResponse;
import com.example.testaniwaytranslationteamservice.service.WeatherService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/weather")
public class WeatherController {
    private final WeatherService weatherService;

    @GetMapping("/current")
    public Mono<WeatherResponse> getWeather(@RequestParam("q") String query) {
        return weatherService.getWeather(query);
    }
}
