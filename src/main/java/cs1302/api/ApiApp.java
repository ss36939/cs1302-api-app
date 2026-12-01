package cs1302.api;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// These are my API related Imports


/**
 * An application that retrieves anime information and quotes
 * using multiple web APIs.
 */
public class ApiApp extends Application {

    Stage stage;
    Scene scene;
    VBox root;

    /**
     * Constructs an {@code ApiApp} object.
     */
    public ApiApp() {
        root = new VBox(10);
    } // ApiApp

    /** {@inheritDoc} */
    @Override
    public void start(Stage stage) {

        this.stage = stage;

        Label title = new Label("Anime Search");

        TextField searchField = new TextField();
        searchField.setPromptText("Enter an anime title");

        Button searchButton = new Button("Search");

        Label resultLabel = new Label("Search results will appear here.");

        root.getChildren().addAll(
            title,
            searchField,
            searchButton,
            resultLabel
        );

        scene = new Scene(root, 640, 480);

        stage.setTitle("Anime Search");
        stage.setScene(scene);
        stage.setOnCloseRequest(event -> Platform.exit());
        stage.show();

    } // start

} // ApiApp
