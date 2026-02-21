public class Main {
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║          SISTEMA DE BANCO - DEMONSTRAÇÃO COMPLETA             ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        // ========== CRIANDO GERENTES ==========
        System.out.println(">>> FASE 1: CRIANDO GERENTES <<<\n");
        Gerente gerente1 = new Gerente("Carlos Silva", "12345678901", "senha123");
        Gerente gerente2 = new Gerente("Maria Santos", "98765432101", "senha456");

        System.out.println("✓ Gerente 1 criado: " + gerente1.getNome());
        System.out.println("✓ Gerente 2 criado: " + gerente2.getNome());

        // ========== CRIANDO CONTAS ==========
        System.out.println("\n>>> FASE 2: CRIANDO CONTAS <<<\n");
        Conta conta1 = new Conta("001-A", 5000.00, "Ativa", gerente1);
        Conta conta2 = new Conta("002-A", 3500.00, "Ativa", gerente1);
        Conta conta3 = new Conta("003-B", 7200.50, "Ativa", gerente2);
        Conta conta4 = new Conta("004-B", 2100.00, "Ativa", gerente2);

        System.out.println("✓ Conta 1 criada: " + conta1.getNumero() + " (Saldo: R$ " + 
            String.format("%.2f", conta1.getSaldo()) + ")");
        System.out.println("✓ Conta 2 criada: " + conta2.getNumero() + " (Saldo: R$ " + 
            String.format("%.2f", conta2.getSaldo()) + ")");
        System.out.println("✓ Conta 3 criada: " + conta3.getNumero() + " (Saldo: R$ " + 
            String.format("%.2f", conta3.getSaldo()) + ")");
        System.out.println("✓ Conta 4 criada: " + conta4.getNumero() + " (Saldo: R$ " + 
            String.format("%.2f", conta4.getSaldo()) + ")");

        // ========== GERENTES CADASTRANDO CONTAS ==========
        System.out.println("\n>>> FASE 3: GERENTES CADASTRANDO CONTAS <<<\n");
        gerente1.cadastrarConta(conta1);
        gerente1.cadastrarConta(conta2);
        gerente2.cadastrarConta(conta3);
        gerente2.cadastrarConta(conta4);

        // ========== CRIANDO CLIENTES ==========
        System.out.println("\n>>> FASE 4: CRIANDO CLIENTES <<<\n");
        Cliente cliente1 = new Cliente("João Pedro", "11122233344", "senha_jp", true);
        Cliente cliente2 = new Cliente("Ana Costa", "55566677788", "senha_ac", true);
        Cliente cliente3 = new Cliente("Roberto Alves", "99911122233", "senha_ra", true);

        System.out.println("✓ Cliente 1 criado: " + cliente1.getNome());
        System.out.println("✓ Cliente 2 criado: " + cliente2.getNome());
        System.out.println("✓ Cliente 3 criado: " + cliente3.getNome());

        // ========== CLIENTES ADICIONANDO CONTAS ==========
        System.out.println("\n>>> FASE 5: CLIENTES ASSOCIANDO CONTAS (UM CLIENTE, MÚLTIPLAS CONTAS) <<<\n");
        cliente1.adicionarConta(conta1);
        cliente1.adicionarConta(conta2);
        
        cliente2.adicionarConta(conta3);
        
        cliente3.adicionarConta(conta4);
        cliente3.adicionarConta(conta1); // Cliente 3 também tem acesso à conta1

        // ========== OPERAÇÕES BANCÁRIAS ==========
        System.out.println("\n>>> FASE 6: REALIZANDO OPERAÇÕES BANCÁRIAS <<<\n");
        
        System.out.println("--- Depósitos ---");
        conta1.depositar(1000.00);
        conta3.depositar(500.00);

        System.out.println("\n--- Saques ---");
        conta2.sacar(800.00);
        conta4.sacar(300.00);

        // ========== CÁLCULO DE JUROS ==========
        System.out.println("\n>>> FASE 7: OPERAÇÕES COM JUROS <<<\n");
        
        System.out.println("--- Juros Simples (calcular, não aplicar) ---");
        double jurosSimples1 = conta1.calcularJurosSimples(3);
        System.out.println("Juros simples de 3 meses na conta " + conta1.getNumero() + 
            ": R$ " + String.format("%.2f", jurosSimples1));

        System.out.println("\n--- Juros Compostos (aplicar ao saldo) ---");
        conta2.aplicarJurosCompostos(6);
        conta3.aplicarJurosCompostos(2);

        // ========== EXIBINDO DADOS GERENTES ==========
        System.out.println("\n>>> FASE 8: RESUMO DOS GERENTES <<<");
        gerente1.mostrarDados();
        gerente2.mostrarDados();

        // ========== EXIBINDO DADOS CLIENTES ==========
        System.out.println("\n>>> FASE 9: RESUMO DOS CLIENTES <<<");
        cliente1.mostrarDados();
        cliente2.mostrarDados();
        cliente3.mostrarDados();

        // ========== GRAFO DE LIGAÇÕES ==========
        System.out.println("\n>>> FASE 10: VISUALIZANDO GRAFO (GERENTES ↔ CONTAS) <<<");
        GrafoGerentes grafo = new GrafoGerentes();
        grafo.adicionarGerente(gerente1);
        grafo.adicionarGerente(gerente2);
        
        grafo.exibirGrafo();
        grafo.exibirEstatisticas();

        // ========== RESUMO FINAL ==========
        System.out.println("╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                   EXECUÇÃO CONCLUÍDA COM SUCESSO              ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");
    }
}
