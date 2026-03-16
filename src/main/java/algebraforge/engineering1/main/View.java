package algebraforge.engineering1.main;

import algebraforge.engineering1.components.InputProcessor;
import algebraforge.engineering1.components.NormalText;
import algebraforge.engineering1.components.SecondaryButton;
import algebraforge.engineering1.util.ProcessorData;
import algebraforge.engineering1.util.Style;
import javafx.application.Platform;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.ScatterChart;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

import java.util.ArrayList;
import java.util.List;

class View extends HBox {
    private final NumberAxis xAxis = new NumberAxis();

    {
        xAxis.setLabel("X, м");
        xAxis.setAutoRanging(false);
        xAxis.setLowerBound(-10);
        xAxis.setUpperBound(10);
        xAxis.setTickUnit(1);
        xAxis.setForceZeroInRange(false);
    }


    private final NumberAxis yAxis = new NumberAxis();

    {
        yAxis.setLabel("Y, м");
        yAxis.setAutoRanging(false);
        yAxis.setLowerBound(-10);
        yAxis.setUpperBound(10);
        yAxis.setTickUnit(1);
        yAxis.setForceZeroInRange(false);
    }


    private final ScatterChart<Number, Number> scatterChart = new ScatterChart<>(xAxis, yAxis);

    {
        scatterChart.setTitle("Графік руху");
        scatterChart.setLegendVisible(false);

        Platform.runLater(() -> {
            scatterChart.setMaxWidth(scatterChart.getHeight());
            scatterChart.setMinWidth(scatterChart.getHeight());
        });
    }


    public Button getCreateButton() {
        return createButton;
    }

    private final SecondaryButton createButton = new SecondaryButton("Створити");


    public Button getClearButton() {
        return clearButton;
    }

    private final SecondaryButton clearButton = new SecondaryButton("Очистити");

    {
        GridPane.setHalignment(clearButton, HPos.RIGHT);
    }


    public ScatterChart<Number, Number> getScatterChart() {
        return scatterChart;
    }

    public boolean isInputOk() {
        return xInput.isOk() && yInput.isOk() && velocityInput.isOk() && accelerationInput.isOk() && angleInput.isOk() &&
                RInput.isOk() && GInput.isOk() && BInput.isOk();
    }

    ProcessorData positionProcessor = new ProcessorData("має бути цілим числом") {
        @Override
        public int process(String input) {
            return Integer.parseInt(input);
        }
    };

    ProcessorData colorProcessor = new ProcessorData("має бути цілим числом у діапазоні [0, 255]") {
        @Override
        public int process(String input) {
            int value = Integer.parseInt(input);

            if (value < 0 || value > 255)
                throw new RuntimeException();

            return value;
        }
    };

    public int getX() {
        return xInput.getValue();
    }

    public int getY() {
        return yInput.getValue();
    }

    private final InputProcessor xInput = new InputProcessor(positionProcessor);
    private final InputProcessor yInput = new InputProcessor(positionProcessor);

    public int getVelocity() {
        return velocityInput.getValue();
    }

    public int getAcceleration() {
        return accelerationInput.getValue();
    }

    public int getAngle() {
        return angleInput.getValue();
    }

    private final InputProcessor velocityInput = new InputProcessor(positionProcessor);
    private final InputProcessor accelerationInput = new InputProcessor(positionProcessor);
    private final InputProcessor angleInput = new InputProcessor(positionProcessor);


    public int getR() {
        return RInput.getValue();
    }

    public int getG() {
        return GInput.getValue();
    }

    public int getB() {
        return BInput.getValue();
    }

    private final InputProcessor RInput = new InputProcessor(colorProcessor);
    private final InputProcessor GInput = new InputProcessor(colorProcessor);
    private final InputProcessor BInput = new InputProcessor(colorProcessor);

    private final Region filler = new Region();

    {
        GridPane.setVgrow(filler, Priority.ALWAYS);
    }


    private final List<List<Node>> gridElements = new ArrayList<>(List.of(
            List.of(new NormalText("X:"), xInput),
            List.of(new NormalText("Y:"), yInput),
            List.of(new NormalText("Початкова швидкість:"), velocityInput),
            List.of(new NormalText("Початкове прискорення:"), accelerationInput),
            List.of(new NormalText("Кут:"), angleInput),
            List.of(new NormalText("Колір траєкторії:")),
            List.of(new NormalText("R:"), RInput),
            List.of(new NormalText("G:"), GInput),
            List.of(new NormalText("B:"), BInput),
            List.of(filler),
            List.of(createButton, clearButton)
    ));


    private final GridPane controlPanel = new GridPane();

    {
        for (int i = 0; i < gridElements.size(); i++) {
            controlPanel.addRow(i, gridElements.get(i).toArray(new Node[0]));

            for (var element : gridElements.get(i)) {
                GridPane.setValignment(element, VPos.TOP);
            }
        }

        controlPanel.setPadding(new Insets(32));
        controlPanel.setVgap(16);
        controlPanel.setHgap(16);
    }

    public View() {
        setBackground(Style.pageBackground);

        HBox.setHgrow(scatterChart, Priority.ALWAYS);
        HBox.setHgrow(controlPanel, Priority.ALWAYS);

        getChildren().addAll(scatterChart, controlPanel);
    }
}
