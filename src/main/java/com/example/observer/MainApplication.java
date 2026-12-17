package com.example.observer;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class MainApplication extends Application {
    private final TimeServer timeServer = new TimeServer();
    private final Label statusLabel = new Label("Сервер неактивен");
    @Override public void start(Stage stage) {
        Label title = new Label("СЕРВЕР ЛОКАЛЬНОГО ВРЕМЕНИ"); title.getStyleClass().add("title");
        Button start = new Button("Запустить"), stop = new Button("Остановить"), reset = new Button("Обнулить");
        start.getStyleClass().add("start-button"); stop.getStyleClass().add("stop-button"); reset.getStyleClass().add("reset-button");
        start.setOnAction(e -> {
            timeServer.start(); updateStatus(); });
        stop.setOnAction(e -> {
            timeServer.stop(); updateStatus(); });
        reset.setOnAction(e -> timeServer.reset());
        HBox controls = new HBox(12, start, stop, reset, statusLabel); controls.setAlignment(Pos.CENTER);
        VBox top = new VBox(10, title, controls); top.setAlignment(Pos.CENTER); top.setPadding(new Insets(22)); top.getStyleClass().add("top-panel");
        HBox cards = new HBox(18, createTimeCard(), createMusicCard(), createMotionCard()); cards.setAlignment(Pos.CENTER); cards.setPadding(new Insets(26));
        Label footer = new Label("Observer: TimeServer уведомляет три независимых компонента"); footer.getStyleClass().add("footer");
        Scene scene = new Scene(new BorderPane(cards, top, null, footer, null), 1010, 570);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        stage.setTitle("Лабораторная работа 7 — Наблюдатель"); stage.setMinWidth(930); stage.setMinHeight(540); stage.setScene(scene); stage.show();
    }
    private VBox createTimeCard() {
        Label seconds = new Label("00 с"); seconds.getStyleClass().add("time-value"); Label text = new Label("Ожидание запуска сервера"); text.setWrapText(true);
        TimePanelObserver observer = new TimePanelObserver(seconds, text);
        timeServer.attach(observer);
        return card("КОМПОНЕНТ 1", "Текстовый индикатор", seconds, text, null, deviceControls(
                () -> { timeServer.attach(observer); observer.start(); },
                () -> { observer.reset(); observer.stop(); timeServer.detach(observer); }
        ));
    }
    private VBox createMusicCard() {
        Circle disc = new Circle(45, Color.web("#34495e")); disc.setStroke(Color.web("#f9e79f")); disc.setStrokeWidth(5);
        Circle middle = new Circle(12, Color.web("#ecf0f1")); Pane picture = new Pane(disc, middle); disc.setCenterX(82); disc.setCenterY(60); middle.setCenterX(82); middle.setCenterY(60); picture.setPrefSize(165, 120);
        Label text = new Label("Клип будет запускаться через 7 секунд"); text.setWrapText(true); MusicPanelObserver observer = new MusicPanelObserver(disc, text); timeServer.attach(observer);
        Slider slider = slider(3, 12, 7, 3); slider.valueProperty().addListener((o, a, b) -> observer.setPeriod(b.intValue()));
        return card("КОМПОНЕНТ 2", "Музыкальный сигнал", picture, text, slider, deviceControls(
                () -> { timeServer.attach(observer); observer.start(); },
                () -> { observer.reset(); observer.stop(); timeServer.detach(observer); }
        ));
    }
    private VBox createMotionCard() {
        Rectangle road = new Rectangle(210, 8, Color.web("#566573")); road.setArcWidth(8); road.setArcHeight(8); road.setX(16); road.setY(100);
        Polygon arrow = new Polygon(18, 82, 54, 105, 18, 128, 27, 105); arrow.setFill(Color.web("#e74c3c")); Pane picture = new Pane(road, arrow); picture.setPrefSize(245, 120);
        Label text = new Label("Анимация повторяется через 20 секунд"); text.setWrapText(true); MotionPanelObserver observer = new MotionPanelObserver(arrow, text); timeServer.attach(observer);
        Slider slider = slider(10, 30, 20, 5); slider.valueProperty().addListener((o, a, b) -> observer.setPeriod(b.intValue()));
        return card("КОМПОНЕНТ 3", "Анимация движения", picture, text, slider, deviceControls(
                () -> { timeServer.attach(observer); observer.start(); },
                () -> { observer.reset(); observer.stop(); timeServer.detach(observer); }
        ));
    }
    private Slider slider(int min, int max, int value, int tick) { Slider slider = new Slider(min, max, value); slider.setShowTickLabels(true); slider.setShowTickMarks(true); slider.setMajorTickUnit(tick); return slider; }
    private HBox deviceControls(Runnable startAction, Runnable stopAction) {
        Button start = new Button("Включить");
        Button stop = new Button("Выключить");
        start.getStyleClass().add("device-start");
        stop.getStyleClass().add("device-stop");
        start.setOnAction(event -> startAction.run());
        stop.setOnAction(event -> stopAction.run());
        HBox controls = new HBox(8, start, stop);
        controls.setAlignment(Pos.CENTER);
        return controls;
    }

    private VBox card(String title, String subtitle, javafx.scene.Node picture, Label text, Slider slider, HBox deviceControls) {
        Label heading = new Label(title); heading.getStyleClass().add("card-title"); Label description = new Label(subtitle); description.getStyleClass().add("card-subtitle");
        VBox card = new VBox(10, heading, description, picture, text, deviceControls); if (slider != null) { Label settings = new Label("Период запуска"); settings.getStyleClass().add("settings"); card.getChildren().addAll(settings, slider); }
        card.setPrefWidth(290); card.setMinHeight(365); card.setPadding(new Insets(18)); card.setAlignment(Pos.TOP_CENTER); card.getStyleClass().add("card"); return card;
    }
    private void updateStatus() { statusLabel.setText(timeServer.isActive() ? "● Сервер активен" : "● Сервер остановлен"); statusLabel.getStyleClass().removeAll("active", "inactive"); statusLabel.getStyleClass().add(timeServer.isActive() ? "active" : "inactive"); }
    public static void main(String[] args) { launch(); }
}
