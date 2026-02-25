package com.kce.weather;

import com.opencsv.CSVReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class WeatherService {

    @Autowired
    private WeatherRepository repo;

    public String uploadCSV(MultipartFile file) {

        try (CSVReader reader =
                new CSVReader(new InputStreamReader(file.getInputStream()))) {

            List<String[]> rows = reader.readAll();

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd-MM-yyyy");

            for (int i = 1; i < rows.size(); i++) {

                String[] row = rows.get(i);

                LocalDate date = LocalDate.parse(row[0], formatter);
                double temp = Double.parseDouble(row[1]);
                double humidity = Double.parseDouble(row[2]);
                double pressure = Double.parseDouble(row[3]);
                double heatIndex = Double.parseDouble(row[4]);

                WeatherEntity record =
                        new WeatherEntity(date, temp, humidity, pressure, heatIndex);

                repo.save(record);
            }

            return "CSV Uploaded Successfully";

        } catch (Exception e) {
            e.printStackTrace();
            return "Upload Failed";
        }
    }

    public List<WeatherEntity> getByDate(LocalDate date) {
        return repo.findByDate(date);
    }

    public List<WeatherEntity> getByMonth(int month) {
        return repo.findByMonth(month);
    }

    public Double getMaxTemperature(int year, int month) {
        return repo.findMaxTemperature(year, month);
    }

    public Double getMinTemperature(int year, int month) {
        return repo.findMinTemperature(year, month);
    }

    public Double getMedianTemperature(int year, int month) {
        return repo.findAvgTemperature(year, month);
    }
}