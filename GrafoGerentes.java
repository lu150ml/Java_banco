import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Classe responsável por gerar e exibir o grafo de ligações
 * entre Gerentes e suas Contas associadas.
 */
public class GrafoGerentes {
    private Map<Gerente, List<Conta>> grafo;

    public GrafoGerentes() {
        this.grafo = new HashMap<>();
    }

    /**
     * Adicionar um gerente e suas contas ao grafo
     */
    public void adicionarGerente(Gerente gerente) {
        grafo.put(gerente, gerente.getContasGerenciadas());
    }

    /**
     * Exibir o grafo em formato visual ASCII
     */
    public void exibirGrafo() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║         GRAFO DE LIGAÇÕES: GERENTES ↔ CONTAS                ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝\n");

        if (grafo.isEmpty()) {
            System.out.println("O grafo está vazio.\n");
            return;
        }

        int gerenteIndex = 1;
        for (Map.Entry<Gerente, List<Conta>> entrada : grafo.entrySet()) {
            Gerente gerente = entrada.getKey();
            List<Conta> contas = entrada.getValue();

            System.out.println("┌─────────────────────────────────────────┐");
            System.out.println("│ GERENTE #" + gerenteIndex + ": " + gerente.getNome() + 
                String.format("%-" + (25 - gerente.getNome().length()) + "s", "") + "│");
            System.out.println("│ CPF: " + gerente.getCpf() + 
                String.format("%-" + (29 - gerente.getCpf().length()) + "s", "") + "│");
            System.out.println("└─────────────────────────────────────────┘");

            if (contas.isEmpty()) {
                System.out.println("   └─ (Nenhuma conta associada)\n");
            } else {
                for (int i = 0; i < contas.size(); i++) {
                    Conta conta = contas.get(i);
                    String linha = (i < contas.size() - 1) ? "   ├─" : "   └─";
                    System.out.println(linha + " CONTA: " + conta.getNumero() + 
                        " | Saldo: R$ " + String.format("%.2f", conta.getSaldo()) + 
                        " | Status: " + conta.getStatus());
                }
                System.out.println();
            }

            gerenteIndex++;
        }
    }

    /**
     * Exibir estatísticas do grafo
     */
    public void exibirEstatisticas() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║              ESTATÍSTICAS DO SISTEMA                       ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝\n");

        int totalGerentes = grafo.size();
        int totalContas = 0;
        double saldoTotal = 0;

        for (Map.Entry<Gerente, List<Conta>> entrada : grafo.entrySet()) {
            totalContas += entrada.getValue().size();
            for (Conta conta : entrada.getValue()) {
                saldoTotal += conta.getSaldo();
            }
        }

        System.out.println("Total de Gerentes: " + totalGerentes);
        System.out.println("Total de Contas: " + totalContas);
        System.out.println("Saldo Total no Sistema: R$ " + String.format("%.2f", saldoTotal));
        System.out.println("Média de Contas por Gerente: " + 
            String.format("%.2f", totalGerentes > 0 ? (double) totalContas / totalGerentes : 0));
        System.out.println();
    }
}
