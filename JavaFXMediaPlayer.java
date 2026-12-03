import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.media.*;
import javafx.stage.Stage;
import java.io.File;

public class Program10 extends Application {
    public void start(Stage s) {
        Label title = new Label("Basic Media Player");
        Label status = new Label("Stopped");
        MediaPlayer p = new MediaPlayer(new Media(
            new File("audio.mp3").toURI().toString()));
        Button play = new Button("Play");
        Button pause = new Button("Pause");
        Button stop = new Button("Stop");
        play.setOnAction(e -> { p.play(); status.setText("Playing"); });
        pause.setOnAction(e -> { p.pause(); status.setText("Paused"); });
        stop.setOnAction(e -> { p.stop(); status.setText("Stopped"); });
        VBox v = new VBox(10, title, play, pause, stop, status);
        s.setScene(new Scene(v, 350, 250));
        s.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
