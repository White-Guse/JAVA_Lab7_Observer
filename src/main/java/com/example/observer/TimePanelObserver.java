package com.example.observer;

import javafx.scene.control.Label;

public class TimePanelObserver implements TimeObserver {
    private final Label timeLabel;
    private final Label messageLabel;
    public TimePanelObserver(Label timeLabel, Label messageLabel) { this.timeLabel = timeLabel; this.messageLabel = messageLabel; }
    @Override public void update(TimeServer server) {
        timeLabel.setText(String.format("%02d с", server.getState()));
        messageLabel.setText("Прошло " + server.getState() + " секунд с запуска сервера");
    }
}
