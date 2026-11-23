package observer_pattern.WeatherApp;

public class CurrentConditionsDisplay implements WeatherObserver {

    public CurrentConditionsDisplay(WeatherObservable weatherData) {
        weatherData.addObserver(this);
    }

    @Override
    public void update(WeatherEvent event) {
        System.out.printf("Current Conditions: %.1f°C | %.1f%% humidity%n",
                event.temperature(), event.humidity());
    }
}