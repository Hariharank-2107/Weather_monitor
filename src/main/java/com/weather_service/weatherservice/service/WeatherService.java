package com.weather_service.weatherservice.service;

import com.weather_service.weatherservice.model.WeatherData;
import com.weather_service.weatherservice.repository.WeatherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WeatherService {

    private final WeatherRepository repository;

    public List<WeatherData> getByMonth(Integer month) {
        return repository.findByMonth(month);
    }

    public List<WeatherData> getByDate(LocalDate date) {
        List<WeatherData> data = repository.findByWeatherDate(date);

        if (data.isEmpty()) {
            throw new RuntimeException("No data found");
        }

        return data;
    }

    public List<Map<String, Object>> getYearSummary(Integer year) {

        List<WeatherData> dataList = repository.findByYear(year);

        Map<Integer, List<Double>> monthTempMap = new HashMap<>();

        for (WeatherData data : dataList) {
            if (data.getTemperature() != null) {
                monthTempMap
                        .computeIfAbsent(data.getMonth(), k -> new ArrayList<>())
                        .add(data.getTemperature());
            }
        }

        List<Map<String, Object>> result = new ArrayList<>();

        for (Integer month : monthTempMap.keySet()) {

            List<Double> temps = monthTempMap.get(month);
            Collections.sort(temps);

            double max = Collections.max(temps);
            double min = Collections.min(temps);
            double median = calculateMedian(temps);

            Map<String, Object> map = new HashMap<>();
            map.put("month", month);
            map.put("maxTemp", max);
            map.put("minTemp", min);
            map.put("medianTemp", median);

            result.add(map);
        }

        return result;
    }

    private double calculateMedian(List<Double> list) {
        int size = list.size();
        if (size % 2 == 0) {
            return (list.get(size / 2 - 1) + list.get(size / 2)) / 2.0;
        } else {
            return list.get(size / 2);
        }
    }
}