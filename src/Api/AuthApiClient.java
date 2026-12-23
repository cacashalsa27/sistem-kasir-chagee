package Api;

import com.google.gson.Gson;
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
            "http://localhost/sistemkasir-changee-tier-php/public/index.php?url=";
    private final HttpClient http = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public JsonObject login(String username, String password) throws Exception {
        String body = gson.toJson(Map.of("username", username, "password", password));
        return kirim(request("auth")
                .POST(HttpRequest.BodyPublishers.ofString(body))).getAsJsonObject("data");
    }

    public JsonObject dashboard() throws Exception {
        return kirim(request("dashboard").GET()).getAsJsonObject("data");
    }

    public void logout(String token) throws Exception {
        kirim(request("auth/0").setHeader("X-Token", token).DELETE());
    }

    private HttpRequest.Builder request(String path) {
        HttpRequest.Builder b = HttpRequest.newBuilder(URI.create(BASE + path))
                .header("Content-Type", "application/json");
        if (Session.aktif()) b.header("X-Token", Session.getToken());
        return b;
    }

    private JsonObject kirim(HttpRequest.Builder b) throws Exception {
        HttpResponse<String> res = http.send(b.build(), HttpResponse.BodyHandlers.ofString());
        JsonObject json = gson.fromJson(res.body(), JsonObject.class);
        if (res.statusCode() != 200) {
            throw new IOException(json.get("message").getAsString());
        }
        return json;
    }
}