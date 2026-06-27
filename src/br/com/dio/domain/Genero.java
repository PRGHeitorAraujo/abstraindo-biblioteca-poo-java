package br.com.dio.domain;

public enum Genero {
    FICCAO("Ficção Científica"),
    ROMANCE("Romance"),
    TECNOLOGIA("Tecnologia"),
    BIOGRAFIA("Biografia"),
    CIENCIAS("Ciências");

    private final String descricao;

    Genero(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
