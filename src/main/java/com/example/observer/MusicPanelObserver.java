package com.example.observer;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;
import java.awt.Toolkit;

public class MusicPanelObserver implements TimeObserver {
    private final Circle disc;
    private final Label stateLabel;
    private int period = 7;
    private int finishAt = -1;
    private int seconds;
    private boolean active;
    public MusicPanelObserver(Circle disc, Label stateLabel) { this.disc = disc; this.stateLabel = stateLabel; }
    public void setPeriod(int period) { this.period = period; stateLabel.setText("Клип будет запускаться через " + period + " секунд"); }
    @Override public void update() {
        if (!active) return;
        seconds++;
        if (seconds % period == 0) {
            
            playClip(); finishAt = seconds + 3;
        }
        if (seconds == finishAt) {
            disc.setFill(Color.web("#34495e")); disc.setRotate(0); stateLabel.setText("Клип остановлен. Ожидание следующего сигнала.");
        }
    }
    public void start() { active = true; stateLabel.setText("Музыкальный сигнал включён"); }
    public void stop() { active = false; stateLabel.setText("Музыкальный сигнал выключен"); }
    @Override public void reset() {
        seconds = 0;
        finishAt = -1;
        disc.setFill(Color.web("#34495e"));
        disc.setRotate(0);
        stateLabel.setText("Клип будет запускаться через " + period + " секунд");
    }
    private void playClip() {
        Toolkit.getDefaultToolkit().beep();
        disc.setFill(Color.web("#f5b041"));
        stateLabel.setText("Музыкальный клип воспроизводится 3 секунды");
        ScaleTransition scale = new ScaleTransition(Duration.millis(350), disc);
        scale.setToX(1.22); scale.setToY(1.22); scale.setAutoReverse(true); scale.setCycleCount(6);
        FadeTransition fade = new FadeTransition(Duration.millis(350), disc);
        fade.setToValue(0.55); fade.setAutoReverse(true); fade.setCycleCount(6);
        new ParallelTransition(scale, fade).play();
    }
}
