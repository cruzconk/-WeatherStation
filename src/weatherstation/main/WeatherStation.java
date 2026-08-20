package weatherstation.main;

import weatherstation.display.CurrentConditionsDisplay;
import weatherstation.display.ForecastDisplay;
import weatherstation.display.HeatIndexDisplay;
import weatherstation.display.PressureDisplay;
import weatherstation.display.StatisticsDisplay;
import weatherstation.model.WeatherData;

/**
 * Entry point of the application.
 * Creates the WeatherData subject and every display element, then
 * simulates three sets of incoming measurements to show how all the
 * displays get updated automatically.
 */
public class WeatherStation {

    public static void main(String[] args) {

        // The Subject: holds the weather measurements.
        WeatherData weatherData = new WeatherData();

        // Create the display elements. Each one registers itself as an
        // observer of weatherData inside its own constructor.
        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay(weatherData);
        StatisticsDisplay statisticsDisplay = new StatisticsDisplay(weatherData);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherData);
        PressureDisplay pressureDisplay = new PressureDisplay(weatherData);
        HeatIndexDisplay heatIndexDisplay = new HeatIndexDisplay(weatherData);

        // Simulate new sensor readings arriving over time.
        System.out.println("---- Reading 1 ----");
        weatherData.setMeasurements(27, 65, 30.4f);

        System.out.println("\n---- Reading 2 ----");
        weatherData.setMeasurements(29, 70, 29.2f);

        System.out.println("\n---- Reading 3 ----");
        weatherData.setMeasurements(24, 90, 29.85f);
    }
}
