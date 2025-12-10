import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.Spinner;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.VBox;

/**
 * Custom side panel node.
 * Contains some controls.
 */
class SidePanel extends VBox{
        SidePanel() {
        setStyle("-fx-border-color: green;");
        
        Label label = new Label("Side Panel");
        Label sliderLabel = new Label("Adjust Value:");
        Slider slider = new Slider(0, 100, 75);
        Label toggleLabel = new Label("Toggle Option:");
        ToggleButton toggleButton = new ToggleButton("Toggle Me");
        Label spinnerLabel = new Label("Select Number:");
        Spinner<Integer> spinner = new Spinner<>(1, 10, 6);
        
        getChildren().addAll(label, sliderLabel, slider, toggleLabel, toggleButton, spinnerLabel, spinner);
    }
}
