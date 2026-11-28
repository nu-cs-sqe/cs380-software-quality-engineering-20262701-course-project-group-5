package catan.mvc_util;

import java.util.ArrayList;
import java.util.List;

public class Observed {

    private final List<Observer> observers = new ArrayList<>();

    protected void notifyObservers() {
        observers.forEach(Observer::update);
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

}
