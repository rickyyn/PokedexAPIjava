package br.edu.fatecpg.tecprog2.MinhaApi.service;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ConverteDados implements IConverteDados {
    private final ObjectMapper mapper = new ObjectMapper();
    @Override
    public <T> T obterDados(String json, Class<T> classe) {
        try{
            return mapper.readValue(json, classe);
        } catch (Exception e){
            throw new RuntimeException("Erro ao converter JSON: " + e.getMessage());
        }

    }

}
