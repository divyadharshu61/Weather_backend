package com.kce.weather;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private WeatherService service;

    @PostMapping("/upload")
    public String uploadCSV(@RequestParam("file") MultipartFile file) {
        return service.uploadCSV(file);
    }

    @GetMapping("/date/{date}")
    public List<WeatherEntity> getByDate(@PathVariable String date) {
        return service.getByDate(LocalDate.parse(date));
    }

    @GetMapping("/month/{month}")
    public List<WeatherEntity> getByMonth(@PathVariable int month) {
        return service.getByMonth(month);
    }

    @GetMapping("/stats/{year}/{month}")
    public String getStats(@PathVariable int year,
                           @PathVariable int month) {

        Double max = service.getMaxTemperature(year, month);
        Double min = service.getMinTemperature(year, month);
        Double avg = service.getMedianTemperature(year, month);

        return String.format(
                "Year %d Month %d → Max %.2f Avg %.2f Min %.2f",
                year, month, max, avg, min
        );
    }
}