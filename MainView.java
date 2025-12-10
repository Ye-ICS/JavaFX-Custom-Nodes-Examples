import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;

/**
 * Custom node containing main view of the app.
 * Based on BorderPane, with different components in separate regions.
 */
class MainView extends BorderPane {
    ToolBar bottomView;

    MainView() {
        setStyle("-fx-border-color: blue; -fx-padding: 10;");

        CentreView centreView = new CentreView();
        bottomView = new ToolBar();
        SidePanel sideView = new SidePanel(0, 100); // Pass slider range values to SidePanel constructor.

        setOnKeyReleased(keyEvent -> onKeyReleased(keyEvent));

        setCenter(centreView);
        setBottom(bottomView);
        setRight(sideView);
    }

    /**
     * Handles key release event.
     * @param keyEvent Key event produced by a key release.
     */
    void onKeyReleased(KeyEvent keyEvent) {
        String key = keyEvent.getCode().toString();
        if (key.equalsIgnoreCase("r")) {    // Reset counter in bottomView.
            System.out.println("Resetting toolbar counter.");
            bottomView.counter = 0;         // Accessing counter variable inside bottomView directly.
            bottomView.messageBox.setText("Count: 0");
        }
    }
}
