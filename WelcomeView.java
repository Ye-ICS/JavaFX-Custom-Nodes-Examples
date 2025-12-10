import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * Custom node for a welcome view.
 */
class WelcomeView extends VBox{
    WelcomeView() {
        setPrefSize(300, 200);
        setAlignment(Pos.CENTER);

        Label label = new Label("Welcome. Press button to start.");
        Button startBtn = new Button("Start");

        startBtn.setOnAction(event -> openMainView());

        getChildren().addAll(label, startBtn);
    }

    /**
     * Switch to MainView.
     */
    void openMainView() {
        Scene currentScene = getScene();    // Get the scene this node is currently in.
        MainView newRoot = new MainView();  // Create a MainView node.
        currentScene.setRoot(newRoot);
        currentScene.getWindow().sizeToScene(); // Optionally, resize window to fit new root node.
    }
}
