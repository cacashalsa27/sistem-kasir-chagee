
package Api;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import model.Session;

public class AuthApiClient {

    private static final String BASE =
            "http://localhost/sistem-kasir-chagee/public";

    private final HttpClient http = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public JsonObject login(String username, String password) throws Exception {
        String body = gson.toJson(
                Map.of("username", username, "password", password)
        );

        return kirim(
                request("/auth")
                        .POST(HttpRequest.BodyPublishers.ofString(body))
        ).getAsJsonObject("data");
    }

    public JsonObject dashboard() throws Exception {
        return kirim(
                request("/dashboard").GET()
        ).getAsJsonObject("data");
    }

    public void logout(String token) throws Exception {
        kirim(
                request("/auth/0")
                        .setHeader("X-Token", token)
                        .DELETE()
        );
    }

    private HttpRequest.Builder request(String path) {
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(BASE + path))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json");

        if (Session.aktif()) {
            builder.header("X-Token", Session.getToken());
        }

        return builder;
    }

    private JsonObject kirim(HttpRequest.Builder builder) throws Exception {

        HttpResponse<String> response = http.send(
                builder.build(),
                HttpResponse.BodyHandlers.ofString()
        );

        String responseBody = response.body();

        JsonElement element;

        try {
            element = gson.fromJson(responseBody, JsonElement.class);
        } catch (Exception e) {
            throw new IOException(
                    "Respons server bukan JSON: " + responseBody
            );
        }

        if (element == null || !element.isJsonObject()) {
            throw new IOException(
                    "Format respons server tidak sesuai: " + responseBody
            );
        }

        JsonObject json = element.getAsJsonObject();

        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            String message = json.has("message")
                    ? json.get("message").getAsString()
                    : responseBody;

            throw new IOException(message);
        }

        return json;
    }
}
