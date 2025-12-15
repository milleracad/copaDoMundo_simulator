package copaDoMundo;

public class Selecao {
    private final String nome;

    public Selecao(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome;
    }

    // Para garantir que Sets e Maps funcionem corretamente com base no nome
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Selecao selecao = (Selecao) o;
        return nome.equals(selecao.nome);
    }

    @Override
    public int hashCode() {
        return nome.hashCode();
    }
}