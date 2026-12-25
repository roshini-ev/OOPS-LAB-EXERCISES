import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.*;
import java.util.concurrent.CompletableFuture;

/**
 * Question 14: JavaFX Real-Time Weather Data Visualizer
 * Fetches live weather data for Chennai from Open-Meteo API and plots Temperature & Humidity over time.
 */
public class Main extends Application {
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    private LineChart<String, Number> chart;
    private XYChart.Series<String, Number> tempSeries = new XYChart.Series<>();
    private XYChart.Series<String, Number> humiditySeries = new XYChart.Series<>();

    private Label tempLabel = new Label("--");
    private Label humidityLabel = new Label("--");
    private Label windLabel = new Label("--");
    private Label status = new Label("Connecting...");

    private Button startButton;
    private Button pauseButton;
    private Button stopButton;

    private Timeline timeline;
    private Timeline refreshTimeline;

    private double temperature;
    private double humidity;
    private double wind;

    private int pointCount = 0;

    private boolean sourceReady = false;
    private boolean failNextTick = false;
    private boolean fetching = false;

    private String state = "STOPPED";

    @Override
    public void start(Stage stage) {
        Label title = new Label("Chennai Weather Monitor");
        title.setStyle("-fx-font-size: 25px; -fx-font-weight: bold;");

        HBox cards = new HBox(20,
                createCard("Temperature", tempLabel),
                createCard("Humidity", humidityLabel),
                createCard("Wind Speed", windLabel)
        );

        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();

        xAxis.setLabel("Time (seconds)");
        yAxis.setLabel("Weather value");

        chart = new LineChart<>(xAxis, yAxis);
        chart.setTitle("Real-Time Weather Visualization");
        chart.setAnimated(false);
        chart.setCreateSymbols(true);

        tempSeries.setName("Temperature (°C)");
        humiditySeries.setName("Humidity (%)");
        chart.getData().addAll(tempSeries, humiditySeries);

        startButton = new Button("Start");
        pauseButton = new Button("Pause");
        stopButton = new Button("Stop");

        Button failureButton = new Button("Test Data Failure");
        Button refreshButton = new Button("Refresh Weather");

        startButton.setOnAction(e -> startUpdates());
        pauseButton.setOnAction(e -> pauseUpdates());
        stopButton.setOnAction(e -> stopUpdates());

        failureButton.setOnAction(e -> {
            failNextTick = true;
            status.setText("Failure scheduled for next tick");
        });

        refreshButton.setOnAction(e -> fetchWeather());

        HBox controls = new HBox(12, startButton, pauseButton, stopButton, refreshButton, failureButton);
        status.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        VBox root = new VBox(20, title, new Label("Chennai, India"), cards, chart, controls, status);
        root.setStyle("-fx-padding: 25px; -fx-background-color: #f4f7fb;");

        Scene scene = new Scene(root, 1000, 700);
        stage.setTitle("Weather Data Visualizer");
        stage.setScene(scene);
        stage.show();

        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> addPoint()));
        timeline.setCycleCount(Animation.INDEFINITE);

        refreshTimeline = new Timeline(new KeyFrame(Duration.minutes(5), e -> fetchWeather()));
        refreshTimeline.setCycleCount(Animation.INDEFINITE);

        updateStatus();
        fetchWeather();
    }

    private VBox createCard(String name, Label value) {
        Label heading = new Label(name);
        value.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        VBox card = new VBox(10, heading, value);
        card.setStyle("-fx-background-color: white; -fx-padding: 20px; -fx-background-radius: 10px;");
        card.setPrefWidth(200);
        return card;
    }

    private void fetchWeather() {
        if (fetching) return;
        fetching = true;

        String url = "https://api.open-meteo.com/v1/forecast"
                + "?latitude=13.0827"
                + "&longitude=80.2707"
                + "&current=temperature_2m,relative_humidity_2m,wind_speed_10m"
                + "&timezone=Asia%2FKolkata";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        CompletableFuture.supplyAsync(() -> {
            try {
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                if (response.statusCode() != 200) {
                    throw new RuntimeException("API Error");
                }
                return mapper.readTree(response.body());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }).whenComplete((data, error) -> Platform.runLater(() -> {
            fetching = false;
            if (error != null) {
                handleFailure();
                return;
            }
            try {
                JsonNode current = data.path("current");
                temperature = current.path("temperature_2m").asDouble();
                humidity = current.path("relative_humidity_2m").asDouble();
                wind = current.path("wind_speed_10m").asDouble();

                tempLabel.setText(String.format("%.1f °C", temperature));
                humidityLabel.setText(String.format("%.0f %%", humidity));
                windLabel.setText(String.format("%.1f km/h", wind));

                sourceReady = true;
                if (refreshTimeline.getStatus() != Animation.Status.RUNNING) {
                    refreshTimeline.play();
                }
                if (state.equals("FAILED")) {
                    state = "STOPPED";
                }
                updateStatus();
            } catch (Exception ex) {
                handleFailure();
            }
        }));
    }

    private void startUpdates() {
        if (!sourceReady || state.equals("FAILED")) {
            status.setText("Cannot start. Refresh weather data first.");
            return;
        }
        if (state.equals("PAUSED")) {
            state = "RUNNING";
            timeline.play();
        } else if (state.equals("STOPPED")) {
            clearChart();
            state = "RUNNING";
            timeline.playFromStart();
        }
        updateStatus();
    }

    private void pauseUpdates() {
        if (state.equals("RUNNING")) {
            timeline.pause();
            state = "PAUSED";
            updateStatus();
        }
    }

    private void stopUpdates() {
        timeline.stop();
        clearChart();
        state = "STOPPED";
        updateStatus();
    }

    private void addPoint() {
        try {
            if (failNextTick) {
                failNextTick = false;
                throw new RuntimeException("Simulated data source failure");
            }
            pointCount++;
            String time = String.valueOf(pointCount);
            tempSeries.getData().add(new XYChart.Data<>(time, temperature));
            humiditySeries.getData().add(new XYChart.Data<>(time, humidity));

            if (tempSeries.getData().size() > 20) {
                tempSeries.getData().remove(0);
                humiditySeries.getData().remove(0);
            }

            chart.getXAxis().setAutoRanging(false);
            CategoryAxis axis = (CategoryAxis) chart.getXAxis();
            axis.setCategories(javafx.collections.FXCollections.observableArrayList(
                    tempSeries.getData().stream().map(d -> d.getXValue()).toList()
            ));
            updateStatus();
        } catch (Exception e) {
            handleFailure();
        }
    }

    private void handleFailure() {
        timeline.pause();
        state = "FAILED";
        sourceReady = false;
        status.setText("ERROR: Unable to retrieve data. Updates halted.");
    }

    private void clearChart() {
        tempSeries.getData().clear();
        humiditySeries.getData().clear();
        pointCount = 0;
    }

    private void updateStatus() {
        status.setText("Status: " + state
                + " | Points: " + tempSeries.getData().size()
                + " | Temperature: " + String.format("%.1f °C", temperature));
    }

    @Override
    public void stop() {
        if (timeline != null) {
            timeline.stop();
        }
        if (refreshTimeline != null) {
            refreshTimeline.stop();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
