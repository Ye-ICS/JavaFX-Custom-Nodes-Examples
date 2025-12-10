import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;

/**
 * Custom toolbar node.
 * Based on HBox.
 */
class ToolBar extends HBox {
    int counter = 0;
    Text messageBox;

    ToolBar() {
        setStyle("-fx-border-color: orange;");

        Label label = new Label("Toolbar");
        Button incBtn = new Button("Add 1");
        Button anotherButton = new Button("Another button");
        messageBox = new Text("Count: 0");

        incBtn.setOnAction(event -> incrementCounter());

        getChildren().addAll(label, incBtn, anotherButton, messageBox);
    }

    void incrementCounter() {
        counter++;
        messageBox.setText("Count: " +counter);
    }
}