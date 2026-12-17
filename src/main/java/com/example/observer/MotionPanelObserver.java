package com.example.observer;

import javafx.animation.TranslateTransition;
import javafx.scene.control.Label;
import javafx.scene.shape.Polygon;
import javafx.util.Duration;

public class MotionPanelObserver implements TimeObserver {
    private final Polygon arrow;
    private final Label stateLabel;
    private int period = 20;
    private int seconds;
    private boolean active;
    public MotionPanelObserver(Polygon arrow, Label stateLabel) { this.arrow = arrow; this.stateLabel = stateLabel; }
    public void setPeriod(int period) { this.period = period; stateLabel.setText("Анимация повторяется через " + period + " секунд"); }
    @Override public void update() { if (active && ++seconds % period == 0) startAnimation(); }
    public void start() { active = true; stateLabel.setText("Анимация движения включена"); }
    public void stop() { active = false; stateLabel.setText("Анимация движения выключена"); }
    @Override public void reset() {
        seconds = 0;
        arrow.setTranslateX(0);
        stateLabel.setText("Анимация повторяется через " + period + " секунд");
    }
    private void startAnimation() {
        stateLabel.setText("Запущена анимация движения");
        arrow.setTranslateX(0);
        TranslateTransition move = new TranslateTransition(Duration.seconds(2.2), arrow);
        move.setToX(155); move.setAutoReverse(true); move.setCycleCount(2);
        move.setOnFinished(event -> stateLabel.setText("Ожидание следующего запуска"));
        move.play();
    }
}
