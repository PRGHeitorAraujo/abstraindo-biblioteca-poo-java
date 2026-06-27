package br.com.dio.domain;

public enum NivelLeitor {
    INICIANTE("Iniciante", 0d),
    INTERMEDIARIO("Intermediário", 100d),
    AVANCADO("Avançado", 300d);

    private final String label;
    private final double pontuacaoMinima;

    NivelLeitor(String label, double pontuacaoMinima) {
        this.label = label;
        this.pontuacaoMinima = pontuacaoMinima;
    }

    public static NivelLeitor calcular(double pontuacao) {
        NivelLeitor nivel = INICIANTE;
        for (NivelLeitor n : values()) {
            if (pontuacao >= n.pontuacaoMinima) {
                nivel = n;
            }
        }
        return nivel;
    }

    public double getPontuacaoMinima() {
        return pontuacaoMinima;
    }

    @Override
    public String toString() {
        return label + " (min: " + pontuacaoMinima + " pts)";
    }
}
