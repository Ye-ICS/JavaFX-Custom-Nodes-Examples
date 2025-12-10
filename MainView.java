import javafx.scene.layout.BorderPane;

/**
 * Custom node containing main view of the app.
 * Based on BorderPane, with different components in separate regions.
 */
class MainView extends BorderPane {
    MainView() {
        setStyle("-fx-border-color: blue; -fx-padding: 10;");

        CentreView centreView = new CentreView();
        ToolBar bottomView = new ToolBar();
        SidePanel sideView = new SidePanel(0, 100); // Pass slider range values to SidePanel constructor.

        setCenter(centreView);
        setBottom(bottomView);
        setRight(sideView);
    }
}
