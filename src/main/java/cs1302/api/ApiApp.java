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

import cs1302.api.animechan.AnimeChanApi;
import cs1302.api.animechan.AnimeChanResponse;
import java.io.IOException;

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

        System.out.println("BEFORE ANIMECHAN");

        try {
            AnimeChanResponse response = AnimeChanApi.getRandomQuote();

            System.out.println("AFTER ANIMECHAN");
            System.out.println("Anime: " + response.data.anime.name);
            System.out.println("Character: " + response.data.character.name);
            System.out.println("Quote: " + response.data.content);
        } catch (IOException | InterruptedException e) {
            System.err.println("Error accessing AnimeChan API.");
            e.printStackTrace();
        }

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
