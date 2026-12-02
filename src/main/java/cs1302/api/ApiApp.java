package cs1302.api;

import cs1302.api.animechan.AnimeChanApi;
import cs1302.api.animechan.AnimeChanResponse;
import cs1302.api.kitsu.KitsuApi;
import cs1302.api.kitsu.KitsuResponse;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * An application for searching anime information and displaying anime quotes.
 */
public class ApiApp extends Application {

    Stage stage;
    Scene scene;
    VBox root;

    TextField searchField;
    Button searchButton;

    ImageView posterView;
    Label titleLabel;
    Label ratingLabel;
    Label episodesLabel;
    TextArea synopsisArea;

    Label quoteLabel;
    Label characterLabel;
    Button quoteButton;

    TextField guessField;
    Button guessButton;
    Label feedbackLabel;
    Label scoreLabel;

    String currentCharacter;
    int correctGuesses;
    int totalGuesses;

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

        Label appTitle = new Label("Anime Explorer");
        HBox searchBox = createSearchBox();
        setupAnimeInformation();

        Label quoteTitle = new Label("Random Anime Quote");
        setupQuoteInformation();

        root.setPadding(new Insets(15));
        root.getChildren().addAll(
            appTitle,
            searchBox,
            posterView,
            titleLabel,
            ratingLabel,
            episodesLabel,
            synopsisArea,
            quoteTitle,
            quoteLabel,
            characterLabel,
            guessField,
            guessButton,
            feedbackLabel,
            scoreLabel,
            quoteButton
        );

        scene = new Scene(root, 640, 700);

        stage.setTitle("Anime Explorer");
        stage.setScene(scene);
        stage.setOnCloseRequest(event -> Platform.exit());
        stage.show();
    } // start

    /**
     * Creates the anime search controls.
     *
     * @return the search controls
     */
    private HBox createSearchBox() {
        searchField = new TextField();
        searchField.setPromptText("Enter an anime title");

        searchButton = new Button("Search");
        searchButton.setOnAction(event -> searchAnime());

        HBox searchBox = new HBox(10);
        searchBox.getChildren().addAll(searchField, searchButton);

        return searchBox;
    } // createSearchBox

    /**
     * Sets up the controls used to display anime information.
     */
    private void setupAnimeInformation() {
        posterView = new ImageView();
        posterView.setFitWidth(200);
        posterView.setFitHeight(280);
        posterView.setPreserveRatio(true);

        titleLabel = new Label("Anime Title");
        ratingLabel = new Label("Rating: --");
        episodesLabel = new Label("Episodes: --");

        synopsisArea = new TextArea();
        synopsisArea.setPromptText("Anime synopsis will appear here.");
        synopsisArea.setWrapText(true);
        synopsisArea.setEditable(false);
        synopsisArea.setPrefRowCount(6);
    } // setupAnimeInformation

    /**
     * Sets up the controls used for the quote guessing game.
     */
    private void setupQuoteInformation() {
        quoteLabel = new Label("Click New Quote to start the game.");
        quoteLabel.setWrapText(true);

        characterLabel = new Label("Anime: --");

        guessField = new TextField();
        guessField.setPromptText("Enter the character's name");

        guessButton = new Button("Guess");
        guessButton.setOnAction(event -> checkGuess());
        guessButton.setDisable(true);

        feedbackLabel = new Label();

        scoreLabel = new Label("Score: 0 / 0");

        quoteButton = new Button("New Quote");
        quoteButton.setOnAction(event -> getRandomQuote());
    } // setupQuoteInformation

    /**
     * Searches for an anime using the Kitsu API.
     */
    private void searchAnime() {
        String animeName = searchField.getText().trim();

        if (animeName.isEmpty()) {
            titleLabel.setText("Please enter an anime title.");
            return;
        }

        searchButton.setDisable(true);
        titleLabel.setText("Searching...");

        Thread searchThread = new Thread(() -> {
            try {
                KitsuResponse response = KitsuApi.search(animeName);

                Platform.runLater(() -> {
                    updateAnimeInformation(response);
                    searchButton.setDisable(false);
                });
            } catch (Exception e) {
                Platform.runLater(() -> {
                    titleLabel.setText("Unable to retrieve anime.");
                    searchButton.setDisable(false);
                });
                e.printStackTrace();
            }
        });

        searchThread.setDaemon(true);
        searchThread.start();
    } // searchAnime

    /**
     * Gets a random anime quote using the AnimeChan API.
     */
    private void getRandomQuote() {
        quoteButton.setDisable(true);
        quoteLabel.setText("Loading quote...");

        Thread quoteThread = new Thread(() -> {
            try {
                AnimeChanResponse response = AnimeChanApi.getRandomQuote();

                Platform.runLater(() -> {
                    updateQuoteInformation(response);
                    quoteButton.setDisable(false);
                });
            } catch (Exception e) {
                Platform.runLater(() -> {
                    quoteLabel.setText("Unable to retrieve quote.");
                    quoteButton.setDisable(false);
                });
                e.printStackTrace();
            }
        });

        quoteThread.setDaemon(true);
        quoteThread.start();
    } // getRandomQuote

    /**
     * Updates the interface with a new quote.
     *
     * @param response the response returned by AnimeChan
     */
    private void updateQuoteInformation(AnimeChanResponse response) {
        quoteLabel.setText("\"" + response.data.content + "\"");

        characterLabel.setText(
            "Anime: " + response.data.anime.name
        );

        currentCharacter = response.data.character.name;

        guessField.clear();
        feedbackLabel.setText("");
        guessButton.setDisable(false);
    } // updateQuoteInformation

    /**
     * Checks the player's character guess.
     */
    private void checkGuess() {
        String guess = guessField.getText().trim();

        if (guess.isEmpty()) {
            feedbackLabel.setText("Enter a character name first.");
            return;
        }

        totalGuesses++;

        if (guess.equalsIgnoreCase(currentCharacter)) {
            correctGuesses++;
            feedbackLabel.setText("Correct! " + currentCharacter);
            guessButton.setDisable(true);
        } else {
            feedbackLabel.setText("Not quite. Try again!");
        }

        scoreLabel.setText(
            "Score: " + correctGuesses + " / " + totalGuesses
        );
    } // checkGuess

    /**
     * Updates the interface with anime search results.
     *
     * @param response the response returned by Kitsu
     */
    private void updateAnimeInformation(KitsuResponse response) {
        if (response.data.length == 0) {
            titleLabel.setText("No anime found.");
            return;
        }

        titleLabel.setText(response.data[0].attributes.canonicalTitle);

        ratingLabel.setText(
            "Rating: " + response.data[0].attributes.averageRating
        );

        episodesLabel.setText(
            "Episodes: " + response.data[0].attributes.episodeCount
        );

        synopsisArea.setText(response.data[0].attributes.synopsis);

        String posterUrl = response.data[0].attributes.posterImage.medium;
        posterView.setImage(new Image(posterUrl));
    } // updateAnimeInformation

} // ApiApp
