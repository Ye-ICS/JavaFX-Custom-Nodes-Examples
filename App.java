import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        CentreView rootNode = new CentreView(); // Creates a CentreView custom node.
        
        Scene scene = new Scene(rootNode, 400, 300);
        stage.setScene(scene);
        stage.setTitle("Custom Nodes Example");
        stage.show();
    }
}