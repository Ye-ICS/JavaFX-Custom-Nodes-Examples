import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;

/**
 * A custom view based on FlowPane containing the centre content of the app.
 * This class extends FlowPane (i.e. it is a subclass of FlowPane), and therefore
 * inherits all of its variables, functionalities, and methods.
 */
class CentreView extends FlowPane {
    /**
     * Constructor for a CentreView object. This is the code that runs when `new CentreView()` is called.
     * Initializes the CentreView object with variable initializations, layouts, callbacks, etc.
     */
    CentreView() {
        setStyle("-fx-border-color: red; -fx-spacing: 10;");
        setAlignment(Pos.CENTER);

        Label label = new Label("Welcome.");
        Button btn = new Button("Click Me");

        getChildren().addAll(label, btn);
    }
}
