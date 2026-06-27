package br.com.dio;

import br.com.dio.domain.Biblioteca;
import br.com.dio.domain.Genero;
import br.com.dio.domain.Item;
import br.com.dio.domain.Leitor;
import br.com.dio.domain.Livro;
import br.com.dio.domain.Periodico;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        // --- Criando o acervo (Heranca + Polimorfismo) ---

        Livro livro1 = new Livro();
        livro1.setTitulo("Clean Code");
        livro1.setDescricao("Boas praticas de desenvolvimento de software");
        livro1.setAutor("Robert C. Martin");
        livro1.setNumeroPaginas(431);
        livro1.setGenero(Genero.TECNOLOGIA);

        Livro livro2 = new Livro();
        livro2.setTitulo("O Senhor dos Aneis");
        livro2.setDescricao("A grande jornada de Frodo pelo mundo de Arda");
        livro2.setAutor("J.R.R. Tolkien");
        livro2.setNumeroPaginas(1178);
        livro2.setGenero(Genero.FICCAO);

        Livro livro3 = new Livro();
        livro3.setTitulo("Steve Jobs");
        livro3.setDescricao("A biografia definitiva do fundador da Apple");
        livro3.setAutor("Walter Isaacson");
        livro3.setNumeroPaginas(630);
        livro3.setGenero(Genero.BIOGRAFIA);

        Periodico periodico1 = new Periodico();
        periodico1.setTitulo("IEEE Software - Edição 42");
        periodico1.setDescricao("Revista tecnica sobre engenharia de software");
        periodico1.setEdicao(42);
        periodico1.setDataPublicacao(LocalDate.of(2024, 3, 1));

        Periodico periodico2 = new Periodico();
        periodico2.setTitulo("Nature - Vol. 628");
        periodico2.setDescricao("Periodico cientifico multidisciplinar");
        periodico2.setEdicao(628);
        periodico2.setDataPublicacao(LocalDate.of(2024, 4, 10));

        // --- Criando a Biblioteca e montando o acervo ---

        Biblioteca biblioteca = new Biblioteca();
        biblioteca.setNome("Biblioteca Central DIO");
        biblioteca.setEndereco("Av. Tecnologia, 100 - São Paulo/SP");
        biblioteca.getAcervo().add(livro1);
        biblioteca.getAcervo().add(livro2);
        biblioteca.getAcervo().add(livro3);
        biblioteca.getAcervo().add(periodico1);
        biblioteca.getAcervo().add(periodico2);

        // --- Feature: filtrar por genero ---

        System.out.println("=== ACERVO DE TECNOLOGIA ===");
        Set<Item> tecnologia = biblioteca.filtrarPorGenero(Genero.TECNOLOGIA);
        tecnologia.forEach(System.out::println);

        System.out.println("\n=== ITENS DISPONIVEIS ===");
        biblioteca.getItensDisponiveis().forEach(item ->
                System.out.println("  [v] " + item.getTitulo()));

        // --- Inscrevendo leitores ---

        Leitor leitorAna = new Leitor();
        leitorAna.setNome("Ana");
        leitorAna.setEmail("ana@email.com");
        leitorAna.inscreverBiblioteca(biblioteca);

        Leitor leitorBruno = new Leitor();
        leitorBruno.setNome("Bruno");
        leitorBruno.setEmail("bruno@email.com");
        leitorBruno.inscreverBiblioteca(biblioteca);

        System.out.println("\n=== ITENS DISPONIVEIS APOS INSCRICOES ===");
        Set<Item> disponiveis = biblioteca.getItensDisponiveis();
        if (disponiveis.isEmpty()) {
            System.out.println("  Nenhum item disponivel (todos reservados)");
        } else {
            disponiveis.forEach(item -> System.out.println("  [v] " + item.getTitulo()));
        }

        // --- Ana le 3 itens ---

        System.out.println("\n=== ANA LENDO ===");
        leitorAna.lerProximo();
        leitorAna.lerProximo();
        leitorAna.lerProximo();
        System.out.println("Nivel da Ana: " + leitorAna.getNivel());
        System.out.println("Pontuacao da Ana: " + leitorAna.calcularTotalPontuacao() + " pts");

        // --- Bruno le 1 item ---

        System.out.println("\n=== BRUNO LENDO ===");
        leitorBruno.lerProximo();
        System.out.println("Nivel do Bruno: " + leitorBruno.getNivel());
        System.out.println("Pontuacao do Bruno: " + leitorBruno.calcularTotalPontuacao() + " pts");

        // --- Feature: ranking de leitores ---

        System.out.println("\n=== RANKING DE LEITORES ===");
        List<Leitor> ranking = biblioteca.getRanking();
        for (int i = 0; i < ranking.size(); i++) {
            Leitor l = ranking.get(i);
            System.out.printf("%d. %-10s | %-15s | %.1f pts%n",
                    i + 1, l.getNome(), l.getNivel(), l.calcularTotalPontuacao());
        }

        // --- Feature: devolucao de item ---

        System.out.println("\n=== ANA DEVOLVENDO UM LIVRO ===");
        Item livroDevolvido = leitorAna.getItensConcluidos().iterator().next();
        leitorAna.devolverItem(livroDevolvido);
        System.out.println("Item disponivel novamente: " + livroDevolvido.isDisponivel());

        // --- Polimorfismo em acao ---

        System.out.println("\n=== POLIMORFISMO: calcularPontuacao() ===");
        biblioteca.getAcervo().forEach(item ->
                System.out.printf("%-35s -> %.1f pts%n", item.getTitulo(), item.calcularPontuacao()));
    }
}
