package cs1302.api.animechan;

import com.google.gson.Gson;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * Provides methods for interacting with the AnimeChan API.
 */
public class AnimeChanApi {

    private static final String API_URL =
        "https://api.animechan.io/v1/quotes/random";

    private static final HttpClient CLIENT =
        HttpClient.newHttpClient();

    private static final Gson GSON =
        new Gson();

    /**
     * Gets a random anime quote.
     *
     * @return the response from AnimeChan
     * @throws IOException if an I/O error occurs
     * @throws InterruptedException if the request is interrupted
     */
    public static AnimeChanResponse getRandomQuote()
        throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(API_URL))
            .timeout(Duration.ofSeconds(10))
            .GET()
            .build();

        HttpResponse<String> response = CLIENT.send(
            request,
            HttpResponse.BodyHandlers.ofString()
        );

        return GSON.fromJson(
            response.body(),
            AnimeChanResponse.class
        );

    } // getRandomQuote

} // AnimeChanApi
