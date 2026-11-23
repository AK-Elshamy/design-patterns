package observer_pattern;

import observer_pattern.WeatherApp.*;

public class Main {
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();

        WeatherObserver currentDisplay = new CurrentConditionsDisplay(weatherData);
        WeatherObserver statisticsDisplay = new StatisticsDisplay(weatherData);
        WeatherObserver forecastDisplay = new ForecastDisplay(weatherData);

        System.out.println("--- First Update ---");
        weatherData.setMeasurements(28.5, 65.0, 1012.0);

        System.out.println("\n--- Second Update (After Removing ForecastDisplay) ---");
        weatherData.removeObserver(forecastDisplay);
        weatherData.setMeasurements(31.0, 70.0, 1009.5);
    }
}