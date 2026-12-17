package com.example.observer;

import javafx.animation.TranslateTransition;
import javafx.scene.control.Label;
import javafx.scene.shape.Polygon;
import javafx.util.Duration;

public class MotionPanelObserver implements TimeObserver {
    private final Polygon arrow;
    private final Label stateLabel;
    private int period = 20;
    public MotionPanelObserver(Polygon arrow, Label stateLabel) { this.arrow = arrow; this.stateLabel = stateLabel; }
    public void setPeriod(int period) { this.period = period; stateLabel.setText("Анимация повторяется через " + period + " секунд"); }
    @Override public void update(TimeServer server) { if (server.getState() > 0 && server.getState() % period == 0) startAnimation(); }
    private void startAnimation() {
        stateLabel.setText("Запущена анимация движения");
        arrow.setTranslateX(0);
        TranslateTransition move = new TranslateTransition(Duration.seconds(2.2), arrow);
        move.setToX(155); move.setAutoReverse(true); move.setCycleCount(2);
        move.setOnFinished(event -> stateLabel.setText("Ожидание следующего запуска"));
        move.play();
    }
}
