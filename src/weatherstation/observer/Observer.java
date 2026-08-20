package weatherstation.observer;

/**
 * Observer interface.
 * Every class that wants to receive weather updates must implement this
 * interface and register itself with a Subject (WeatherData).
 */
public interface Observer {

    /**
     * Called by the Subject whenever its measurements change.
     *
     * @param temperature current temperature (Celsius)
     * @param humidity    current relative humidity (%)
     * @param pressure    current barometric pressure
     */
    void update(float temperature, float humidity, float pressure);
}
