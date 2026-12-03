import javafx.application.Application;
import javafx.scene.media.*;
import javafx.stage.Stage;
import java.io.File;

public class Program7 extends Application {
    public void start(Stage s) {
        Media m = new Media(new File("audio.mp3").toURI().toString());
        MediaPlayer p = new MediaPlayer(m);
        System.out.println("Media Loaded Successfully");
        s.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
