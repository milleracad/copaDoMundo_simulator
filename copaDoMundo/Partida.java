package copaDoMundo;

public class Partida {
    public enum Fase { GRUPO, OITAVAS, QUARTAS, SEMI, FINAL }

    private final Selecao selecaoA;
    private final Selecao selecaoB;
    private final Fase fase;
    private int placarA;
    private int placarB;
    private Selecao vencedorPenaltis; 

    public Partida(Selecao selecaoA, Selecao selecaoB, Fase fase) {
        this.selecaoA = selecaoA;
        this.selecaoB = selecaoB;
        this.fase = fase;
    }

    public void registrarResultado(int placarA, int placarB, Selecao vencedorPenaltis) {
        this.placarA = placarA;
        this.placarB = placarB;
        this.vencedorPenaltis = vencedorPenaltis;
    }

    public Selecao getSelecaoA() { return selecaoA; }
    public Selecao getSelecaoB() { return selecaoB; }
    public int getPlacarA() { return placarA; }
    public int getPlacarB() { return placarB; }
    public Fase getFase() { return fase; }

    public Selecao getVencedor() {
        if (placarA > placarB) {
            return selecaoA;
        } else if (placarB > placarA) {
            return selecaoB;
        } else {
            // Empate
            if (fase == Fase.GRUPO) {
                return null; // Em fase de grupos, o resultado é um empate
            } else {
                return vencedorPenaltis; // Nas eliminatórias, o vencedor dos pênaltis
            }
        }
    }

    public Selecao getPerdedor() {
        Selecao vencedor = getVencedor();
        if (vencedor == null) return null;
        // Assume que equals() e hashCode() estão implementados em Selecao
        return vencedor.equals(selecaoA) ? selecaoB : selecaoA; 
    }

    // --- Método toString() 
    @Override
    public String toString() {
        // 1. Constrói a string base com o placar
        String resultado = String.format("%s %d x %d %s",
            selecaoA.getNome(), placarA, placarB, selecaoB.getNome());

        Selecao vencedor = getVencedor();

        if (fase != Fase.GRUPO) {
            // 2. Lógica para Fases Eliminatórias
            
            if (vencedorPenaltis != null) {
                // Caso 1: Houve empate e desempate por pênaltis
                resultado += String.format(" (Vencedor nos pênaltis: %s)", vencedorPenaltis.getNome());
            } else if (vencedor != null) {
                // Caso 2: Vitória direta no tempo regulamentar/prorrogação
                resultado += String.format(" -> Vencedor: %s", vencedor.getNome());
            }
            // Se vencedor for null aqui, algo deu errado, mas não deve acontecer em eliminatórias simuladas.
        } else {
            // 3. Lógica para Fase de Grupos
            if (vencedor == null) {
                resultado += " (Empate)";
            }
        }
        
        // Retorna a string final com a fase no início
        return String.format("[%s] %s", fase, resultado);
    }
}