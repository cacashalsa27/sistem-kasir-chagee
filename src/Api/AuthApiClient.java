
package Api;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;
import model.Session;

public class AuthApiClient {

    private static final String BASE = "http://localhost:8080/api";

    private final HttpClient http = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    private final Gson gson = new Gson();

    public JsonObject login(String username, String password)
            throws Exception {

        String body = gson.toJson(
                Map.of("username", username, "password", password)
        );

        return kirim(
                request("/login")
                        .POST(HttpRequest.BodyPublishers.ofString(body))
        );
    }

    public JsonObject dashboard() throws Exception {
        return kirim(request("/dashboard").GET());
    }

    public void logout(String token) throws Exception {
        kirim(
                request("/logout")
                        .setHeader("X-Token", token)
                        .POST(HttpRequest.BodyPublishers.noBody())
        );
    }

    private HttpRequest.Builder request(String path) {

        HttpRequest.Builder b = HttpRequest.newBuilder()
                .uri(URI.create(BASE + path))
                .timeout(Duration.ofSeconds(20))
                .header("Content-Type", "application/json");

        if (Session.aktif()) {
            b.header("X-Token", Session.getToken());
        }

        return b;
    }

    private JsonObject kirim(HttpRequest.Builder b) throws Exception {

        HttpResponse<String> res = http.send(
                b.build(),
                HttpResponse.BodyHandlers.ofString()
        );

        if (res.statusCode() != 200) {
            throw new IOException(
                    "Permintaan gagal (kode " + res.statusCode() + ")"
            );
        }

        return gson.fromJson(res.body(), JsonObject.class);
    }
}
