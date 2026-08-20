package weatherstation.display;

import weatherstation.observer.Observer;
import weatherstation.observer.Subject;

/**
 * Concrete display that shows the current conditions
 * (temperature and humidity) using the latest measurements
 * pushed by the Subject.
 */
public class CurrentConditionsDisplay implements Observer, DisplayElement {

    private float temperature;
    private float humidity;
    private Subject weatherData;

    public CurrentConditionsDisplay(Subject weatherData) {
        this.weatherData = weatherData;
        // Register this display as an observer of the given subject.
        weatherData.registerObserver(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        display();
    }

    @Override
    public void display() {
        System.out.println("Current conditions: " + temperature
                + "C degrees and " + humidity + "% humidity");
    }
}
