package com.weather.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.weather.config.Config;
import com.weather.model.WeatherResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Locale;

//Сервис для работы с Яндекс.Погоды API
public class WeatherService {
    private static final Logger logger = LoggerFactory.getLogger(WeatherService.class);

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final String apiKey;

    public WeatherService() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
        this.objectMapper = new ObjectMapper();
        this.apiKey = Config.getApiKey();
        if (apiKey.isEmpty()) {
            logger.error("API ключ не установлен! Проверьте application.properties");
        }
    }

    /**
     * Получение погоды для координат
     * @param latitude широта
     * @param longitude долгота
     * @param limit количество суток прогноза
     * @return WeatherResponse
     */
    public WeatherResponse getWeather(double latitude, double longitude, int limit) {
        WeatherResponse response = new WeatherResponse();

        try {
            String url = String.format(
                    Locale.US,
                    "%s?lat=%.6f&lon=%.6f&limit=%d&hours=false",
                    Config.getApiUrl(), latitude, longitude, limit
            );
            logger.info("GET {}", url);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("X-Yandex-Weather-Key", apiKey)
                    .header("Accept", "application/json")
                    .timeout(Duration.ofSeconds(30))
                    .GET()
                    .build();

            HttpResponse<String> httpResponse =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (httpResponse.statusCode() / 100 != 2) {
                logger.error("Ошибка API: статус {} — {}", httpResponse.statusCode(), httpResponse.body());
                throw new RuntimeException("API вернул статус: " + httpResponse.statusCode());
            }

            JsonNode jsonNode = objectMapper.readTree(httpResponse.body());
            response.setRawJson(jsonNode);

            // JSON ОТВЕТ
            System.out.println("\n    ПОЛНЫЙ JSON ОТВЕТ    ");
            System.out.println(objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonNode));
            System.out.println("====================================================================\n");

            // fact.temp
            JsonNode factTemp = jsonNode.path("fact").path("temp");
            if (factTemp.isNumber()) {
                int currentTemp = factTemp.asInt();
                response.setCurrentTemp(currentTemp);
                logger.info("Текущая температура: {}°C", currentTemp);
            }

            // forecasts[*].parts.day.temp_avg
            JsonNode forecasts = jsonNode.path("forecasts");
            double sum = 0;
            int count = 0;
            if (forecasts.isArray()) {
                for (JsonNode f : forecasts) {
                    JsonNode tempAvgNode = f.path("parts").path("day").path("temp_avg");
                    if (tempAvgNode.isNumber()) {
                        int t = tempAvgNode.asInt();
                        response.addDailyTemperature(t);
                        sum += t;
                        count++;
                    }
                }
            }
            if (count > 0) {
                double avg = sum / count;
                response.setAverageTemp(avg);
                logger.info("Средняя температура за {} дней: {}°C", count, String.format("%.2f", avg));
            }

        } catch (IOException | InterruptedException e) {
            logger.error("Ошибка при выполнении запроса: ", e);
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            throw new RuntimeException("Не удалось получить данные о погоде", e);
        }

        return response;
    }
}
