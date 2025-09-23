package br.edu.fatecpg.tecprog2.MinhaApi.service;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe);

}
