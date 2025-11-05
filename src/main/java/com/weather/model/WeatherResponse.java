package com.weather.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.List;


// Модель для хранения ответа от API

@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherResponse {
    private JsonNode rawJson; // Полный JSON ответ
    private Integer currentTemp; // Текущая температура
    private Double averageTemp; // Средняя температура по прогнозу
    private final List<Integer> dailyTemperatures = new ArrayList<>();


    public JsonNode getRawJson() {
        return rawJson;
    }

    public void setRawJson(JsonNode rawJson) {
        this.rawJson = rawJson;
    }


    public Integer getCurrentTemp() {
        return currentTemp;
    }

    public void setCurrentTemp(Integer currentTemp) {
        this.currentTemp = currentTemp;
    }


    public Double getAverageTemp() {
        return averageTemp;
    }

    public void setAverageTemp(Double averageTemp) {
        this.averageTemp = averageTemp;
    }


    public List<Integer> getDailyTemperatures() {
        return dailyTemperatures;
    }

    public void addDailyTemperature(Integer temp) {
        this.dailyTemperatures.add(temp);
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== РЕЗУЛЬТАТ ЗАПРОСА ===");
                sb.append("\n   Текущая температура: ").append(currentTemp).append("°C");
                        sb.append("\n  Средняя температура за период: ")
                                .append(String.format("%.2f", averageTemp)).append("°C");
                                        sb.append("\n Температуры по дням: ").append(dailyTemperatures);
        return sb.toString();
    }
}