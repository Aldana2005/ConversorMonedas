package ConversorMonedas;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.Gson;

public class Conversor {

    public static void convertirMoneda(String monedaBase, String monedaDestino, double monto) {
        try {
            double tasa = obtenerTasa(monedaBase, monedaDestino);
            double resultado = monto * tasa;

            System.out.println("💱 Conversión:");
            System.out.println(monto + " " + monedaBase + " equivale a " + resultado + " " + monedaDestino);
        } catch (Exception e) {
            System.out.println("⚠️ Error al realizar la conversión: " + e.getMessage());
        }
    }

    public static double obtenerTasa(String monedaBase, String monedaDestino) throws IOException, InterruptedException {
        if (monedaBase.equals(monedaDestino)) {
            System.out.println("La moneda base y destino no pueden ser iguales.");
            return 1.0;
        }

        String url = "https://api.frankfurter.app/latest?from=" + monedaBase + "&to=" + monedaDestino;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        Gson gson = new Gson();
        RespuestaCambio respuesta = gson.fromJson(response.body(), RespuestaCambio.class);
        System.out.println("📅 Fecha de la tasa: " + respuesta.getDate());
        System.out.println("💱 Moneda base: " + respuesta.getBase());

        if (respuesta.getRates() == null || !respuesta.getRates().containsKey(monedaDestino)) {
            throw new IOException("La moneda destino no está disponible en la respuesta.");
        }

        return respuesta.getRates().get(monedaDestino);
    }
}