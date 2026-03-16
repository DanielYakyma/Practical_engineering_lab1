package algebraforge.engineering1.main;

import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.chart.XYChart;
import javafx.scene.input.MouseEvent;

public class MainController {
    private final Model model;

    public Parent getView() {
        return view;
    }


    private final View view;

    public MainController() {
        model = new Model();
        view = new View();


        view.getCreateButton().setOnMouseClicked(this::createGraph);
        view.getClearButton().setOnMouseClicked(this::clearGraph);
    }

    private void createGraph(MouseEvent e) {
        if (!view.isInputOk())
            return;

        XYChart.Series<Number, Number> series = new XYChart.Series<>();

        double rad = Math.toRadians(view.getAngle());
        double cos = Math.cos(rad);
        double sin = Math.sin(rad);

        for (double deltaT = 0; deltaT < 10; deltaT += 0.1) {
            XYChart.Data<Number, Number> point = new XYChart.Data<>(
                    calculatePosition(view.getX(), view.getVelocity() * cos, view.getAcceleration() * cos, deltaT),
                    calculatePosition(view.getY(), view.getVelocity() * sin, view.getAcceleration() * sin, deltaT));

            Platform.runLater(() -> point.getNode().setStyle("-fx-background-color: rgb(" + view.getR() + "," + view.getG() + ", " + view.getB() + ");"));

            series.getData().add(point);
        }

        view.getScatterChart().getData().add(series);
    }

    private double calculatePosition(int position, double velocity, double acceleration, double time) {
        return acceleration * time * time / 2d + velocity * time + position;
    }

    private void clearGraph(MouseEvent e) {
        view.getScatterChart().getData().clear();
    }
}
