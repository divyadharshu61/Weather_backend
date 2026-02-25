package com.kce.weather;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface WeatherRepository extends JpaRepository<WeatherEntity, Long> {

    List<WeatherEntity> findByDate(LocalDate date);

    @Query("SELECT w FROM WeatherEntity w WHERE MONTH(w.date) = :month")
    List<WeatherEntity> findByMonth(int month);

    @Query("SELECT MAX(w.temperature) FROM WeatherEntity w WHERE YEAR(w.date)=:year AND MONTH(w.date)=:month")
    Double findMaxTemperature(int year, int month);

    @Query("SELECT MIN(w.temperature) FROM WeatherEntity w WHERE YEAR(w.date)=:year AND MONTH(w.date)=:month")
    Double findMinTemperature(int year, int month);

    @Query("SELECT AVG(w.temperature) FROM WeatherEntity w WHERE YEAR(w.date)=:year AND MONTH(w.date)=:month")
    Double findAvgTemperature(int year, int month);
}