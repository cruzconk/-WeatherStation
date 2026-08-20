package weatherstation.display;

import weatherstation.observer.Observer;
import weatherstation.observer.Subject;

/**
 * Concrete display that shows only the current barometric pressure.
 * This is the display requested by the exercise: add a new display
 * that shows only the atmospheric pressure.
 */
public class PressureDisplay implements Observer, DisplayElement {

    private float pressure;
    private Subject weatherData;

    public PressureDisplay(Subject weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        this.pressure = pressure;
        display();
    }

    @Override
    public void display() {
        System.out.println("Pressure: " + pressure + " inHg");
    }
}
