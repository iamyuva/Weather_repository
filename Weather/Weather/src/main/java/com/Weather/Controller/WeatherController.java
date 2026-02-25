package com.Weather.Controller;

import com.Weather.Entity.Weather;
import com.Weather.Service.WeatherService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    @Autowired
    private WeatherService service;

    @PostMapping("/upload")
    public String uploadCSV(@RequestParam MultipartFile file) {
        service.uploadCSV(file);
        return "CSV uploaded successfully";
    }

    @GetMapping("/filter")
    public List<Weather> filter(@RequestParam String start,@RequestParam String end,@RequestParam String sortBy,
            @RequestParam String direction) {

        return service.filterWeather(start, end, sortBy, direction);
    }
}