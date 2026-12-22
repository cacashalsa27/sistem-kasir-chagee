
package Api;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class KasirChangeeApiClient {

    private static final String BASE_URL =
            "http://localhost/sistemkasir-changee-tier-php/public";

    private String request(
            String endpoint,
            String method,
            JsonObject body
    ) throws IOException {

        URL url = new URL(BASE_URL + endpoint);

        HttpURLConnection connection =
                (HttpURLConnection) url.openConnection();

        connection.setRequestMethod(method);
        connection.setConnectTimeout(10000);
        connection.setReadTimeout(15000);
        connection.setRequestProperty(
                "Content-Type", "application/json; charset=UTF-8"
        );
        connection.setRequestProperty(
                "Accept", "application/json"
        );

        if (body != null) {
            connection.setDoOutput(true);

            try (OutputStream output = connection.getOutputStream()) {
                output.write(
                        body.toString().getBytes(StandardCharsets.UTF_8)
                );
            }
        }

        int status = connection.getResponseCode();

        InputStream stream = status >= 400
                ? connection.getErrorStream()
                : connection.getInputStream();

        StringBuilder response = new StringBuilder();

        if (stream != null) {
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            stream, StandardCharsets.UTF_8
                    ))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
            }
        }

        connection.disconnect();

        return response.toString();
    }

    public JsonObject get(String endpoint) throws IOException {
        return JsonParser.parseString(
                request(endpoint, "GET", null)
        ).getAsJsonObject();
    }

    public JsonObject post(
            String endpoint,
            JsonObject body
    ) throws IOException {

        return JsonParser.parseString(
                request(endpoint, "POST", body)
        ).getAsJsonObject();
    }

    public JsonObject put(
            String endpoint,
            JsonObject body
    ) throws IOException {

        return JsonParser.parseString(
                request(endpoint, "PUT", body)
        ).getAsJsonObject();
    }

    public JsonObject delete(String endpoint) throws IOException {
        return JsonParser.parseString(
                request(endpoint, "DELETE", null)
        ).getAsJsonObject();
    }
}
