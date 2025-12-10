import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

/**
 * Custom toolbar node.
 * Based on HBox.
 */
class ToolBar extends HBox {
    ToolBar() {
        setStyle("-fx-border-color: orange;");

        Label label = new Label("Toolbar");
        Button someButton = new Button("A button");
        Button anotherButton = new Button("Another button");

        getChildren().addAll(label, someButton, anotherButton);
    }
}