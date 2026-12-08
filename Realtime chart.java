import javafx.animation.KeyFrame;
import javafx.animation.Animation;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.util.Random;

public class RealTimeChartApp extends Application {

    private static final int MAX_POINTS = 20;

    /** Simulated sensor; throws when the failure checkbox is ticked. */
    interface DataSource {
        double[] next() throws Exception;
    }

    private final Random rnd = new Random();

    private final CheckBox failBox =
            new CheckBox("Simulate data-source failure");

    private final DataSource source = () -> {
        if (failBox.isSelected())
            throw new Exception("Sensor unavailable");

        double t = 20 + rnd.nextDouble() * 10;
        double h = 40 + rnd.nextDouble() * 30;

        return new double[]{t, h};
    };

    private final XYChart.Series<Number, Number> temp = new XYChart.Series<>();
    private final XYChart.Series<Number, Number> hum = new XYChart.Series<>();

    private final NumberAxis xAxis = new NumberAxis(1, MAX_POINTS, 1);

    private final Label status = new Label("Stopped");
    private final Label error = new Label("");

    private Timeline timeline;
    private int tick = 0;

    @Override
    public void start(Stage stage) {

        xAxis.setLabel("Time (s)");
        xAxis.setAutoRanging(false);

        NumberAxis yAxis = new NumberAxis(0, 100, 10);
        yAxis.setLabel("Value");

        LineChart<Number, Number> chart = new LineChart<>(xAxis, yAxis);

        chart.setTitle("Real-Time Data");
        chart.setAnimated(false);
        chart.setCreateSymbols(false);

        temp.setName("Temperature");
        hum.setName("Humidity");

        chart.getData().add(temp);
        chart.getData().add(hum);

        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> onTick())
        );

        timeline.setCycleCount(Animation.INDEFINITE);

        Button start = new Button("Start");
        Button pause = new Button("Pause");
        Button stop = new Button("Stop");

        start.setOnAction(e -> startPlot());
        pause.setOnAction(e -> pausePlot());
        stop.setOnAction(e -> stopPlot());

        error.setStyle("-fx-text-fill: red;");

        HBox controls = new HBox(10, start, pause, stop, failBox);
        controls.setAlignment(Pos.CENTER);

        VBox root = new VBox(10, chart, controls, status, error);
        root.setPadding(new Insets(12));
        root.setAlignment(Pos.CENTER);

        stage.setTitle("Real-Time Data Visualization");
        stage.setScene(new Scene(root, 700, 500));
        stage.show();
    }

    private void startPlot() {

        error.setText("");

        Animation.Status s = timeline.getStatus();

        if (s == Animation.Status.RUNNING)
            return;

        if (s == Animation.Status.PAUSED)
            timeline.play();
        else
            timeline.playFromStart();

        status.setText("Running");
    }

    private void pausePlot() {

        if (timeline.getStatus() == Animation.Status.RUNNING) {

            timeline.pause();

            status.setText("Paused (" + temp.getData().size() + " points)");
        }
    }

    private void stopPlot() {

        timeline.stop();

        temp.getData().clear();
        hum.getData().clear();

        tick = 0;

        updateAxis();

        error.setText("");
        status.setText("Stopped");
    }

    private void onTick() {

        try {

            double[] d = source.next();

            tick++;

            temp.getData().add(new XYChart.Data<>(tick, d[0]));
            hum.getData().add(new XYChart.Data<>(tick, d[1]));

            if (temp.getData().size() > MAX_POINTS) {

                temp.getData().remove(0);
                hum.getData().remove(0);
            }

            updateAxis();

            status.setText(String.format(
                    "Running | Temp: %.1f Humidity: %.1f", d[0], d[1]
            ));

        } catch (Exception ex) {

            timeline.stop();

            error.setText("Error: Unable to retrieve data.");
            status.setText("Stopped (data error)");
        }
    }

    private void updateAxis() {

        double lower = Math.max(1, tick - MAX_POINTS + 1);
        double upper = Math.max(MAX_POINTS, tick);

        xAxis.setLowerBound(lower);
        xAxis.setUpperBound(upper);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
