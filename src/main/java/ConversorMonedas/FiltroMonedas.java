package ConversorMonedas;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import java.util.Set;
import com.google.gson.Gson;

public class FiltroMonedas {

    public static void mostrarMonedasFiltradas() throws IOException, InterruptedException {
        String url = "https://api.frankfurter.app/latest?from=USD";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        Gson gson = new Gson();
        RespuestaCambio respuesta = gson.fromJson(response.body(), RespuestaCambio.class);

        Set<String> monedasFiltradas = Set.of("ARS", "BOB", "BRL", "CLP", "COP", "USD");

        System.out.println("📊 Tasas filtradas desde USD:");
        for (String codigo : monedasFiltradas) {
            if (respuesta.getRates().containsKey(codigo)) {
                System.out.println(codigo + ": " + respuesta.getRates().get(codigo));
            } else if (codigo.equals("USD")) {
                System.out.println("USD: 1.0 (moneda base)");
            } else {
                System.out.println(codigo + ": No disponible en esta API.");
            }
        }
    }
}