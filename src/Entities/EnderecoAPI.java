package Entities;

import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class EnderecoAPI {

    public ConsultaAPI buscaEndereco (String cep) {

        String endereco = "https://viacep.com.br/ws/" + cep + "/json/";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endereco))
                .build();
        try {
            HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request,HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), ConsultaAPI.class);

        } catch (Exception e) {
            throw new RuntimeException("Não foi possível confirmar o CEP inserido.  Por favor, insira o seu CEP corretamente!");
        }
    }
}
