import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.Spinner;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.VBox;

/**
 * Custom side panel node.
 * Contains some controls.
 */
class SidePanel extends VBox {
    Slider slider;

    /**
     * Constructs a SidePanel layout with a slider, a toggle button, and a spinner.
     * @param sliderMin minimum value for the slider
     * @param sliderMax maximum value for the slider
     */
    SidePanel(int sliderMin, int sliderMax) {   // Can have parameters to customize the SidePanel that gets constructed.
        setStyle("-fx-border-color: green;");

        Label label = new Label("Side Panel");
        Label sliderLabel = new Label("Adjust Value:");
        slider = new Slider(sliderMin, sliderMax, 75);
        slider.setShowTickLabels(true);
        Label toggleLabel = new Label("Toggle Option:");
        ToggleButton toggleButton = new ToggleButton("Toggle Me");
        Label spinnerLabel = new Label("Select Number:");
        Spinner<Integer> spinner = new Spinner<>(1, 10, 6);

        getChildren().addAll(label, sliderLabel, slider, toggleLabel, toggleButton, spinnerLabel, spinner);
    }
}
