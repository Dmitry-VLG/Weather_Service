package com.weather.service;


import com.weather.model.WeatherResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;


import static org.junit.jupiter.api.Assertions.*;


class WeatherServiceTest {
    private WeatherService weatherService;


    @BeforeEach
    void setUp() {
        weatherService = new WeatherService();
    }


    @Test
    @DisplayName("Проверка создания сервиса")
    void testServiceCreation() {
        assertNotNull(weatherService, "Сервис должен быть создан");
    }


    @Test
    @DisplayName("Проверка модели WeatherResponse")
    void testWeatherResponseModel() {
        WeatherResponse response = new WeatherResponse();
        response.setCurrentTemp(20);
        response.setAverageTemp(18.5);
        response.addDailyTemperature(17);
        response.addDailyTemperature(20);


        assertEquals(20, response.getCurrentTemp());
        assertEquals(18.5, response.getAverageTemp(), 0.01);
        assertEquals(2, response.getDailyTemperatures().size());
    }
}