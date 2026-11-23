package observer_pattern.WeatherApp;

public class StatisticsDisplay implements WeatherObserver {
    private double maxTemp = Double.MIN_VALUE;
    private double minTemp = Double.MAX_VALUE;
    private double tempSum = 0.0;
    private int numReadings = 0;

    public StatisticsDisplay(WeatherObservable weatherData) {
        weatherData.addObserver(this);
    }

    @Override
    public void update(WeatherEvent event) {
        double temp = event.temperature();
        tempSum += temp;
        numReadings++;

        if (temp > maxTemp)
            maxTemp = temp;
        if (temp < minTemp)
            minTemp = temp;

        System.out.printf("Avg/Max/Min Temperature: %.1f / %.1f / %.1f%n",
                (tempSum / numReadings), maxTemp, minTemp);
    }
}