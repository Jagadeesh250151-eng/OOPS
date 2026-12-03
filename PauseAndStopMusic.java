import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.media.*;
import javafx.stage.Stage;
import java.io.File;

public class Program9 extends Application {
    public void start(Stage s) {
        MediaPlayer p = new MediaPlayer(new Media(
            new File("audio.mp3").toURI().toString()));
        Button play = new Button("Play");
        Button pause = new Button("Pause");
        Button stop = new Button("Stop");
        play.setOnAction(e -> p.play());
        pause.setOnAction(e -> p.pause());
        stop.setOnAction(e -> p.stop());
        s.setScene(new Scene(new HBox(10, play, pause, stop), 350, 200));
        s.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
