# Abstraindo uma Biblioteca com POO em Java

Projeto desenvolvido para praticar os **4 pilares da Programação Orientada a Objetos** com Java, usando como domínio um sistema de biblioteca.

---

## Os 4 Pilares na Prática

### Abstração
A classe `Item` representa o conceito genérico de um item da biblioteca — ela captura apenas o que é essencial (título, descrição, disponibilidade e pontuação) sem se preocupar com detalhes específicos de cada tipo. Ninguém instancia `Item` diretamente.

### Encapsulamento
Todos os atributos de todas as classes são `private`. O acesso externo só ocorre pelos métodos públicos (getters/setters), protegendo o estado interno dos objetos.

### Herança
`Livro` e `Periodico` herdam de `Item`, reaproveitando os atributos e comportamentos comuns e adicionando apenas o que é próprio de cada tipo.

### Polimorfismo
O método `calcularPontuacao()` é definido como abstrato em `Item` e implementado de forma diferente em cada subclasse:
- `Livro` → `10 * ceil(páginas / 100)` — quanto mais longo, mais pontos
- `Periodico` → `10 + 15` — bônus fixo por ser material atualizado

---

## Estrutura do Projeto

```
src/br/com/dio/
├── Main.java
└── domain/
    ├── Item.java          # Classe abstrata base (Abstração + Encapsulamento)
    ├── Livro.java         # Estende Item (Herança + Polimorfismo)
    ├── Periodico.java     # Estende Item (Herança + Polimorfismo)
    ├── Genero.java        # Enum: FICCAO, ROMANCE, TECNOLOGIA, BIOGRAFIA, CIENCIAS
    ├── NivelLeitor.java   # Enum: INICIANTE, INTERMEDIARIO, AVANCADO
    ├── Biblioteca.java    # Gerencia acervo e leitores
    └── Leitor.java        # Reserva, lê, devolve e acumula pontuação
```

---

## Features

| Feature | Onde |
|---|---|
| Filtrar acervo por gênero | `Biblioteca.filtrarPorGenero(Genero)` |
| Ranking de leitores por pontuação | `Biblioteca.getRanking()` |
| Listar itens disponíveis | `Biblioteca.getItensDisponiveis()` |
| Controle de disponibilidade de itens | `Item.isDisponivel()` |
| Progressão de nível por pontuação | `Leitor.getNivel()` → `NivelLeitor` |
| Devolução de item ao acervo | `Leitor.devolverItem(Item)` |

---

## Como Executar

**Pré-requisito:** Java 17+ e Maven instalados.

```bash
# Compilar
mvn compile

# Executar
mvn exec:java -Dexec.mainClass="br.com.dio.Main"
```

Ou pela IDE: execute a classe `Main.java` diretamente.

---

## Exemplo de Saída

```
=== ACERVO DE TECNOLOGIA ===
Livro{titulo='Clean Code', autor='Robert C. Martin', paginas=431, genero=Tecnologia, pontuacao=50.0}

=== ANA LENDO ===
Ana concluiu: Clean Code [+50.0 pts]
Ana concluiu: O Senhor dos Aneis [+120.0 pts]
Ana concluiu: Steve Jobs [+70.0 pts]
Nivel da Ana: Avançado (min: 300.0 pts)

=== RANKING DE LEITORES ===
1. Ana        | Avançado         | 240.0 pts
2. Bruno      | Iniciante        | 50.0 pts

=== POLIMORFISMO: calcularPontuacao() ===
Clean Code                          -> 50.0 pts
O Senhor dos Aneis                  -> 120.0 pts
Steve Jobs                          -> 70.0 pts
IEEE Software - Edição 42           -> 25.0 pts
Nature - Vol. 628                   -> 25.0 pts
```
