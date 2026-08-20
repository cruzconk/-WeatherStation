package weatherstation.display;

import weatherstation.observer.Observer;
import weatherstation.observer.Subject;

/**
 * Concrete display that computes and shows the Heat Index (HI), a measure
 * of how hot it actually feels when relative humidity is combined with
 * the air temperature.
 *
 * This is the "Reto" (challenge) requested at the end of the exercise:
 * add a new display that shows the Heat Index.
 *
 * Formula (as given in the class handout):
 * HI = c1 + c2*T + c3*R + c4*T*R + c5*T^2 + c6*R^2 + c7*T^2*R
 *      + c8*T*R^2 + c9*T^2*R^2
 *
 * where T = dry bulb temperature and R = relative humidity (0-100).
 */
public class HeatIndexDisplay implements Observer, DisplayElement {

    private float heatIndex = 0.0f;
    private Subject weatherData;

    public HeatIndexDisplay(Subject weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        heatIndex = computeHeatIndex(temperature, humidity);
        display();
    }

    /**
     * Computes the heat index using the coefficients provided in the
     * class handout.
     *
     * @param t dry bulb temperature
     * @param rh relative humidity (0-100)
     * @return the computed heat index
     */
    private float computeHeatIndex(float t, float rh) {
        double c1 = -8.78469475556;
        double c2 = 1.61139411;
        double c3 = 2.33854883889;
        double c4 = -0.14611605;
        double c5 = -0.012308094;
        double c6 = -0.0164248277778;
        double c7 = 2.211732E-3;
        double c8 = 7.2546E-4;
        double c9 = -3.582E-6;

        double result = c1 + (c2 * t) + (c3 * rh) + (c4 * t * rh)
                + (c5 * t * t) + (c6 * rh * rh)
                + (c7 * t * t * rh) + (c8 * t * rh * rh)
                + (c9 * t * t * rh * rh);

        return (float) result;
    }

    @Override
    public void display() {
        System.out.println("Heat index is " + heatIndex);
    }
}
