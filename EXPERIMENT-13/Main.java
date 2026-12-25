import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.media.*;
import javafx.stage.*;
import javafx.util.Duration;

/**
 * Question 13: JavaFX Media Player
 * Loads and plays audio files with Play, Pause, Stop controls and a seekable progress slider.
 */
public class Main extends Application {
    MediaPlayer player;
    Slider slider = new Slider();
    Label status = new Label("Status: Stopped");
    Label currentTime = new Label("00:00");
    Label totalTime = new Label("-00:00");

    @Override
    public void start(Stage stage) {
        Label name = new Label("Name: VIVAKA ROSHINI P");
        Label reg = new Label("Register No: 2117250020520");
        Label file = new Label("No media loaded");

        Button load = new Button("Load Media");
        Button play = new Button("Play");
        Button pause = new Button("Pause");
        Button stop = new Button("Stop");

        load.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            java.io.File f = fc.showOpenDialog(stage);

            if (f != null) {
                try {
                    if (player != null) {
                        player.dispose();
                    }
                    Media media = new Media(f.toURI().toString());
                    player = new MediaPlayer(media);
                    file.setText(f.getName());

                    player.setOnReady(() -> {
                        Duration total = player.getTotalDuration();
                        slider.setMax(total.toSeconds());
                        totalTime.setText("-" + format(total));
                        currentTime.setText("00:00");
                        status.setText("Status: Stopped");
                    });

                    player.currentTimeProperty().addListener((o, old, now) -> {
                        if (!slider.isValueChanging()) {
                            slider.setValue(now.toSeconds());
                        }
                        currentTime.setText(format(now));
                        Duration remaining = player.getTotalDuration().subtract(now);
                        totalTime.setText("-" + format(remaining));
                    });

                    player.setOnError(() -> status.setText("Error: Invalid media file"));
                    player.setOnEndOfMedia(() -> {
                        status.setText("Status: Finished");
                        totalTime.setText("-00:00");
                    });
                } catch (Exception ex) {
                    status.setText("Error loading media");
                }
            }
        });

        play.setOnAction(e -> {
            if (player != null) {
                player.play();
                status.setText("Status: Playing");
            }
        });

        pause.setOnAction(e -> {
            if (player != null) {
                player.pause();
                status.setText("Status: Paused");
            }
        });

        stop.setOnAction(e -> {
            if (player != null) {
                player.stop();
                status.setText("Status: Stopped");
                currentTime.setText("00:00");
                totalTime.setText("-" + format(player.getTotalDuration()));
                slider.setValue(0);
            }
        });

        slider.setOnMouseReleased(e -> {
            if (player != null) {
                player.seek(Duration.seconds(slider.getValue()));
            }
        });

        HBox timeBox = new HBox(10, currentTime, slider, totalTime);
        timeBox.setAlignment(javafx.geometry.Pos.CENTER);

        HBox buttons = new HBox(10, play, pause, stop);
        buttons.setAlignment(javafx.geometry.Pos.CENTER);

        VBox root = new VBox(15, name, reg, file, load, timeBox, buttons, status);
        root.setStyle("-fx-padding: 20;");

        stage.setTitle("JavaFX Media Player");
        stage.setScene(new Scene(root, 450, 300));
        stage.show();
    }

    String format(Duration d) {
        int sec = (int) d.toSeconds();
        return String.format("%02d:%02d", sec / 60, sec % 60);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
