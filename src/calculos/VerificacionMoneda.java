package calculos;

import com.google.gson.Gson;
import modelos.Monedas;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class VerificacionMoneda {

    public Monedas buscarMoneda(String monedaOrigen, String monedaDestino) {
        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/45e116971c9764c7d87714d3/pair/"+monedaOrigen+"/"+monedaDestino);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(direccion).build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(),Monedas.class);

        }catch (Exception e){
            throw new RuntimeException("La moneda no existe");
        }

    }
}
