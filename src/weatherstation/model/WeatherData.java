package weatherstation.model;

import java.util.ArrayList;
import java.util.List;

import weatherstation.observer.Observer;
import weatherstation.observer.Subject;

/**
 * WeatherData is the ConcreteSubject of the Observer pattern.
 * It keeps track of the current weather measurements (temperature,
 * humidity and barometric pressure) and notifies every registered
 * observer whenever those measurements change.
 */
public class WeatherData implements Subject {

    // List of observers currently subscribed to this subject.
    private List<Observer> observers;

    // Current weather measurements.
    private float temperature;
    private float humidity;
    private float pressure;

    public WeatherData() {
        observers = new ArrayList<Observer>();
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        // Push the latest measurements to every observer.
        for (Observer observer : observers) {
            observer.update(temperature, humidity, pressure);
        }
    }

    /**
     * Called whenever the weather measurements have been updated.
     * Notifies all observers so they can refresh their displays.
     */
    public void measurementsChanged() {
        notifyObservers();
    }

    /**
     * Simulates new measurements arriving from the sensors and triggers
     * the notification of all observers.
     */
    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        measurementsChanged();
    }

    public float getTemperature() {
        return temperature;
    }

    public float getHumidity() {
        return humidity;
    }

    public float getPressure() {
        return pressure;
    }
}
