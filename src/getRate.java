import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class getRate {

    static class ExchangeRateResponse {
        Map<String, Double> conversion_rates;
    }

    public double fetchRate(String cointCurrent, String cointConverted) {

        String URL = "https://v6.exchangerate-api.com/v6/8bb15ce9ecf86c32845f9465/latest/";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL + cointCurrent))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            String jsonBody = response.body();
            Gson gson = new Gson();

            ExchangeRateResponse rateResponse = gson.fromJson(jsonBody, ExchangeRateResponse.class);

            return rateResponse.conversion_rates.get(cointConverted);

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
