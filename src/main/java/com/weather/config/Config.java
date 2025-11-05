package com.weather.config;


import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Конфигурация приложения
public class Config {
    private static final Logger logger = LoggerFactory.getLogger(Config.class);
    private static final Properties properties = new Properties();


    static {
        try (InputStream input = Config.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (input != null) {
                properties.load(input);
                logger.info("Конфигурация успешно загружена");
            } else {
                logger.warn("Файл application.properties не найден");
            }
        } catch (IOException e) {
            logger.error("Ошибка загрузки конфигурации: ", e);
        }
    }


    public static String getApiKey() {
        return properties.getProperty("yandex.api.key", "");
    }

    public static String getApiUrl() {
        return properties.getProperty("yandex.api.url", "https://api.weather.yandex.ru/v2/forecast");
    }

    public static int getDefaultLimit() {
        return Integer.parseInt(properties.getProperty("default.limit", "7"));
    }

    public static double getDefaultLatitude() {
        return Double.parseDouble(properties.getProperty("default.latitude", "55.75"));
    }

    public static double getDefaultLongitude() {
        return Double.parseDouble(properties.getProperty("default.longitude", "37.62"));
    }
}