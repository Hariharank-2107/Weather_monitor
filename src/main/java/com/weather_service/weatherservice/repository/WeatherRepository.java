package com.weather_service.weatherservice.repository;


import com.weather_service.weatherservice.model.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


@Repository
public interface WeatherRepository extends JpaRepository<WeatherData,Long>{
    List<WeatherData> findByMonth(Integer month);

    List<WeatherData> findByWeatherDate(LocalDate date);
    List<WeatherData> findByYear(Integer year);

}
