package com.weather_service.weatherservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;


@Data
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class WeatherData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDate weatherDate;
    private Integer year;
    private Integer month;
    private Double temperature;
    private Double humidity;
    private Double pressure;
    private String weatherCondition;
    private Double heatIndex;
}
