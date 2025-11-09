package interfaces;
import com.google.gson.JsonObject;
import java.io.IOException;

public interface IAPI {
    // criando metodos para acessar a api e metodo de conversão de moedas
    JsonObject getExchangeRates (String baseCurrency) throws IOException, InterruptedException;
    double convert(String fromCurrency, String toCurrency, double amount) throws IOException, InterruptedException;
}
