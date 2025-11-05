# Weather Service (Java 21, Maven)


Сервис для получения метеоданных из Яндекс Weather API v2: печатает полный JSON, `fact.temp` и среднюю `temp_avg` за N суток.


## Требования
- Java 21
- Maven 3.8+
- API ключ Яндекс.Погоды


## Быстрый старт
```bash
mvn clean package
java -jar target/weather-service-1.0.0-jar-with-dependencies.jar