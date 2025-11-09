package connection;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import interfaces.IAPI;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class exchangeRate implements IAPI {
    // Instanciando client HTTP
    private static final HttpClient client = HttpClient.newHttpClient();

    @Override
    public JsonObject getExchangeRates(String baseCurrency) throws IOException, InterruptedException {
        // url com apikey para conexão
        String url = "https://v6.exchangerate-api.com/v6/f1a8ce638439aedbac5c4a70/latest/";
        String base_url = url + baseCurrency;

        // criando request para recuperar os dados
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(base_url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return JsonParser.parseString(response.body()).getAsJsonObject();
    }

    @Override
    public double convert(String fromCurrency, String toCurrency, double amount) throws IOException, InterruptedException {
        // Usando JsonObject para recuperarmos um json da api
        JsonObject json = getExchangeRates(fromCurrency);

        // acessando campo de conversion_rates
        JsonObject rates = json.getAsJsonObject("conversion_rates");

        // se a moeda nao for encontrada com base na entrada do usuario retorna um erro
        if (!rates.has(toCurrency)) {
            throw new IllegalArgumentException("Moeda não encontrada, tente novamente!");
        }

        // acessando valor e transformando em double para retorno
        double rate = rates.get(toCurrency).getAsDouble();
        return amount * rate;
    }
}
