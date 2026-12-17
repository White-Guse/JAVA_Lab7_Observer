package com.example.observer;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.List;

public class TimeServer implements Subject {
    private final List<TimeObserver> observers = new ArrayList<>();
    private final Timeline timer;
    private int timeState;
    private boolean active;

    public TimeServer() {
        timer = new Timeline(new KeyFrame(Duration.seconds(1), event -> tick()));
        timer.setCycleCount(Timeline.INDEFINITE);
    }

    public void start() { active = true; timer.play(); }
    public void stop() { active = false; timer.pause(); }
    public void reset() {
        timeState = 0;
        for (TimeObserver observer : observers) observer.reset();
    }

    private void tick() { timeState++; notifyAllObservers(); }
    public int getState() { return timeState; }
    public boolean isActive() { return active; }

    @Override public void attach(TimeObserver observer) { if (!observers.contains(observer)) observers.add(observer); }
    @Override public void detach(TimeObserver observer) { observers.remove(observer); }
    @Override public void notifyAllObservers() { for (TimeObserver observer : observers) observer.update(); }
}
