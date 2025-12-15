package copaDoMundo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

import copaDoMundo.Partida.Fase;

public class Torneio {
    private final Map<String, Grupo> grupos;
    private final List<String> ordemGrupos = Arrays.asList("A", "B", "C", "D", "E", "F", "G", "H");
    private final Random random = new Random();

    public Torneio() {
        grupos = new HashMap<>();
        inicializarGrupos();
    }

    private void inicializarGrupos() {
        // ... grupos(não pode ser alterados)...
        grupos.put("A", new Grupo("A", Arrays.asList(
                new Selecao("Qatar"), new Selecao("Equador"), new Selecao("Senegal"), new Selecao("Holanda"))));
        grupos.put("B", new Grupo("B", Arrays.asList(
                new Selecao("Inglaterra"), new Selecao("Irã"), new Selecao("EUA"), new Selecao("País de Gales"))));
        grupos.put("C", new Grupo("C", Arrays.asList(
                new Selecao("Argentina"), new Selecao("Arábia Saudita"), new Selecao("México"), new Selecao("Polônia"))));
        grupos.put("D", new Grupo("D", Arrays.asList(
                new Selecao("França"), new Selecao("Austrália"), new Selecao("Dinamarca"), new Selecao("Tunísia"))));
        grupos.put("E", new Grupo("E", Arrays.asList(
                new Selecao("Espanha"), new Selecao("Costa Rica"), new Selecao("Alemanha"), new Selecao("Japão"))));
        grupos.put("F", new Grupo("F", Arrays.asList(
                new Selecao("Bélgica"), new Selecao("Canadá"), new Selecao("Marrocos"), new Selecao("Croácia"))));
        grupos.put("G", new Grupo("G", Arrays.asList(
                new Selecao("Brasil"), new Selecao("Sérvia"), new Selecao("Suíça"), new Selecao("Camarões"))));
        grupos.put("H", new Grupo("H", Arrays.asList(
                new Selecao("Portugal"), new Selecao("Gana"), new Selecao("Uruguai"), new Selecao("Coreia do Sul"))));
    }

    public void simularFaseDeGrupos() {
        System.out.println("## 🌍 Simulação da Fase de Grupos\n");
        for (String nomeGrupo : ordemGrupos) {
            
            // Tratamento de erro para garantir que a simulação continue
            try { 
                Grupo grupo = grupos.get(nomeGrupo);
                
                if (grupo == null) {
                    System.err.println("ERRO FATAL: Grupo " + nomeGrupo + " não inicializado. Pulando.");
                    continue; 
                }
                
                System.out.println("### GRUPO " + nomeGrupo + " - Resultados das Partidas");

                for (Partida partida : grupo.getPartidas()) {
                    int placarA = random.nextInt(5);
                    int placarB = random.nextInt(5);
                    partida.registrarResultado(placarA, placarB, null);
                    grupo.atualizarEstatisticas(partida);
                    System.out.println("* " + partida.toString());
                }
                
                System.out.println("\n");
                System.out.println("### TABELA FINAL DO GRUPO " + nomeGrupo);
                grupo.imprimirTabela();
                System.out.println("\n" + "-".repeat(80) + "\n");
                
            } catch (Exception e) { 
                System.err.println("\n!!! ERRO DE EXECUÇÃO AO PROCESSAR O GRUPO " + nomeGrupo + " !!!");
                System.err.println("Detalhes: " + e.getMessage());
                System.err.println("-".repeat(80) + "\n");
            }
        }
    }

    public List<Partida> gerarOitavasDeFinal() {
        Map<String, Selecao> primeiros = new HashMap<>();
        Map<String, Selecao> segundos = new HashMap<>();

        for (String nomeGrupo : ordemGrupos) {
            List<Selecao> classificacao = grupos.get(nomeGrupo).getClassificacaoFinal();
            
            if (classificacao.size() >= 2) {
                primeiros.put(nomeGrupo, classificacao.get(0));
                segundos.put(nomeGrupo, classificacao.get(1));
            } else {
                System.err.println("AVISO: Grupo " + nomeGrupo + " não forneceu 2 classificados. Confrontos serão afetados.");
            }
        }

        List<Partida> oitavas = new ArrayList<>();
        String[][] confrontos = {
            {"A", "B"}, {"B", "A"}, {"C", "D"}, {"D", "C"},
            {"E", "F"}, {"F", "E"}, {"G", "H"}, {"H", "G"}
        };

        for (int i = 0; i < 8; i += 2) {
            String grupo1 = confrontos[i][0];
            String grupo2 = confrontos[i+1][1];

            Selecao p1 = primeiros.get(grupo1);
            Selecao s2 = segundos.get(grupo2);
            Selecao p2 = primeiros.get(grupo2);
            Selecao s1 = segundos.get(grupo1);

            if (p1 != null && s2 != null) {
                oitavas.add(new Partida(p1, s2, Fase.OITAVAS));
            } else {
                System.err.println("AVISO: Confronto 1º" + grupo1 + " vs 2º" + grupo2 + " não gerado. Times ausentes.");
            }
            if (p2 != null && s1 != null) {
                oitavas.add(new Partida(p2, s1, Fase.OITAVAS));
            } else {
                 System.err.println("AVISO: Confronto 1º" + grupo2 + " vs 2º" + grupo1 + " não gerado. Times ausentes.");
            }
        }
        
        return oitavas;
    }

