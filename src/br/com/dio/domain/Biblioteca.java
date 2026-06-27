package br.com.dio.domain;

import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class Biblioteca {

    private String nome;
    private String endereco;
    private Set<Item> acervo = new LinkedHashSet<>();
    private Set<Leitor> leitoresInscritos = new LinkedHashSet<>();

    public Set<Item> filtrarPorGenero(Genero genero) {
        return acervo.stream()
                .filter(item -> item instanceof Livro && ((Livro) item).getGenero() == genero)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    public List<Leitor> getRanking() {
        return leitoresInscritos.stream()
                .sorted(Comparator.comparingDouble(Leitor::calcularTotalPontuacao).reversed())
                .collect(Collectors.toList());
    }

    public Set<Item> getItensDisponiveis() {
        return acervo.stream()
                .filter(Item::isDisponivel)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Set<Item> getAcervo() {
        return acervo;
    }

    public void setAcervo(Set<Item> acervo) {
        this.acervo = acervo;
    }

    public Set<Leitor> getLeitoresInscritos() {
        return leitoresInscritos;
    }

    public void setLeitoresInscritos(Set<Leitor> leitoresInscritos) {
        this.leitoresInscritos = leitoresInscritos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Biblioteca that = (Biblioteca) o;
        return Objects.equals(nome, that.nome) && Objects.equals(endereco, that.endereco);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, endereco);
    }

    @Override
    public String toString() {
        return "Biblioteca{nome='" + nome + "', acervo=" + acervo.size() + " itens}";
    }
}
