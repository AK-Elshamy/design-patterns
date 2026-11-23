package observer_pattern.WeatherApp;

public class ForecastDisplay implements WeatherObserver {
    private double lastPressure = 1013.2;

    public ForecastDisplay(WeatherObservable weatherData) {
        weatherData.addObserver(this);
    }

    @Override
    public void update(WeatherEvent event) {
        double currentPressure = event.pressure();
        String forecast;

        if (currentPressure > lastPressure) {
            forecast = "Improving weather on the way!";
        } else if (currentPressure == lastPressure) {
            forecast = "More of the same.";
        } else {
            forecast = "Watch out for cooler, rainy weather.";
        }

        lastPressure = currentPressure;
        System.out.println("Forecast: " + forecast);
    }
}