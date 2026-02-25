package com.Weather.Service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.Weather.Entity.Weather;

public interface WeatherService {
    void uploadCSV(MultipartFile file);
    List<Weather> filterWeather(String start,String end,String sortBy,String direction);
}