    public List<Partida> simularFaseEliminatoria(List<Partida> partidas) {
        List<Partida> partidasComResultado = new ArrayList<>();

        for (Partida partida : partidas) {
            int placarA = random.nextInt(4);
            int placarB = random.nextInt(4);

            Selecao vencedorPenaltis = null;

            if (placarA == placarB) {
                // Sorteia o vencedor dos pênaltis
                vencedorPenaltis = random.nextBoolean() ? partida.getSelecaoA() : partida.getSelecaoB();
            }

            partida.registrarResultado(placarA, placarB, vencedorPenaltis);
            partidasComResultado.add(partida);
        }

        return partidasComResultado;
    }

    /**MÉTODO PARA EXECUTAR A FASE DE OITAVAS E RETORNAR OS VENCEDORES */
    public List<Selecao> executarOitavasDeFinal() {
        List<Partida> oitavasGeradas = gerarOitavasDeFinal();
        
        System.out.println("\n## 💥 Simulação da Fase: OITAVAS");
        System.out.println("### Confrontos e Resultados");

        List<Partida> oitavasComResultado = simularFaseEliminatoria(oitavasGeradas);
        
        for (Partida resultado : oitavasComResultado) {
            System.out.println("* " + resultado.toString());
        }
        
        System.out.println("\n" + "-".repeat(80) + "\n");
        
        // Coleta e retorna os 8 vencedores
        return oitavasComResultado.stream()
                .map(Partida::getVencedor)
                .filter(v -> v != null)
                .collect(Collectors.toList());
    }


    /** Método para simular as fases de QUARTAS, SEMI e FINAL */
    public List<Selecao> simularMataMata(List<Selecao> times) {
        if (times == null || times.size() <= 1) { 
            if (times != null && times.size() == 1) return times;
            return new ArrayList<>();
        }

        List<Partida> proximasPartidas = new ArrayList<>();
        Fase proximaFase = getProximaFase(times.size());
        
        // Se a fase for OITAVAS (16 times), o método principal usa executarOitavasDeFinal()
        if (proximaFase == Fase.OITAVAS) {
            System.err.println("ERRO LÓGICO: simularMataMata foi chamado com 16 times. Use executarOitavasDeFinal primeiro.");
            return new ArrayList<>();
        }

        for (int i = 0; i < times.size(); i += 2) {
            if (i + 1 < times.size()) {
                proximasPartidas.add(new Partida(times.get(i), times.get(i + 1), proximaFase));
            }
        }

        System.out.println("\n## 💥 Simulação da Fase: " + proximaFase);
        System.out.println("### Confrontos e Resultados");

        List<Partida> resultados = simularFaseEliminatoria(proximasPartidas);
        List<Selecao> vencedores = new ArrayList<>();

        for (Partida resultado : resultados) {
            System.out.println("* " + resultado.toString());
            Selecao vencedor = resultado.getVencedor();
            if (vencedor != null) {
                vencedores.add(vencedor);
            }
        }
        
        System.out.println("\n" + "-".repeat(80) + "\n");

        return simularMataMata(vencedores);
    }

    private Fase getProximaFase(int numeroTimes) {
        return switch (numeroTimes) {
            case 16 -> Fase.OITAVAS;
            case 8 -> Fase.QUARTAS;
            case 4 -> Fase.SEMI;
            case 2 -> Fase.FINAL;
            default -> {
                if (numeroTimes > 8) yield Fase.OITAVAS;
                if (numeroTimes > 4) yield Fase.QUARTAS;
                if (numeroTimes > 2) yield Fase.SEMI;
                throw new IllegalArgumentException("Número inválido de times para mata-mata: " + numeroTimes);
            }
        };
    }
}