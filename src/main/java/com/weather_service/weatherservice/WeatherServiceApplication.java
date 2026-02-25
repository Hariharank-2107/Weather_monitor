package com.weather_service.weatherservice;

import com.weather_service.weatherservice.repository.WeatherRepository;
import com.weather_service.weatherservice.service.CsvLoaderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class WeatherServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(WeatherServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner run(CsvLoaderService service,
                          WeatherRepository repository) {
        return args -> {
            // Load CSV only if table is empty
            if (repository.count() == 0) {
                service.loadData();
                System.out.println("CSV Data Loaded Successfully 🚀");
            } else {
                System.out.println("Data already exists. Skipping CSV load.");
            }
        };
    }
}