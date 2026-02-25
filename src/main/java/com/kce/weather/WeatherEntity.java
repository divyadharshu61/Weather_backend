package com.kce.weather;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "weather")
public class WeatherEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private double temperature;
    private double humidity;
    private double pressure;
    private double heatIndex;
    public WeatherEntity() {}
    public WeatherEntity(LocalDate date, double temperature,double humidity, double pressure,double heatIndex) {

        this.date = date;
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        this.heatIndex = heatIndex;
    }
    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getHumidity() {
        return humidity;
    }

    public double getPressure() {
        return pressure;
    }

    public double getHeatIndex() {
        return heatIndex;
    }
}