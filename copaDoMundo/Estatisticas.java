package copaDoMundo;

public class Estatisticas {
    private int pontos = 0;
    private int vitorias = 0;
    private int empates = 0;
    private int derrotas = 0;
    private int golsPro = 0;
    private int golsContra = 0;

    public void adicionarVitoria(int gp, int gc) {
        this.pontos += 3;
        this.vitorias += 1;
        this.golsPro += gp;
        this.golsContra += gc;
    }

    public void adicionarEmpate(int gp, int gc) {
        this.pontos += 1;
        this.empates += 1;
        this.golsPro += gp;
        this.golsContra += gc;
    }

    public void adicionarDerrota(int gp, int gc) {
        this.derrotas += 1;
        this.golsPro += gp;
        this.golsContra += gc;
    }

    public int getSaldoDeGols() {
        return golsPro - golsContra;
    }

    // Getters para os critérios de desempate
    public int getPontos() {
        return pontos;
    }

    public int getGolsPro() {
        return golsPro;
    }

    // Método para exibir no console
    @Override
    public String toString() {
        return String.format("P: %2d | V: %2d | E: %2d | D: %2d | GP: %2d | GC: %2d | SG: %2d",
                pontos, vitorias, empates, derrotas, golsPro, golsContra, getSaldoDeGols());
    }
}