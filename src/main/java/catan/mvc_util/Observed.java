package catan.mvc_util;

import java.util.ArrayList;
import java.util.List;

public abstract class Observed {
    private final List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) { observers.remove(observer); }

    protected void notifyObservers() {
        observers.forEach(Observer::update);
    }
}
