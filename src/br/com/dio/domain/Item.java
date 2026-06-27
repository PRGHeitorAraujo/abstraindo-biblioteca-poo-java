package br.com.dio.domain;

import java.util.Objects;

public abstract class Item {

    protected static final double PONTUACAO_PADRAO = 10d;

    private String titulo;
    private String descricao;
    private boolean disponivel = true;

    public abstract double calcularPontuacao();

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return Objects.equals(titulo, item.titulo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo);
    }

    @Override
    public String toString() {
        return "Item{titulo='" + titulo + "', disponivel=" + disponivel + "}";
    }
}
