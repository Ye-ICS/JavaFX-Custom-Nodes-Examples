import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class App extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        FlowPane rootNode = new FlowPane();
        rootNode.setStyle("-fx-border-color: red; -fx-spacing: 10;");
        rootNode.setAlignment(Pos.CENTER);

        Label label = new Label("Welcome.");
        Button btn = new Button("Click Me");

        rootNode.getChildren().addAll(label, btn);
        
        Scene scene = new Scene(rootNode, 400, 300);
        stage.setScene(scene);
        stage.setTitle("Custom Nodes Example");
        stage.show();
    }
}