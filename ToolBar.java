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
        Button updateBtn = new Button("Update from panel");
        messageBox = new Text("Count: 0");

        incBtn.setOnAction(event -> incrementCounter());
        updateBtn.setOnAction(event -> updateCounterFromPanel());

        getChildren().addAll(label, incBtn, updateBtn, messageBox);
    }

    void incrementCounter() {
        counter++;
        messageBox.setText("Count: " +counter);
    }

    /**
     * Updates the counter based on slider from the side panel.
     */
    void updateCounterFromPanel() {
        MainView parent = (MainView) getParent();       // Get the parent node, which is a MainView.
        SidePanel sidePanel = (SidePanel) parent.getRight();    // Get the SidePanel from the parent.
        counter = (int) sidePanel.slider.getValue();          // Get the value inside sidePanel's slider.
        messageBox.setText("Count: " + counter);
    }
}