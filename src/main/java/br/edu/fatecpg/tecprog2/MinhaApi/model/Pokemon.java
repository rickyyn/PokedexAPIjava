package br.edu.fatecpg.tecprog2.MinhaApi.model;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Pokemon(
        @JsonAlias("Title") String titulo,
        @JsonAlias("totalSeasons") Integer totalTemps,
        @JsonAlias("imdbRating") String avalicao
) {}
