import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.media.*;
import javafx.stage.Stage;
import java.io.File;

public class Program8 extends Application {
    public void start(Stage s) {
        MediaPlayer p = new MediaPlayer(new Media(
            new File("audio.mp3").toURI().toString()));
        Button b = new Button("Play");
        b.setOnAction(e -> {
            p.play();
            System.out.println("Audio Started");
        });
        s.setScene(new Scene(new VBox(b), 300, 200));
        s.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
