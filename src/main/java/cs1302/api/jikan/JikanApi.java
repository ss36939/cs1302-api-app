package cs1302.api.jikan;

import com.google.gson.Gson;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

/**
 * Provides methods for interacting with the Jikan API.
 */
public class JikanApi {

    private static final String BASE_URL =
        "https://api.jikan.moe/v4/anime?q=";

    private static final HttpClient CLIENT =
        HttpClient.newHttpClient();

    private static final Gson GSON =
        new Gson();

    /**
     * Searches Jikan for the given anime.
     *
     * @param animeName anime title to search for
     * @return the Jikan response
     * @throws IOException if an I/O error occurs
     * @throws InterruptedException if the request is interrupted
     */
    public static JikanResponse search(String animeName)
        throws IOException, InterruptedException {

        String encodedName =
            URLEncoder.encode(animeName, StandardCharsets.UTF_8);

        String url = BASE_URL + encodedName;

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .GET()
            .build();

        HttpResponse<String> response = CLIENT.send(
            request,
            HttpResponse.BodyHandlers.ofString()
        );

        return GSON.fromJson(response.body(), JikanResponse.class);

    } // search

} // JikanApi
