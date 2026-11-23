package observer_pattern.WeatherApp;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class WeatherData implements WeatherObservable {

    private double temperature;
    private double humidity;
    private double pressure;
    private final List<WeatherObserver> observers = new ArrayList<>();

    @Override
    public void addObserver(WeatherObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(WeatherObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        WeatherEvent event = new WeatherEvent(temperature, humidity, pressure);

        // take snapshot of observers to avoid ConcurrentModificationException
        // avoid holding lock while notifying observers in Multi-threaded environment
        var currentObservers = new CopyOnWriteArrayList<>(observers);
        for (WeatherObserver observer : currentObservers) {
            observer.update(event);
        }
    }

    public void setMeasurements(double temperature, double humidity, double pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        notifyObservers();
    }

}