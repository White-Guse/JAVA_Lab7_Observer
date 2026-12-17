package com.example.observer;

import javafx.scene.control.Label;

public class TimePanelObserver implements TimeObserver {
    private final Label timeLabel;
    private final Label messageLabel;
    private int seconds;
    public TimePanelObserver(Label timeLabel, Label messageLabel) { this.timeLabel = timeLabel; this.messageLabel = messageLabel; }
    @Override public void update() {
        seconds++;
        timeLabel.setText(String.format("%02d с", seconds));
        messageLabel.setText("Прошло " + seconds + " секунд с запуска сервера");
    }
    @Override public void reset() {
        seconds = 0;
        timeLabel.setText("00 с");
        messageLabel.setText("Ожидание запуска сервера");
    }
}
