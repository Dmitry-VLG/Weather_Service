package com.weather;


import com.weather.config.Config;
import com.weather.model.WeatherResponse;
import com.weather.service.WeatherService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import java.util.Scanner;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);


    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║ СЕРВИС МЕТЕОРОЛОГИЧЕСКИХ ДАННЫХ        ║");
        System.out.println("║ Яндекс Weather API v2                  ║");
        System.out.println("╚════════════════════════════════════════╝");


        try (Scanner scanner = new Scanner(System.in)) {
            WeatherService weatherService = new WeatherService();


            System.out.println("Введите параметры запроса или нажмите Enter для значений по умолчанию: ");


            System.out.printf("Широта [по умолчанию: %.6f]: ", Config.getDefaultLatitude());
            String latInput = scanner.nextLine().trim();
            double latitude = latInput.isEmpty() ? Config.getDefaultLatitude() : Double.parseDouble(latInput);


            System.out.printf("Долгота [по умолчанию: %.6f]: ", Config.getDefaultLongitude());
            String lonInput = scanner.nextLine().trim();
            double longitude = lonInput.isEmpty() ? Config.getDefaultLongitude() : Double.parseDouble(lonInput);


            System.out.printf("Количество дней прогноза [по умолчанию: %d]: ", Config.getDefaultLimit());
            String limitInput = scanner.nextLine().trim();
            int limit = limitInput.isEmpty() ? Config.getDefaultLimit() : Integer.parseInt(limitInput);


            System.out.println("⏳ Выполняется запрос к API...");
            WeatherResponse response = weatherService.getWeather(latitude, longitude, limit);


            System.out.println(" " + response);
            System.out.println("✅ Запрос выполнен успешно !");
        } catch (Exception e) {
            System.err.println("❌ Ошибка:" + e.getMessage());
            logger.error("Критическая ошибка в приложении: ", e);
            System.exit(1);
        }
    }
}