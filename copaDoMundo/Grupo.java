package copaDoMundo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import copaDoMundo.Partida.Fase;

public class Grupo {
    private final String nome;
    private final Map<Selecao, Estatisticas> tabela;
    private final List<Partida> partidas;

    public Grupo(String nome, List<Selecao> selecoes) {
        this.nome = nome;
        this.tabela = new HashMap<>();
        this.partidas = new ArrayList<>();
        
        // Inicializa a tabela de estatísticas (CRÍTICO: Garante que o Map não está vazio)
        for (Selecao s : selecoes) {
            tabela.put(s, new Estatisticas());
        }
        
        // Gera as partidas (todos contra todos)
        for (int i = 0; i < selecoes.size(); i++) {
            for (int j = i + 1; j < selecoes.size(); j++) {
                partidas.add(new Partida(selecoes.get(i), selecoes.get(j), Fase.GRUPO));
            }
        }
    }

    public String getNome() {
        return nome;
    }

    public List<Partida> getPartidas() {
        return partidas;
    }

    public List<Selecao> getClassificacaoFinal() {
        // Converte as chaves do mapa (Seleções) para uma lista
        List<Selecao> classificacao = new ArrayList<>(tabela.keySet());

        // Ordena a lista usando o Comparator
        Collections.sort(classificacao, new Comparator<Selecao>() {
            @Override
            public int compare(Selecao s1, Selecao s2) {
                Estatisticas e1 = tabela.get(s1);
                Estatisticas e2 = tabela.get(s2);
                
                // ROBUSTEZ: Verificação de Nulo. Prioriza seleções com estatísticas
                if (e1 == null && e2 == null) return 0;
                if (e1 == null) return 1;  // Coloca s1 (sem estatísticas) por último
                if (e2 == null) return -1; // Coloca s2 (sem estatísticas) por último

                // 1. Pontos (Decrescente)
                if (e1.getPontos() != e2.getPontos()) {
                    return Integer.compare(e2.getPontos(), e1.getPontos());
                }

                // 2. Saldo de Gols (Decrescente)
                if (e1.getSaldoDeGols() != e2.getSaldoDeGols()) {
                    return Integer.compare(e2.getSaldoDeGols(), e1.getSaldoDeGols());
                }

                // 3. Gols Pró (Decrescente)
                if (e1.getGolsPro() != e2.getGolsPro()) {
                    return Integer.compare(e2.getGolsPro(), e1.getGolsPro());
                }

                // 4. Critério final (nome)
                return s1.getNome().compareTo(s2.getNome());
            }
        });
        return classificacao;
    }

    public void atualizarEstatisticas(Partida partida) {
        if (partida.getFase() != Fase.GRUPO) return;

        Selecao sA = partida.getSelecaoA();
        Selecao sB = partida.getSelecaoB();
        int placarA = partida.getPlacarA();
        int placarB = partida.getPlacarB();

        // Obtém as estatísticas
        Estatisticas estA = tabela.get(sA);
        Estatisticas estB = tabela.get(sB);
        
        // Verifica se as estatísticas foram encontradas
        if (estA == null || estB == null) {
            System.err.println("AVISO: Estatísticas não encontradas para uma das seleções na partida: " + sA.getNome() + " vs " + sB.getNome());
            return;
        }

        // Atualiza as estatísticas
        if (placarA > placarB) { // Vitória A
            estA.adicionarVitoria(placarA, placarB);
            estB.adicionarDerrota(placarB, placarA);
        } else if (placarB > placarA) { // Vitória B
            estB.adicionarVitoria(placarB, placarA);
            estA.adicionarDerrota(placarA, placarB);
        } else { // Empate
            estA.adicionarEmpate(placarA, placarB);
            estB.adicionarEmpate(placarB, placarA);
        }
    }

    public void imprimirTabela() {
        List<Selecao> classificacao = getClassificacaoFinal();
        
        System.out.println("---------------------------------------------------------------------------------");
        
        System.out.printf("| %-3s | %-22s | %-4s | %-4s | %-4s | %-4s | %-4s | %-4s | %-4s |\n",
            "Pos", "Seleção", "P", "V", "E", "D", "GP", "GC", "SG"); 
            
        System.out.println("---------------------------------------------------------------------------------");

        for (int i = 0; i < classificacao.size(); i++) {
            Selecao selecao = classificacao.get(i);
            Estatisticas est = tabela.get(selecao);
            
            // Verifica se a estatística existe antes de tentar imprimir (segurança)
            if (est == null) continue; 
            
            // Assumindo que est.toString() em Estatisticas retorna a string formatada
            System.out.printf("| %3d | %-22s | %s |\n", i + 1, selecao.getNome(), est.toString());
        }
        System.out.println("---------------------------------------------------------------------------------");
    }
}