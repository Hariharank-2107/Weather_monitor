package com.weather_service.weatherservice.controller;

import com.weather_service.weatherservice.model.WeatherData;
import com.weather_service.weatherservice.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/weather")
@RequiredArgsConstructor
public class WeatherController {

    private final WeatherService service;

    @GetMapping("/month/{month}")
    public List<WeatherData> getByMonth(@PathVariable Integer month) {
        return service.getByMonth(month);
    }

    @GetMapping("/date/{date}")
    public List<WeatherData> getByDate(@PathVariable String date) {
        return service.getByDate(LocalDate.parse(date));
    }

    @GetMapping("/year/{year}/summary")
    public List<Map<String, Object>> getYearSummary(@PathVariable Integer year) {
        return service.getYearSummary(year);
    }
}