package weatherstation.display;

/**
 * Interface implemented by every display element.
 * It only requires a display() method so any concrete display knows how
 * to show its own data on screen (in this case, the console).
 */
public interface DisplayElement {

    /**
     * Displays the current data held by this display element.
     */
    void display();
}
