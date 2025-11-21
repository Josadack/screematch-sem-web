package br.com.alura.screnmach.service;

public interface IConverteDados {
    <T> T obeterDados(String json, Class<T> classe);
}
