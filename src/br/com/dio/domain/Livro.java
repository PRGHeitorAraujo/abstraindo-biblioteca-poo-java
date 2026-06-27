package br.com.dio.domain;

public class Livro extends Item {

    private String autor;
    private int numeroPaginas;
    private Genero genero;

    // Polimorfismo: pontuacao cresce com o numero de paginas (a cada 100 paginas = 1x a pontuacao base)
    @Override
    public double calcularPontuacao() {
        return PONTUACAO_PADRAO * Math.ceil(numeroPaginas / 100.0);
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Livro{titulo='" + getTitulo() + "', autor='" + autor +
               "', paginas=" + numeroPaginas + ", genero=" + genero +
               ", pontuacao=" + calcularPontuacao() + ", disponivel=" + isDisponivel() + "}";
    }
}
