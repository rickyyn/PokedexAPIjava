package br.edu.fatecpg.tecprog2.MinhaApi;

import br.edu.fatecpg.tecprog2.MinhaApi.client.ConsomeApi;
import br.edu.fatecpg.tecprog2.MinhaApi.model.Pokemon;
import br.edu.fatecpg.tecprog2.MinhaApi.service.ConverteDados;

public class Main {
    public static void main(String[] args) {
        String apiKey = "30ba3703";
        String endereco = "https://www.omdbapi.com/?t=game+of+thrones&apikey=" + apiKey;
        ConsomeApi api = new ConsomeApi();
        String json = api.obterDados(endereco);
        ConverteDados converter = new ConverteDados();
        Pokemon serie = converter.obterDados(json, Pokemon.class);
        System.out.println("Titulo: " + serie.titulo());
        System.out.println("Total de temporadas: " + serie.totalTemps());
        System.out.println("Avalição IMDB: " + serie.avalicao());

    }
}
