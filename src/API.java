
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class API {
    private final String url = "http://localhost:4567/api/";
    private HttpClient client = null;
    private Gson gson = new Gson();

    public API() {
        client = HttpClient.newHttpClient();
    }

    public String getHealth(){
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url+"health"))
                .header("Accept", "application/json")
                .GET()
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            Stato stato = gson.fromJson(response.body(), Stato.class);
            return stato.toString();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public String getArtisti() {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(java.net.URI.create(url + "artisti"))
                .header("Accept", "application/json")
                .GET()
                .build();
        try{
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            Artista[] artisti = gson.fromJson(response.body(), Artista[].class);
            StringBuilder builder = new StringBuilder();
            for (Artista artista : artisti) {
                builder.append(artista.toString());
            }
            return builder.toString();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public String getArtista(int id) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(java.net.URI.create(url + "artisti/" + id))
                .header("Accept", "application/json")
                .GET()
                .build();
        try{
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            Artista artista = gson.fromJson(response.body(), Artista.class);
            return artista.toString();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public String getCanzoniArtista(int id) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(java.net.URI.create(url + "artisti/" + id + "/canzoni"))
                .header("Accept", "application/json")
                .GET()
                .build();
        try{
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            Canzone[] canzoni = gson.fromJson(response.body(), Canzone[].class);
            StringBuilder builder = new StringBuilder();
            for (Canzone canzone : canzoni) {
                builder.append(canzone.toString());
            }
            return builder.toString();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean createArtista(String nome, String paese, String genere) {
        JsonObject json = new JsonObject();
        json.addProperty("nome", nome);
        json.addProperty("paese", paese);
        json.addProperty("genere", genere);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(java.net.URI.create(url + "artisti"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json.toString()))
                .build();
        try{
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if(response.statusCode() == 200 ||  response.statusCode() == 201)
                return true;
            else
                return false;
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


    public boolean updateArtista(Artista artista) {
        if(artista == null) return false;

        JsonObject json = new JsonObject();
        json.addProperty("id", artista.getId());
        json.addProperty("nome", artista.getNome());
        json.addProperty("paese", artista.getPaese());
        json.addProperty("genere", artista.getGenere());

        HttpRequest request = HttpRequest.newBuilder()
                .uri(java.net.URI.create(url + "artisti/" + artista.getId()))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json.toString()))
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if(response.statusCode() == 200 ||  response.statusCode() == 201)
                return true;
            else
                return false;
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean deleteArtista(int id) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(java.net.URI.create(url + "artisti/" + id))
                .DELETE()
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if(response.statusCode() == 200 ||  response.statusCode() == 204)
                return true;
            else
                return false;
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public String getCanzoni() {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(java.net.URI.create(url + "canzoni"))
                .header("Accept", "application/json")
                .GET()
                .build();
        try{
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            Canzone[] canzoni = gson.fromJson(response.body(), Canzone[].class);
            StringBuilder builder = new StringBuilder();
            for (Canzone canzone : canzoni) {
                builder.append(canzone.toString());
            }
            return builder.toString();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


    public String getCanzone(int id) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(java.net.URI.create(url + "canzoni/" + id))
                .header("Accept", "application/json")
                .GET()
                .build();
        try{
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            Canzone canzone = gson.fromJson(response.body(), Canzone.class);
            return canzone.toString();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}