package com.weather_service.weatherservice.service;

import com.weather_service.weatherservice.model.WeatherData;
import com.weather_service.weatherservice.repository.WeatherRepository;
import lombok.RequiredArgsConstructor;
import org.apache.commons.csv.*;
import org.springframework.stereotype.Service;

import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CsvLoaderService {

    private final WeatherRepository repository;

    public void loadData() throws Exception {

        Reader reader = new InputStreamReader(
                getClass().getResourceAsStream("/testset.csv")
        );

        CSVParser csvParser =
                new CSVParser(reader,
                        CSVFormat.DEFAULT
                                .withFirstRecordAsHeader()
                                .withIgnoreHeaderCase()
                                .withTrim());

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HH:mm");

        List<WeatherData> batchList = new ArrayList<>();

        for (CSVRecord record : csvParser) {

            WeatherData data = new WeatherData();

            String rawDate = record.get("datetime_utc").trim();
            LocalDateTime dateTime = LocalDateTime.parse(rawDate, formatter);
            LocalDate date = dateTime.toLocalDate();

            data.setWeatherDate(date);
            data.setYear(date.getYear());
            data.setMonth(date.getMonthValue());

            data.setTemperature(parseDouble(record.get("_tempm")));
            data.setHumidity(parseDouble(record.get("_hum")));
            data.setPressure(parseDouble(record.get("_pressurem")));
            data.setWeatherCondition(record.get("_conds"));
            data.setHeatIndex(parseDouble(record.get("_heatindexm")));

            batchList.add(data);

            if (batchList.size() == 1000) {
                repository.saveAll(batchList);
                batchList.clear();
            }
        }

        if (!batchList.isEmpty()) {
            repository.saveAll(batchList);
        }

        csvParser.close();

        System.out.println("CSV Data Loaded Successfully 🚀");
    }
    private Double parseDouble(String value) {
        try {
            if (value == null || value.trim().isEmpty() || value.equals("-9999")) {
                return null;
            }
            return Double.parseDouble(value);
        } catch (Exception e) {
            return null;
        }
    }
}