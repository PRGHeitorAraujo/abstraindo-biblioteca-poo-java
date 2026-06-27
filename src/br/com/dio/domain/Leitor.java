package br.com.dio.domain;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class Leitor {

    private String nome;
    private String email;
    private Set<Item> itensReservados = new LinkedHashSet<>();
    private Set<Item> itensConcluidos = new LinkedHashSet<>();

    public void inscreverBiblioteca(Biblioteca biblioteca) {
        biblioteca.getAcervo().stream()
                .filter(Item::isDisponivel)
                .forEach(item -> {
                    this.itensReservados.add(item);
                    item.setDisponivel(false);
                });
        biblioteca.getLeitoresInscritos().add(this);
    }

    public void lerProximo() {
        Optional<Item> item = this.itensReservados.stream().findFirst();
        if (item.isPresent()) {
            this.itensConcluidos.add(item.get());
            this.itensReservados.remove(item.get());
            System.out.println(nome + " concluiu: " + item.get().getTitulo() +
                               " [+" + item.get().calcularPontuacao() + " pts]");
        } else {
            System.err.println(nome + " nao possui itens reservados!");
        }
    }

    public void devolverItem(Item item) {
        if (this.itensConcluidos.remove(item)) {
            item.setDisponivel(true);
            System.out.println(nome + " devolveu: " + item.getTitulo());
        } else {
            System.err.println("Item nao encontrado nos concluidos de " + nome);
        }
    }

    public double calcularTotalPontuacao() {
        return this.itensConcluidos.stream()
                .mapToDouble(Item::calcularPontuacao)
                .sum();
    }

    public NivelLeitor getNivel() {
        return NivelLeitor.calcular(calcularTotalPontuacao());
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<Item> getItensReservados() {
        return itensReservados;
    }

    public void setItensReservados(Set<Item> itensReservados) {
        this.itensReservados = itensReservados;
    }

    public Set<Item> getItensConcluidos() {
        return itensConcluidos;
    }

    public void setItensConcluidos(Set<Item> itensConcluidos) {
        this.itensConcluidos = itensConcluidos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Leitor leitor = (Leitor) o;
        return Objects.equals(email, leitor.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    @Override
    public String toString() {
        return "Leitor{nome='" + nome + "', nivel=" + getNivel() +
               ", pontuacao=" + calcularTotalPontuacao() + " pts}";
    }
}
