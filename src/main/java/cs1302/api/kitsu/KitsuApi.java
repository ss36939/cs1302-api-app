package cs1302.api.kitsu;

import com.google.gson.Gson;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

/**
 * Provides methods for interacting with the Kitsu API.
 */

public class KitsuApi {

    private static final String BASE_URL =
        "https://kitsu.io/api/edge/anime?filter%5Btext%5D=";

    private static final HttpClient CLIENT =
        HttpClient.newHttpClient();

    private static final Gson GSON =
        new Gson();

    /**
     * Searches Kitsu for an anime.
     *
     * @param animeName anime title to search for
     * @return the response from Kitsu
     * @throws IOException if an I/O error occurs
     * @throws InterruptedException if the request is interrupted
     */
    public static KitsuResponse search(String animeName)
        throws IOException, InterruptedException {

        String encodedName =
            URLEncoder.encode(animeName, StandardCharsets.UTF_8);

        String url = BASE_URL + encodedName;

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .timeout(Duration.ofSeconds(10))
            .header("Accept", "application/vnd.api+json")
            .GET()
            .build();

        HttpResponse<String> response = CLIENT.send(
            request,
            HttpResponse.BodyHandlers.ofString()
        );

        return GSON.fromJson(
            response.body(),
            KitsuResponse.class
        );

    } // search

} // KitsuApi
