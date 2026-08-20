package weatherstation.observer;

/**
 * Subject interface.
 * Objects use this interface to register as observers and to remove
 * themselves from being observers.
 */
public interface Subject {

    /**
     * Registers a new observer to receive updates.
     * @param o the observer to register
     */
    void registerObserver(Observer o);

    /**
     * Removes an observer so it stops receiving updates.
     * @param o the observer to remove
     */
    void removeObserver(Observer o);

    /**
     * Notifies all currently registered observers of a state change.
     */
    void notifyObservers();
}
