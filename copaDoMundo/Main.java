package copaDoMundo;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Torneio copa2022 = new Torneio();

        // 1. Simular e Apresentar a Fase de Grupos
        copa2022.simularFaseDeGrupos();

        // 2. Gerar e Simular as Oitavas de Final
        // A impressão será ajustada para refletir os resultados da simulação.
        
        System.out.println("## 💥 Simulação da Fase: OITAVAS");
        System.out.println("### Confrontos e Resultados");
        
        List<Partida> oitavas = copa2022.gerarOitavasDeFinal();
        List<Partida> oitavasResultados = copa2022.simularFaseEliminatoria(oitavas);
        
        List<Selecao> vencedoresOitavas = oitavasResultados.stream()
                .map(Partida::getVencedor)
                .toList();

        for (Partida partida : oitavasResultados) {
            // Usa o método toString() da Partida que inclui o placar, fase e vencedor/penaltis.
            System.out.println("* " + partida.toString()); 
        }
        
        System.out.println("\n" + "-".repeat(80) + "\n");
        
        // 3. Simular o restante do Mata-Mata (Quartas, Semi, Final)
        // O método simularMataMata já imprime os resultados dessas fases.
        List<Selecao> campeao = copa2022.simularMataMata(vencedoresOitavas);

        // 4. Imprimir o Campeão
        System.out.println("=================================================================================");
        System.out.println("🎉 O GRANDE CAMPEÃO DO TORNEIO É: " + campeao.get(0).getNome().toUpperCase());
        System.out.println("=================================================================================");
    }
}