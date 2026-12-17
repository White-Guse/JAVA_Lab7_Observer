package com.example.observer;

public interface Subject {
    void attach(TimeObserver observer);
    void detach(TimeObserver observer);
    void notifyAllObservers();
}
