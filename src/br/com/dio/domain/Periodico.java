package br.com.dio.domain;

import java.time.LocalDate;

public class Periodico extends Item {

    private LocalDate dataPublicacao;
    private int edicao;

    // Polimorfismo: periodicos dao pontuacao fixa com bonus por ser material atualizado
    @Override
    public double calcularPontuacao() {
        return PONTUACAO_PADRAO + 15d;
    }

    public LocalDate getDataPublicacao() {
        return dataPublicacao;
    }

    public void setDataPublicacao(LocalDate dataPublicacao) {
        this.dataPublicacao = dataPublicacao;
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }

    @Override
    public String toString() {
        return "Periodico{titulo='" + getTitulo() + "', edicao=" + edicao +
               ", publicado=" + dataPublicacao + ", pontuacao=" + calcularPontuacao() +
               ", disponivel=" + isDisponivel() + "}";
    }
}
